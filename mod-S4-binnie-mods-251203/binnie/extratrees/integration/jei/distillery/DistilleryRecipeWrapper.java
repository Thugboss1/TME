// 
// Decompiled by Procyon v0.6.0
// 

package binnie.extratrees.integration.jei.distillery;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import binnie.core.api.gui.IPoint;
import binnie.core.api.gui.ITexture;
import binnie.core.gui.geometry.Point;
import binnie.extratrees.machines.distillery.window.ControlDistilleryProgress;
import binnie.core.gui.CraftGUI;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import net.minecraftforge.fluids.FluidStack;
import mezz.jei.api.recipe.IRecipeWrapper;

public class DistilleryRecipeWrapper implements IRecipeWrapper
{
    private final int level;
    private final FluidStack input;
    private final FluidStack output;
    
    public DistilleryRecipeWrapper(final int level, final FluidStack input, final FluidStack output) {
        this.level = level;
        this.input = input;
        this.output = output;
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInput((Class)FluidStack.class, (Object)this.input);
        ingredients.setOutput((Class)FluidStack.class, (Object)this.output);
    }
    
    @SideOnly(Side.CLIENT)
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        CraftGUI.RENDER.texture(ControlDistilleryProgress.OUTPUT, new Point(47, 14 + this.level * 15));
    }
}
