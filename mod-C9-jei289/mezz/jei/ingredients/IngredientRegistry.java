// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.Item;
import net.minecraft.item.ItemEnchantedBook;
import java.util.ArrayList;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraft.enchantment.EnchantmentData;
import mezz.jei.config.Config;
import mezz.jei.gui.ingredients.IIngredientListElement;
import java.util.Set;
import mezz.jei.Internal;
import javax.annotation.Nullable;
import java.util.Collections;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.potion.PotionHelper;
import mezz.jei.util.Log;
import mezz.jei.util.ErrorUtil;
import net.minecraft.tileentity.TileEntityFurnace;
import java.util.Iterator;
import mezz.jei.api.ingredients.VanillaTypes;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import com.google.common.collect.ImmutableMap;
import mezz.jei.util.IngredientSet;
import mezz.jei.api.recipe.IIngredientType;
import java.util.Map;
import mezz.jei.startup.IModIdHelper;
import mezz.jei.api.ingredients.IIngredientRegistry;

public class IngredientRegistry implements IIngredientRegistry
{
    private final IModIdHelper modIdHelper;
    private final IngredientBlacklistInternal blacklist;
    private final Map<IIngredientType, IngredientSet> ingredientsMap;
    private final ImmutableMap<IIngredientType, IIngredientHelper> ingredientHelperMap;
    private final ImmutableMap<IIngredientType, IIngredientRenderer> ingredientRendererMap;
    private final ImmutableMap<Class, IIngredientType> ingredientTypeMap;
    private final NonNullList<ItemStack> fuels;
    private final NonNullList<ItemStack> potionIngredients;
    
    public IngredientRegistry(final IModIdHelper modIdHelper, final IngredientBlacklistInternal blacklist, final Map<IIngredientType, IngredientSet> ingredientsMap, final ImmutableMap<IIngredientType, IIngredientHelper> ingredientHelperMap, final ImmutableMap<IIngredientType, IIngredientRenderer> ingredientRendererMap) {
        this.fuels = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.potionIngredients = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        this.modIdHelper = modIdHelper;
        this.blacklist = blacklist;
        this.ingredientsMap = ingredientsMap;
        this.ingredientHelperMap = ingredientHelperMap;
        this.ingredientRendererMap = ingredientRendererMap;
        final ImmutableMap.Builder<Class, IIngredientType> ingredientTypeBuilder = (ImmutableMap.Builder<Class, IIngredientType>)ImmutableMap.builder();
        for (final IIngredientType ingredientType : ingredientsMap.keySet()) {
            ingredientTypeBuilder.put((Object)ingredientType.getIngredientClass(), (Object)ingredientType);
        }
        this.ingredientTypeMap = (ImmutableMap<Class, IIngredientType>)ingredientTypeBuilder.build();
        for (final ItemStack itemStack : this.getAllIngredients(VanillaTypes.ITEM)) {
            this.getStackProperties(itemStack);
        }
    }
    
    private void getStackProperties(final ItemStack itemStack) {
        try {
            if (TileEntityFurnace.func_145954_b(itemStack)) {
                this.fuels.add((Object)itemStack);
            }
        }
        catch (final RuntimeException | LinkageError e) {
            final String itemStackInfo = ErrorUtil.getItemStackInfo(itemStack);
            Log.get().error("Failed to check if item is fuel {}.", (Object)itemStackInfo, (Object)e);
        }
        try {
            if (PotionHelper.func_185205_a(itemStack)) {
                this.potionIngredients.add((Object)itemStack);
            }
        }
        catch (final RuntimeException | LinkageError e) {
            final String itemStackInfo = ErrorUtil.getItemStackInfo(itemStack);
            Log.get().error("Failed to check if item is a potion ingredient {}.", (Object)itemStackInfo, (Object)e);
        }
    }
    
    @Deprecated
    @Override
    public <V> List<V> getIngredients(final Class<V> ingredientClass) {
        ErrorUtil.checkNotNull(ingredientClass, "ingredientClass");
        final IIngredientType<V> ingredientType = this.getIngredientType((Class<? extends V>)ingredientClass);
        final IngredientSet<V> ingredients = this.ingredientsMap.get(ingredientType);
        if (ingredients == null) {
            return (List<V>)ImmutableList.of();
        }
        return (List<V>)ImmutableList.copyOf((Collection)ingredients);
    }
    
    @Override
    public <V> Collection<V> getAllIngredients(final IIngredientType<V> ingredientType) {
        final IngredientSet<V> ingredients = this.ingredientsMap.get(ingredientType);
        if (ingredients == null) {
            return (Collection<V>)Collections.emptySet();
        }
        return Collections.unmodifiableCollection((Collection<? extends V>)ingredients);
    }
    
    @Nullable
    public <V> V getIngredientByUid(final IIngredientType<V> ingredientType, final String uid) {
        final IngredientSet<V> ingredients = this.ingredientsMap.get(ingredientType);
        if (ingredients == null) {
            return null;
        }
        return ingredients.getByUid(uid);
    }
    
    @Deprecated
    @Override
    public <V> Collection<V> getAllIngredients(final Class<V> ingredientClass) {
        final IIngredientType<V> ingredientType = this.getIngredientType((Class<? extends V>)ingredientClass);
        return this.getAllIngredients(ingredientType);
    }
    
    public <V> boolean isValidIngredient(final V ingredient) {
        try {
            final IIngredientHelper<V> ingredientHelper = this.getIngredientHelper(ingredient);
            return ingredientHelper.isValidIngredient(ingredient);
        }
        catch (final RuntimeException ignored) {
            return false;
        }
    }
    
    @Override
    public <V> IIngredientHelper<V> getIngredientHelper(final V ingredient) {
        ErrorUtil.checkNotNull(ingredient, "ingredient");
        final IIngredientType<V> ingredientType = this.getIngredientType(ingredient);
        return this.getIngredientHelper(ingredientType);
    }
    
    @Override
    public <V> IIngredientHelper<V> getIngredientHelper(final IIngredientType<V> ingredientType) {
        ErrorUtil.checkNotNull(ingredientType, "ingredientType");
        final IIngredientHelper<V> ingredientHelper = (IIngredientHelper<V>)this.ingredientHelperMap.get((Object)ingredientType);
        if (ingredientHelper != null) {
            return ingredientHelper;
        }
        throw new IllegalArgumentException("Unknown ingredient type: " + ingredientType);
    }
    
    @Deprecated
    @Override
    public <V> IIngredientHelper<V> getIngredientHelper(final Class<? extends V> ingredientClass) {
        ErrorUtil.checkNotNull(ingredientClass, "ingredientClass");
        final IIngredientType<V> ingredientType = this.getIngredientType(ingredientClass);
        return this.getIngredientHelper(ingredientType);
    }
    
    @Override
    public <V> IIngredientRenderer<V> getIngredientRenderer(final V ingredient) {
        ErrorUtil.checkNotNull(ingredient, "ingredient");
        final IIngredientType<V> ingredientType = this.getIngredientType(ingredient);
        return this.getIngredientRenderer(ingredientType);
    }
    
    @Override
    public <V> IIngredientRenderer<V> getIngredientRenderer(final IIngredientType<V> ingredientType) {
        ErrorUtil.checkNotNull(ingredientType, "ingredientType");
        final IIngredientRenderer<V> ingredientRenderer = (IIngredientRenderer<V>)this.ingredientRendererMap.get((Object)ingredientType);
        if (ingredientRenderer == null) {
            throw new IllegalArgumentException("Could not find ingredient renderer for " + ingredientType);
        }
        return ingredientRenderer;
    }
    
    @Deprecated
    @Override
    public <V> IIngredientRenderer<V> getIngredientRenderer(final Class<? extends V> ingredientClass) {
        ErrorUtil.checkNotNull(ingredientClass, "ingredientClass");
        final IIngredientType<V> ingredientType = this.getIngredientType(ingredientClass);
        return this.getIngredientRenderer(ingredientType);
    }
    
    @Override
    public Collection<IIngredientType> getRegisteredIngredientTypes() {
        return (Collection<IIngredientType>)this.ingredientTypeMap.values();
    }
    
    @Deprecated
    @Override
    public Collection<Class> getRegisteredIngredientClasses() {
        return (Collection<Class>)this.ingredientTypeMap.keySet();
    }
    
    @Override
    public List<ItemStack> getFuels() {
        return Collections.unmodifiableList((List<? extends ItemStack>)this.fuels);
    }
    
    @Override
    public List<ItemStack> getPotionIngredients() {
        return Collections.unmodifiableList((List<? extends ItemStack>)this.potionIngredients);
    }
    
    @Override
    public <V> void addIngredientsAtRuntime(final IIngredientType<V> ingredientType, final Collection<V> ingredients) {
        this.addIngredientsAtRuntime(ingredientType, ingredients, Internal.getIngredientFilter());
    }
    
    @Deprecated
    @Override
    public <V> void addIngredientsAtRuntime(final Class<V> ingredientClass, final List<V> ingredients) {
        final IIngredientType<V> ingredientType = this.getIngredientType((Class<? extends V>)ingredientClass);
        this.addIngredientsAtRuntime(ingredientType, ingredients);
    }
    
    @Deprecated
    @Override
    public <V> void addIngredientsAtRuntime(final Class<V> ingredientClass, final Collection<V> ingredients) {
        final IIngredientType<V> ingredientType = this.getIngredientType((Class<? extends V>)ingredientClass);
        this.addIngredientsAtRuntime(ingredientType, ingredients);
    }
    
    public <V> void addIngredientsAtRuntime(final IIngredientType<V> ingredientType, final Collection<V> ingredients, final IngredientFilter ingredientFilter) {
        ErrorUtil.assertMainThread();
        ErrorUtil.checkNotNull(ingredientType, "ingredientType");
        ErrorUtil.checkNotEmpty(ingredients, "ingredients");
        final Collection<EnchantmentData> enchantmentData = this.hack_getBookEnchantmentData(ingredientType, ingredients);
        if (!enchantmentData.isEmpty()) {
            this.addIngredientsAtRuntime(VanillaTypes.ENCHANT, enchantmentData, ingredientFilter);
            if (ingredients.isEmpty()) {
                return;
            }
        }
        Log.get().info("Ingredients are being added at runtime: {} {}", (Object)ingredients.size(), (Object)ingredientType.getIngredientClass().getName());
        final IIngredientHelper<V> ingredientHelper = this.getIngredientHelper(ingredientType);
        final Set<V> set = this.ingredientsMap.computeIfAbsent(ingredientType, k -> IngredientSet.create(ingredientType, (IIngredientHelper<Object>)ingredientHelper));
        for (final V ingredient : ingredients) {
            set.add(ingredient);
            if (ingredient instanceof ItemStack) {
                this.getStackProperties((ItemStack)ingredient);
            }
        }
        final NonNullList<IIngredientListElement<V>> ingredientListElements = IngredientListElementFactory.createList(this, ingredientType, ingredients, this.modIdHelper);
        for (final IIngredientListElement<V> element : ingredientListElements) {
            final List<IIngredientListElement<V>> matchingElements = ingredientFilter.findMatchingElements(element);
            if (!matchingElements.isEmpty()) {
                for (final IIngredientListElement<V> matchingElement : matchingElements) {
                    this.blacklist.removeIngredientFromBlacklist(matchingElement.getIngredient(), ingredientHelper);
                    ingredientFilter.updateHiddenState(matchingElement);
                }
                if (!Config.isDebugModeEnabled()) {
                    continue;
                }
                Log.get().debug("Updated ingredient: {}", (Object)ingredientHelper.getErrorInfo(element.getIngredient()));
            }
            else {
                this.blacklist.removeIngredientFromBlacklist(element.getIngredient(), ingredientHelper);
                ingredientFilter.addIngredient(element);
                if (!Config.isDebugModeEnabled()) {
                    continue;
                }
                Log.get().debug("Added ingredient: {}", (Object)ingredientHelper.getErrorInfo(element.getIngredient()));
            }
        }
        ingredientFilter.invalidateCache();
    }
    
    @Deprecated
    @Override
    public <V> void removeIngredientsAtRuntime(final Class<V> ingredientClass, final List<V> ingredients) {
        final IIngredientType<V> ingredientType = this.getIngredientType((Class<? extends V>)ingredientClass);
        this.removeIngredientsAtRuntime(ingredientType, ingredients, Internal.getIngredientFilter());
    }
    
    @Deprecated
    @Override
    public <V> void removeIngredientsAtRuntime(final Class<V> ingredientClass, final Collection<V> ingredients) {
        final IIngredientType<V> ingredientType = this.getIngredientType((Class<? extends V>)ingredientClass);
        this.removeIngredientsAtRuntime(ingredientType, ingredients, Internal.getIngredientFilter());
    }
    
    @Override
    public <V> void removeIngredientsAtRuntime(final IIngredientType<V> ingredientType, final Collection<V> ingredients) {
        this.removeIngredientsAtRuntime(ingredientType, ingredients, Internal.getIngredientFilter());
    }
    
    @Override
    public <V> IIngredientType<V> getIngredientType(final V ingredient) {
        ErrorUtil.checkNotNull(ingredient, "ingredient");
        final Class<? extends V> ingredientClass = (Class<? extends V>)ingredient.getClass();
        return this.getIngredientType(ingredientClass);
    }
    
    @Override
    public <V> IIngredientType<V> getIngredientType(final Class<? extends V> ingredientClass) {
        ErrorUtil.checkNotNull(ingredientClass, "ingredientClass");
        final IIngredientType<V> ingredientType = (IIngredientType<V>)this.ingredientTypeMap.get((Object)ingredientClass);
        if (ingredientType != null) {
            return ingredientType;
        }
        for (final IIngredientType<?> type : this.ingredientTypeMap.values()) {
            if (type.getIngredientClass().isAssignableFrom(ingredientClass)) {
                final IIngredientType<V> castType = (IIngredientType<V>)type;
                return castType;
            }
        }
        throw new IllegalArgumentException("Unknown ingredient class: " + ingredientClass);
    }
    
    public <V> void removeIngredientsAtRuntime(final IIngredientType<V> ingredientType, final Collection<V> ingredients, final IngredientFilter ingredientFilter) {
        ErrorUtil.assertMainThread();
        ErrorUtil.checkNotNull(ingredientType, "ingredientType");
        ErrorUtil.checkNotEmpty(ingredients, "ingredients");
        final Collection<EnchantmentData> enchantmentData = this.hack_getBookEnchantmentData(ingredientType, ingredients);
        if (!enchantmentData.isEmpty()) {
            this.removeIngredientsAtRuntime(VanillaTypes.ENCHANT, enchantmentData, ingredientFilter);
            if (ingredients.isEmpty()) {
                return;
            }
        }
        Log.get().info("Ingredients are being removed at runtime: {} {}", (Object)ingredients.size(), (Object)ingredientType.getIngredientClass().getName());
        final IngredientSet<V> set = this.ingredientsMap.get(ingredientType);
        if (set != null) {
            set.removeAll(ingredients);
        }
        final IIngredientHelper<V> ingredientHelper = this.getIngredientHelper(ingredientType);
        final NonNullList<IIngredientListElement<V>> ingredientListElements = IngredientListElementFactory.createList(this, ingredientType, ingredients, this.modIdHelper);
        for (final IIngredientListElement<V> element : ingredientListElements) {
            final List<IIngredientListElement<V>> matchingElements = ingredientFilter.findMatchingElements(element);
            if (matchingElements.isEmpty()) {
                final V ingredient = element.getIngredient();
                final String errorInfo = ingredientHelper.getErrorInfo(ingredient);
                Log.get().error("Could not find any matching ingredients to remove: {}", (Object)errorInfo);
            }
            else if (Config.isDebugModeEnabled()) {
                Log.get().debug("Removed ingredient: {}", (Object)ingredientHelper.getErrorInfo(element.getIngredient()));
            }
            for (final IIngredientListElement<V> matchingElement : matchingElements) {
                this.blacklist.addIngredientToBlacklist(matchingElement.getIngredient(), ingredientHelper);
                matchingElement.setVisible(false);
            }
        }
        ingredientFilter.invalidateCache();
    }
    
    public <V> boolean isIngredientVisible(final V ingredient, final IngredientFilter ingredientFilter) {
        final IIngredientType<V> ingredientType = this.getIngredientType(ingredient);
        final IIngredientListElement<V> element = IngredientListElementFactory.createUnorderedElement(this, ingredientType, ingredient, this.modIdHelper);
        if (element == null) {
            return false;
        }
        final List<IIngredientListElement<V>> matchingElements = ingredientFilter.findMatchingElements(element);
        if (matchingElements.isEmpty()) {
            return true;
        }
        for (final IIngredientListElement matchingElement : matchingElements) {
            if (matchingElement.isVisible()) {
                return true;
            }
        }
        return false;
    }
    
    private <V> Collection<EnchantmentData> hack_getBookEnchantmentData(final IIngredientType<V> ingredientType, final Collection<V> ingredients) {
        if (ingredientType == VanillaTypes.ITEM) {
            final List<EnchantmentData> enchantmentData = new ArrayList<EnchantmentData>();
            final Iterator<V> iterator = ingredients.iterator();
            while (iterator.hasNext()) {
                final V ingredient = iterator.next();
                final ItemStack itemStack = (ItemStack)VanillaTypes.ITEM.getIngredientClass().cast(ingredient);
                final EnchantmentData bookEnchantmentData = this.getBookEnchantmentData(itemStack);
                if (bookEnchantmentData != null) {
                    enchantmentData.add(bookEnchantmentData);
                    iterator.remove();
                }
            }
            return enchantmentData;
        }
        return (Collection<EnchantmentData>)Collections.emptyList();
    }
    
    @Nullable
    private EnchantmentData getBookEnchantmentData(final ItemStack itemStack) {
        final Item item = itemStack.func_77973_b();
        if (item instanceof ItemEnchantedBook) {
            final NBTTagList enchantments = ItemEnchantedBook.func_92110_g(itemStack);
            return this.getBookEnchantmentData(enchantments);
        }
        return null;
    }
    
    @Nullable
    private EnchantmentData getBookEnchantmentData(final NBTTagList enchantments) {
        EnchantmentData bookEnchantment = null;
        for (final NBTBase nbt : enchantments) {
            if (nbt instanceof NBTTagCompound) {
                final NBTTagCompound nbttagcompound = (NBTTagCompound)nbt;
                final int id = nbttagcompound.func_74765_d("id");
                final int level = nbttagcompound.func_74765_d("lvl");
                final Enchantment enchantment = Enchantment.func_185262_c(id);
                if (enchantment == null || level <= 0) {
                    continue;
                }
                if (bookEnchantment != null) {
                    return null;
                }
                bookEnchantment = new EnchantmentData(enchantment, level);
            }
        }
        return bookEnchantment;
    }
}
