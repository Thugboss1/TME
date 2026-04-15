// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.plugins.jei.machine.transposer;

import mezz.jei.api.gui.IDrawableStatic;
import java.util.Iterator;
import java.util.List;
import mezz.jei.api.gui.IDrawableAnimated;
import cofh.thermalexpansion.block.machine.TileTransposer;
import cofh.thermalexpansion.plugins.jei.Drawables;
import java.util.Collections;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.fluids.FluidStack;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import mezz.jei.api.IGuiHelper;

public class TransposerRecipeWrapperContainer extends TransposerRecipeWrapper
{
    public TransposerRecipeWrapperContainer(final IGuiHelper guiHelper, final ItemStack container, final String uIdIn) {
        this.uId = uIdIn;
        final List<ItemStack> recipeInputs = new ArrayList<ItemStack>();
        final List<ItemStack> recipeOutputs = new ArrayList<ItemStack>();
        final List<FluidStack> recipeFluids = new ArrayList<FluidStack>();
        ItemStack inputStack = container.func_77946_l();
        final IFluidHandlerItem handler = (IFluidHandlerItem)inputStack.getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
        if (this.uId.equals("thermalexpansion.transposer_fill")) {
            for (final Fluid fluid : FluidRegistry.getRegisteredFluids().values()) {
                final int fill = handler.fill(new FluidStack(fluid, 1000), true);
                if (fill > 0) {
                    final FluidStack filledFluid = new FluidStack(fluid, fill);
                    final ItemStack outputStack = handler.getContainer().func_77946_l();
                    recipeInputs.add(container);
                    recipeOutputs.add(outputStack);
                    recipeFluids.add(filledFluid);
                    handler.drain(1000, true);
                }
            }
        }
        else {
            for (final Fluid fluid : FluidRegistry.getRegisteredFluids().values()) {
                final int fill = handler.fill(new FluidStack(fluid, 1000), true);
                if (fill > 0) {
                    inputStack = handler.getContainer().func_77946_l();
                    final FluidStack drainedFluid = handler.drain(1000, true);
                    if (drainedFluid == null) {
                        continue;
                    }
                    final ItemStack outputStack = handler.getContainer();
                    recipeInputs.add(inputStack);
                    recipeOutputs.add(outputStack);
                    recipeFluids.add(drainedFluid);
                }
            }
        }
        this.inputs = Collections.singletonList(recipeInputs);
        this.outputs = Collections.singletonList(recipeOutputs);
        if (this.uId.equals("thermalexpansion.transposer_fill")) {
            this.inputFluids = Collections.singletonList(recipeFluids);
            this.outputFluids = Collections.emptyList();
        }
        else {
            this.inputFluids = Collections.emptyList();
            this.outputFluids = Collections.singletonList(recipeFluids);
        }
        this.energy = 400;
        if (this.uId.equals("thermalexpansion.transposer_fill")) {
            this.progressBack = Drawables.getDrawables(guiHelper).getProgressLeft(2);
            final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgressLeft(2);
            final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressLeftFill(2);
            this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileTransposer.basePower, IDrawableAnimated.StartDirection.RIGHT, true);
            this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileTransposer.basePower, IDrawableAnimated.StartDirection.RIGHT, false);
        }
        else {
            this.progressBack = Drawables.getDrawables(guiHelper).getProgress(2);
            final IDrawableStatic fluidDrawable = Drawables.getDrawables(guiHelper).getProgress(2);
            final IDrawableStatic progressDrawable = Drawables.getDrawables(guiHelper).getProgressFill(2);
            this.fluid = guiHelper.createAnimatedDrawable(fluidDrawable, this.energy / TileTransposer.basePower, IDrawableAnimated.StartDirection.LEFT, true);
            this.progress = guiHelper.createAnimatedDrawable(progressDrawable, this.energy / TileTransposer.basePower, IDrawableAnimated.StartDirection.LEFT, false);
        }
        final IDrawableStatic speedDrawable = Drawables.getDrawables(guiHelper).getScaleFill(1);
        final IDrawableStatic energyDrawable = Drawables.getDrawables(guiHelper).getEnergyFill();
        this.speed = guiHelper.createAnimatedDrawable(speedDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
        this.energyMeter = guiHelper.createAnimatedDrawable(energyDrawable, 1000, IDrawableAnimated.StartDirection.TOP, true);
    }
}
