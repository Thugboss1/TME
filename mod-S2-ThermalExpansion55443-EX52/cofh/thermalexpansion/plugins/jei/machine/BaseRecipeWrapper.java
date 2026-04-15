// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine;

import javax.annotation.Nullable;
import cofh.core.util.helpers.StringHelper;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public abstract class BaseRecipeWrapper extends BlankRecipeWrapper
{
    protected int energy;
    protected String uId;
    protected IDrawableAnimated energyMeter;
    
    public String getUid() {
        return this.uId;
    }
    
    @Nullable
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        final List<String> tooltip = new ArrayList<String>();
        if (this.energyMeter != null && mouseX > 2 && mouseX < 15 && mouseY > 8 && mouseY < 49) {
            tooltip.add(StringHelper.localize("info.cofh.energy") + ": " + StringHelper.formatNumber((long)this.energy) + " RF");
        }
        return tooltip;
    }
}
