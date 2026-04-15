// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util.compat.jei.blastfurnace;

import java.awt.Color;
import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.resources.I18n;
import blusunrize.immersiveengineering.common.util.Utils;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraft.item.ItemStack;
import java.util.List;
import mezz.jei.api.recipe.IRecipeWrapper;

public class BlastFurnaceFuelWrapper implements IRecipeWrapper
{
    private final List<ItemStack> fuel;
    private static final String S_BURNTIME;
    private final String burnTime;
    private final IDrawableAnimated flame;
    
    public BlastFurnaceFuelWrapper(final IGuiHelper guiHelper, final List<ItemStack> fuel, final int burnTime) {
        this.fuel = fuel;
        this.burnTime = I18n.func_135052_a("desc.immersiveengineering.info.seconds", new Object[] { Utils.formatDouble(burnTime / 20.0f, "0.##") });
        final ResourceLocation furnaceBackgroundLocation = new ResourceLocation("minecraft", "textures/gui/container/furnace.png");
        final IDrawableStatic flameDrawable = guiHelper.createDrawable(furnaceBackgroundLocation, 176, 0, 14, 14);
        this.flame = guiHelper.createAnimatedDrawable(flameDrawable, burnTime, IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.fuel);
    }
    
    public void drawInfo(@Nonnull final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        minecraft.field_71466_p.func_78276_b(BlastFurnaceFuelWrapper.S_BURNTIME, 24, 8, Color.gray.getRGB());
        minecraft.field_71466_p.func_78276_b(this.burnTime, 24, 18, Color.gray.getRGB());
    }
    
    static {
        S_BURNTIME = I18n.func_135052_a("desc.immersiveengineering.info.blastFuelTime", new Object[0]);
    }
}
