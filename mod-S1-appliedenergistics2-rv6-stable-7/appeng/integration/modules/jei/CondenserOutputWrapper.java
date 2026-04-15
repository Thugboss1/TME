// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import net.minecraft.client.Minecraft;
import javax.annotation.Nullable;
import net.minecraft.client.resources.I18n;
import com.google.common.base.Splitter;
import java.util.Collections;
import java.util.List;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawable;
import net.minecraftforge.fml.client.config.HoverChecker;
import appeng.api.config.CondenserOutput;
import net.minecraft.item.ItemStack;
import mezz.jei.api.recipe.IRecipeWrapper;

class CondenserOutputWrapper implements IRecipeWrapper
{
    private final ItemStack outputItem;
    private final CondenserOutput condenserOutput;
    private final HoverChecker buttonHoverChecker;
    private final IDrawable buttonIcon;
    
    CondenserOutputWrapper(final CondenserOutput condenserOutput, final ItemStack outputItem, final IDrawable buttonIcon) {
        this.condenserOutput = condenserOutput;
        this.outputItem = outputItem;
        this.buttonIcon = buttonIcon;
        this.buttonHoverChecker = new HoverChecker(28, 44, 78, 94, 0);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setOutput((Class)ItemStack.class, (Object)this.outputItem);
    }
    
    public CondenserOutput getCondenserOutput() {
        return this.condenserOutput;
    }
    
    @Nullable
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        if (this.buttonHoverChecker.checkHover(mouseX, mouseY)) {
            String key = null;
            switch (this.condenserOutput) {
                case MATTER_BALLS: {
                    key = "gui.tooltips.appliedenergistics2.MatterBalls";
                    break;
                }
                case SINGULARITY: {
                    key = "gui.tooltips.appliedenergistics2.Singularity";
                    break;
                }
                default: {
                    return Collections.emptyList();
                }
            }
            return Splitter.on("\\n").splitToList((CharSequence)I18n.func_135052_a(key, new Object[] { this.condenserOutput.requiredPower }));
        }
        return Collections.emptyList();
    }
    
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.buttonIcon.draw(minecraft);
    }
}
