// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.bookmarks;

import mezz.jei.api.ingredients.IIngredientRegistry;
import mezz.jei.ingredients.IngredientListElementFactory;
import mezz.jei.startup.ForgeModIdHelper;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTException;
import net.minecraft.nbt.JsonToNBT;
import mezz.jei.api.ingredients.VanillaTypes;
import mezz.jei.api.recipe.IIngredientType;
import java.io.Reader;
import java.io.FileReader;
import java.io.File;
import java.io.IOException;
import mezz.jei.util.Log;
import java.io.Writer;
import java.util.Collection;
import org.apache.commons.io.IOUtils;
import java.io.FileWriter;
import mezz.jei.config.Config;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import mezz.jei.api.ingredients.IIngredientHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import mezz.jei.util.LegacyUtil;
import java.util.ArrayList;
import java.util.LinkedList;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.gui.ingredients.IIngredientListElement;
import java.util.List;
import mezz.jei.gui.overlay.IIngredientGridSource;

public class BookmarkList implements IIngredientGridSource
{
    private static final String MARKER_OTHER = "O:";
    private static final String MARKER_STACK = "T:";
    private final List<Object> list;
    private final List<IIngredientListElement> ingredientListElements;
    private final IngredientRegistry ingredientRegistry;
    private final List<Listener> listeners;
    
    public BookmarkList(final IngredientRegistry ingredientRegistry) {
        this.list = new LinkedList<Object>();
        this.ingredientListElements = new LinkedList<IIngredientListElement>();
        this.listeners = new ArrayList<Listener>();
        this.ingredientRegistry = ingredientRegistry;
    }
    
    public <T> boolean add(final T ingredient) {
        final Object normalized = this.normalize(ingredient);
        if (!this.contains(normalized) && this.addToLists(normalized, true)) {
            this.notifyListenersOfChange();
            this.saveBookmarks();
            return true;
        }
        return false;
    }
    
    protected <T> T normalize(final T ingredient) {
        final IIngredientHelper<T> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        final T copy = LegacyUtil.getIngredientCopy(ingredient, ingredientHelper);
        if (copy instanceof ItemStack) {
            ((ItemStack)copy).func_190920_e(1);
        }
        else if (copy instanceof FluidStack) {
            ((FluidStack)copy).amount = 1000;
        }
        return copy;
    }
    
    private boolean contains(final Object ingredient) {
        final IIngredientHelper<Object> ingredientHelper = this.ingredientRegistry.getIngredientHelper(ingredient);
        for (final Object existing : this.list) {
            if (ingredient == existing) {
                return true;
            }
            if (existing != null && existing.getClass() == ingredient.getClass() && ingredientHelper.getUniqueId(existing).equals(ingredientHelper.getUniqueId(ingredient))) {
                return true;
            }
        }
        return false;
    }
    
    public boolean remove(final Object ingredient) {
        int index = 0;
        for (final Object existing : this.list) {
            if (ingredient == existing) {
                this.list.remove(index);
                this.ingredientListElements.remove(index);
                this.notifyListenersOfChange();
                this.saveBookmarks();
                return true;
            }
            ++index;
        }
        return false;
    }
    
    public void saveBookmarks() {
        final List<String> strings = new ArrayList<String>();
        for (final IIngredientListElement<?> element : this.ingredientListElements) {
            final Object object = element.getIngredient();
            if (object instanceof ItemStack) {
                strings.add("T:" + ((ItemStack)object).func_77955_b(new NBTTagCompound()).toString());
            }
            else {
                strings.add("O:" + getUid(element));
            }
        }
        final File file = Config.getBookmarkFile();
        if (file != null) {
            try (final FileWriter writer = new FileWriter(file)) {
                IOUtils.writeLines((Collection)strings, "\n", (Writer)writer);
            }
            catch (final IOException e) {
                Log.get().error("Failed to save bookmarks list to file {}", (Object)file, (Object)e);
            }
        }
    }
    
    private static <T> String getUid(final IIngredientListElement<T> element) {
        final IIngredientHelper<T> ingredientHelper = element.getIngredientHelper();
        return ingredientHelper.getUniqueId(element.getIngredient());
    }
    
    public void loadBookmarks() {
        final File file = Config.getBookmarkFile();
        if (file == null || !file.exists()) {
            return;
        }
        List<String> ingredientJsonStrings;
        try (final FileReader reader = new FileReader(file)) {
            ingredientJsonStrings = IOUtils.readLines((Reader)reader);
        }
        catch (final IOException e) {
            Log.get().error("Failed to load bookmarks from file {}", (Object)file, (Object)e);
            return;
        }
        final Collection<IIngredientType> otherIngredientTypes = new ArrayList<IIngredientType>(this.ingredientRegistry.getRegisteredIngredientTypes());
        otherIngredientTypes.remove(VanillaTypes.ITEM);
        this.list.clear();
        this.ingredientListElements.clear();
        for (final String ingredientJsonString : ingredientJsonStrings) {
            if (ingredientJsonString.startsWith("T:")) {
                final String itemStackAsJson = ingredientJsonString.substring("T:".length());
                try {
                    final NBTTagCompound itemStackAsNbt = JsonToNBT.func_180713_a(itemStackAsJson);
                    final ItemStack itemStack = new ItemStack(itemStackAsNbt);
                    if (!itemStack.func_190926_b()) {
                        final ItemStack normalized = this.normalize(itemStack);
                        this.addToLists(normalized, false);
                    }
                    else {
                        Log.get().warn("Failed to load bookmarked ItemStack from json string, the item no longer exists:\n{}", (Object)itemStackAsJson);
                    }
                }
                catch (final NBTException e2) {
                    Log.get().error("Failed to load bookmarked ItemStack from json string:\n{}", (Object)itemStackAsJson, (Object)e2);
                }
            }
            else if (ingredientJsonString.startsWith("O:")) {
                final String uid = ingredientJsonString.substring("O:".length());
                final Object ingredient = this.getUnknownIngredientByUid(otherIngredientTypes, uid);
                if (ingredient == null) {
                    continue;
                }
                final Object normalized2 = this.normalize(ingredient);
                this.addToLists(normalized2, false);
            }
            else {
                Log.get().error("Failed to load unknown bookmarked ingredient:\n{}", (Object)ingredientJsonString);
            }
        }
        this.notifyListenersOfChange();
    }
    
    @Nullable
    private Object getUnknownIngredientByUid(final Collection<IIngredientType> ingredientTypes, final String uid) {
        for (final IIngredientType<?> ingredientType : ingredientTypes) {
            final Object ingredient = this.ingredientRegistry.getIngredientByUid(ingredientType, uid);
            if (ingredient != null) {
                return ingredient;
            }
        }
        return null;
    }
    
    private <T> boolean addToLists(final T ingredient, final boolean addToFront) {
        final IIngredientType<T> ingredientType = this.ingredientRegistry.getIngredientType(ingredient);
        final IIngredientListElement<T> element = IngredientListElementFactory.createUnorderedElement(this.ingredientRegistry, ingredientType, ingredient, ForgeModIdHelper.getInstance());
        if (element != null) {
            if (addToFront) {
                this.list.add(0, ingredient);
                this.ingredientListElements.add(0, element);
            }
            else {
                this.list.add(ingredient);
                this.ingredientListElements.add(element);
            }
            return true;
        }
        return false;
    }
    
    @Override
    public List<IIngredientListElement> getIngredientList() {
        return this.ingredientListElements;
    }
    
    @Override
    public int size() {
        return this.ingredientListElements.size();
    }
    
    public boolean isEmpty() {
        return this.ingredientListElements.isEmpty();
    }
    
    @Override
    public void addListener(final Listener listener) {
        this.listeners.add(listener);
    }
    
    private void notifyListenersOfChange() {
        for (final Listener listener : this.listeners) {
            listener.onChange();
        }
    }
}
