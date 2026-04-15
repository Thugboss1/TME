// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.dynamo.reactant;

import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.Minecraft;
import mezz.jei.api.ingredients.IIngredients;
import mezz.jei.api.gui.IDrawableStatic;
import mezz.jei.api.gui.IDrawableAnimated;
import cofh.thermalexpansion.plugins.jei.Drawables;
import cofh.thermalexpansion.block.dynamo.TileDynamoReactant;
import net.minecraftforge.fluids.FluidRegistry;
import java.util.ArrayList;
import cofh.thermalexpansion.util.managers.dynamo.ReactantManager;
import mezz.jei.api.IGuiHelper;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import java.util.List;
import cofh.thermalexpansion.plugins.jei.dynamo.BaseFuelWrapper;

public class ReactantFuelWrapper extends BaseFuelWrapper
{
    protected List<ItemStack> inputs;
    protected List<FluidStack> inputFluids;
    
    public ReactantFuelWrapper(final IGuiHelper guiHelper, final ReactantManager.Reaction reaction) {
        this(guiHelper, reaction, "thermalexpansion.reactant");
    }
    
    public ReactantFuelWrapper(final IGuiHelper guiHelper, final ReactantManager.Reaction reaction, final String uIdIn) {
        this.uId = uIdIn;
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        recipeInputs.add(reaction.getReactant());
        final List<FluidStack> recipeFluids = new ArrayList<FluidStack>();
        recipeFluids.add(new FluidStack(FluidRegistry.getFluid(reaction.getFluidName()), TileDynamoReactant.fluidAmount));
        this.inputs = recipeInputs;
        this.inputFluids = recipeFluids;
        this.energy = reaction.getEnergy();
        final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getScaleFill(5);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.durationFill = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileDynamoReactant.basePower, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.BOTTOM, false);
    }
    
    public void getIngredients(final IIngredients ingredients) {
        ingredients.setInputs((Class)ItemStack.class, (List)this.inputs);
        ingredients.setInputs((Class)FluidStack.class, (List)this.inputFluids);
    }
    
    @Override
    public void drawInfo(final Minecraft minecraft, final int recipeWidth, final int recipeHeight, final int mouseX, final int mouseY) {
        this.durationFill.draw(minecraft, 22, 43);
        this.energyMeter.draw(minecraft, 71, 7);
        minecraft.field_71466_p.func_78276_b(StringHelper.formatNumber((long)this.energy) + " RF", 96, (recipeHeight - 9) / 2, 8421504);
    }
}
