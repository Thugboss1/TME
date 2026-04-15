// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.Minecraft;
import mezz.jei.api.gui.IDrawableAnimated;
import mezz.jei.api.recipe.BlankRecipeWrapper;

public abstract class BaseFuelWrapper extends BlankRecipeWrapper
{
    protected String uId;
    protected int energy;
    protected IDrawableAnimated durationFill;
    protected IDrawableAnimated energyMeter;
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.durationFill.draw(minecraft, 34, 43);
        this.energyMeter.draw(minecraft, 71, 7);
        minecraft.field_71466_p.func_78276_b(StringHelper.formatNumber((long)this.energy) + " RF", 96, (recipeHeight - 9) / 2, 8421504);
    }
    
    @Nullable
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        final List<String> tooltip = new ArrayList<String>();
        if (mouseX > 71 && mouseX < 84 && mouseY > 7 && mouseY < 48) {
            tooltip.add(StringHelper.localize("info.cofh.energy") + ": " + StringHelper.formatNumber((long)this.energy) + " RF");
        }
        return tooltip;
    }
}
