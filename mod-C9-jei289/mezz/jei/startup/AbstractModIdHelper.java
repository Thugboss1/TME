// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.startup;

import java.util.Collection;
import java.util.ArrayList;
import mezz.jei.config.Config;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientHelper;

public abstract class AbstractModIdHelper implements IModIdHelper
{
    @Override
    public <T> String getModNameForIngredient(final T ingredient, final IIngredientHelper<T> ingredientHelper) {
        final String modId = ingredientHelper.getModId(ingredient);
        return this.getModNameForModId(modId);
    }
    
    @Override
    public <T> List<String> addModNameToIngredientTooltip(final List<String> tooltip, final T ingredient, final IIngredientHelper<T> ingredientHelper) {
        final String modNameFormat = Config.getModNameFormat();
        if (modNameFormat.isEmpty()) {
            return tooltip;
        }
        final String modId = ingredientHelper.getDisplayModId(ingredient);
        final String modName = this.getFormattedModNameForModId(modId);
        if (modName == null) {
            return tooltip;
        }
        final List<String> tooltipCopy = new ArrayList<String>(tooltip);
        tooltipCopy.add(modName);
        return tooltipCopy;
    }
}
