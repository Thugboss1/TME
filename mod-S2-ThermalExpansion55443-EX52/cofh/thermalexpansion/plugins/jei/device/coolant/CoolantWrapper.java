// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.device.coolant;

import javax.annotation.Nullable;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import cofh.thermalexpansion.block.dynamo.TileDynamoCompression;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.ArrayList;
import mezz.jei.api.IGuiHelper;
import mezz.jei.api.gui.IDrawableAnimated;
import net.minecraftforge.fluids.FluidStack;
import java.util.List;
import java.text.DecimalFormat;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelWrapper;

public class CoolantWrapper extends BaseFuelWrapper
{
    private static DecimalFormat decimalFormat;
    protected List<FluidStack> inputs;
    protected int factor;
    protected IDrawableAnimated durationFill;
    
    public CoolantWrapper(final IGuiHelper guiHelper, final FluidStack fuel, final int energy, final int factor) {
        final List<FluidStack> recipeInputs = new ArrayList<FluidStack>();
        recipeInputs.add(fuel);
        this.inputs = recipeInputs;
        this.energy = energy;
        this.factor = factor;
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getScaleFill(10);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getCoolantFill();
        this.durationFill = guiHelper.createAnimatedDrawable(progressDrawable, energy / (TileDynamoCompression.basePower * 10), IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, energy / (TileDynamoCompression.basePower * 100), IDrawableAnimated.StartDirection.TOP, true);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)FluidStack.class, (List)this.inputs);
    }
    
    @Override
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.durationFill.draw(minecraft, 34, 43);
        this.energyMeter.draw(minecraft, 71, 7);
        minecraft.field_71466_p.func_78276_b(StringHelper.formatNumber((long)this.energy) + " TC", 96, (recipeHeight - 9) / 2, 685776);
        minecraft.field_71466_p.func_78276_b(this.factor + "%", 96, 10 + (recipeHeight - 9) / 2, 13657355);
    }
    
    @Nullable
    @Override
    public List<String> getTooltipStrings(final int mouseX, final int mouseY) {
        return null;
    }
    
    static {
        CoolantWrapper.decimalFormat = new DecimalFormat("##0.00");
    }
}
