// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.ingredients;

import net.minecraftforge.fml.common.ProgressManager;
import javax.annotation.Nullable;
import mezz.jei.api.ingredients.IIngredientRenderer;
import mezz.jei.api.ingredients.IIngredientHelper;
import java.util.Collection;
import java.util.Iterator;
import java.util.Comparator;
import mezz.jei.api.recipe.IIngredientType;
import mezz.jei.gui.ingredients.IIngredientListElement;
import net.minecraft.util.NonNullList;
import mezz.jei.startup.IModIdHelper;
import mezz.jei.api.ingredients.IIngredientRegistry;

public final class IngredientListElementFactory
{
    private static final IngredientOrderTracker ORDER_TRACKER;
    
    private IngredientListElementFactory() {
    }
    
    public static NonNullList<IIngredientListElement> createBaseList(final IIngredientRegistry ingredientRegistry, final IModIdHelper modIdHelper) {
        final NonNullList<IIngredientListElement> ingredientListElements = (NonNullList<IIngredientListElement>)NonNullList.func_191196_a();
        for (final IIngredientType<?> ingredientType : ingredientRegistry.getRegisteredIngredientTypes()) {
            addToBaseList(ingredientListElements, ingredientRegistry, ingredientType, modIdHelper);
        }
        ingredientListElements.sort((Comparator)IngredientListElementComparator.INSTANCE);
        return ingredientListElements;
    }
    
    public static <V> NonNullList<IIngredientListElement<V>> createList(final IIngredientRegistry ingredientRegistry, final IIngredientType<V> ingredientType, final Collection<V> ingredients, final IModIdHelper modIdHelper) {
        final IIngredientHelper<V> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
        final IIngredientRenderer<V> ingredientRenderer = ingredientRegistry.getIngredientRenderer(ingredientType);
        final NonNullList<IIngredientListElement<V>> list = (NonNullList<IIngredientListElement<V>>)NonNullList.func_191196_a();
        for (final V ingredient : ingredients) {
            if (ingredient != null) {
                final int orderIndex = IngredientListElementFactory.ORDER_TRACKER.getOrderIndex(ingredient, ingredientHelper);
                final IngredientListElement<V> ingredientListElement = IngredientListElement.create(ingredient, ingredientHelper, ingredientRenderer, modIdHelper, orderIndex);
                if (ingredientListElement == null) {
                    continue;
                }
                list.add((Object)ingredientListElement);
            }
        }
        return list;
    }
    
    @Nullable
    public static <V> IIngredientListElement<V> createUnorderedElement(final IIngredientRegistry ingredientRegistry, final IIngredientType<V> ingredientType, final V ingredient, final IModIdHelper modIdHelper) {
        final IIngredientHelper<V> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
        final IIngredientRenderer<V> ingredientRenderer = ingredientRegistry.getIngredientRenderer(ingredientType);
        return IngredientListElement.create(ingredient, ingredientHelper, ingredientRenderer, modIdHelper, 0);
    }
    
    private static <V> void addToBaseList(final NonNullList<IIngredientListElement> baseList, final IIngredientRegistry ingredientRegistry, final IIngredientType<V> ingredientType, final IModIdHelper modIdHelper) {
        final IIngredientHelper<V> ingredientHelper = ingredientRegistry.getIngredientHelper(ingredientType);
        final IIngredientRenderer<V> ingredientRenderer = ingredientRegistry.getIngredientRenderer(ingredientType);
        final Collection<V> ingredients = ingredientRegistry.getAllIngredients(ingredientType);
        final ProgressManager.ProgressBar progressBar = ProgressManager.push("Registering ingredients: " + ingredientType.getIngredientClass().getSimpleName(), ingredients.size());
        for (final V ingredient : ingredients) {
            progressBar.step("");
            if (ingredient != null) {
                final int orderIndex = IngredientListElementFactory.ORDER_TRACKER.getOrderIndex(ingredient, ingredientHelper);
                final IngredientListElement<V> ingredientListElement = IngredientListElement.create(ingredient, ingredientHelper, ingredientRenderer, modIdHelper, orderIndex);
                if (ingredientListElement == null) {
                    continue;
                }
                baseList.add((Object)ingredientListElement);
            }
        }
        ProgressManager.pop(progressBar);
    }
    
    static {
        ORDER_TRACKER = new IngredientOrderTracker();
    }
}
