// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.input;

import mezz.jei.api.ingredients.IIngredientRegistry;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.ingredients.IngredientRegistry;
import mezz.jei.util.Log;
import mezz.jei.Internal;
import mezz.jei.util.ErrorUtil;
import javax.annotation.Nullable;
import java.awt.Rectangle;

public class ClickedIngredient<V> implements IClickedIngredient<V>
{
    private final V value;
    @Nullable
    private final Rectangle area;
    @Nullable
    private IOnClickHandler onClickHandler;
    private boolean allowsCheating;
    
    @Nullable
    public static <V> ClickedIngredient<V> create(final V value, @Nullable final Rectangle area) {
        ErrorUtil.checkNotNull(value, "value");
        final IngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
        final IIngredientHelper<V> ingredientHelper = ingredientRegistry.getIngredientHelper(value);
        try {
            if (ingredientHelper.isValidIngredient(value)) {
                return new ClickedIngredient<V>(value, area);
            }
            final String ingredientInfo = ingredientHelper.getErrorInfo(value);
            Log.get().error("Clicked invalid ingredient. Ingredient Info: {}", (Object)ingredientInfo);
        }
        catch (final RuntimeException e) {
            final String ingredientInfo2 = ingredientHelper.getErrorInfo(value);
            Log.get().error("Clicked invalid ingredient. Ingredient Info: {}", (Object)ingredientInfo2, (Object)e);
        }
        return null;
    }
    
    private ClickedIngredient(final V value, @Nullable final Rectangle area) {
        this.value = value;
        this.area = area;
    }
    
    @Override
    public V getValue() {
        return this.value;
    }
    
    @Nullable
    @Override
    public Rectangle getArea() {
        return this.area;
    }
    
    public void setAllowsCheating() {
        this.allowsCheating = true;
    }
    
    @Override
    public void setOnClickHandler(final IOnClickHandler onClickHandler) {
        this.onClickHandler = onClickHandler;
    }
    
    @Override
    public ItemStack getCheatItemStack() {
        if (this.allowsCheating) {
            final IIngredientRegistry ingredientRegistry = Internal.getIngredientRegistry();
            final IIngredientHelper<V> ingredientHelper = ingredientRegistry.getIngredientHelper(this.value);
            return ingredientHelper.getCheatItemStack(this.value);
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public void onClickHandled() {
        if (this.onClickHandler != null) {
            this.onClickHandler.onClick();
        }
    }
}
