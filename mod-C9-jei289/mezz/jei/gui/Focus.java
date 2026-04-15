// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.gui;

import mezz.jei.util.ErrorUtil;
import mezz.jei.api.ingredients.IIngredientHelper;
import mezz.jei.util.LegacyUtil;
import mezz.jei.Internal;
import mezz.jei.api.recipe.IFocus;

public class Focus<V> implements IFocus<V>
{
    private final Mode mode;
    private final V value;
    
    public Focus(final Mode mode, final V value) {
        this.mode = mode;
        final IIngredientHelper<V> ingredientHelper = Internal.getIngredientRegistry().getIngredientHelper(value);
        this.value = LegacyUtil.getIngredientCopy(value, ingredientHelper);
        checkInternal(this);
    }
    
    @Override
    public V getValue() {
        return this.value;
    }
    
    @Override
    public Mode getMode() {
        return this.mode;
    }
    
    public static <V> Focus<V> check(final IFocus<V> focus) {
        ErrorUtil.checkNotNull(focus, "focus");
        if (focus instanceof Focus) {
            checkInternal(focus);
            return (Focus)focus;
        }
        return new Focus<V>(focus.getMode(), focus.getValue());
    }
    
    private static void checkInternal(final IFocus<?> focus) {
        ErrorUtil.checkNotNull(focus.getMode(), "focus mode");
        final Object value = focus.getValue();
        ErrorUtil.checkIsValidIngredient(value, "focus value");
    }
}
