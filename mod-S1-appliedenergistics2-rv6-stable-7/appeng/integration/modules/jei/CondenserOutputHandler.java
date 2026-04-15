// 
// Decompiled by Procyon v0.6.0
// 

package appeng.integration.modules.jei;

import mezz.jei.api.recipe.IRecipeWrapper;
import net.minecraft.util.ResourceLocation;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawable;
import net.minecraft.item.ItemStack;
import appeng.api.config.CondenserOutput;
import mezz.jei.api.recipe.IRecipeWrapperFactory;

class CondenserOutputHandler implements IRecipeWrapperFactory<CondenserOutput>
{
    private final ItemStack matterBall;
    private final ItemStack singularity;
    private final IDrawable iconButtonMatterBall;
    private final IDrawable iconButtonSingularity;
    
    public CondenserOutputHandler(final IGuiHelper guiHelper, final ItemStack matterBall, final ItemStack singularity) {
        this.matterBall = matterBall;
        this.singularity = singularity;
        final ResourceLocation statesLocation = new ResourceLocation("appliedenergistics2", "textures/guis/states.png");
        this.iconButtonMatterBall = (IDrawable)guiHelper.createDrawable(statesLocation, 16, 112, 14, 14, 28, 0, 78, 0);
        this.iconButtonSingularity = (IDrawable)guiHelper.createDrawable(statesLocation, 32, 112, 14, 14, 28, 0, 78, 0);
    }
    
    public IRecipeWrapper getRecipeWrapper(final CondenserOutput recipe) {
        switch (recipe) {
            case MATTER_BALLS: {
                return (IRecipeWrapper)new CondenserOutputWrapper(recipe, this.matterBall, this.iconButtonMatterBall);
            }
            case SINGULARITY: {
                return (IRecipeWrapper)new CondenserOutputWrapper(recipe, this.singularity, this.iconButtonSingularity);
            }
            default: {
                return null;
            }
        }
    }
}
