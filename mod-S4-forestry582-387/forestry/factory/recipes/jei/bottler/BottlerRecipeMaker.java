// 
// Decompiled by Procyon v0.6.0
// 

package forestry.factory.recipes.jei.bottler;

import net.minecraftforge.fluids.capability.IFluidTankProperties;
import java.util.Iterator;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import net.minecraft.item.ItemStack;
import mezz.jei.api.ingredients.VanillaTypes;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.ingredients.IIngredientRegistry;

public class BottlerRecipeMaker
{
    private BottlerRecipeMaker() {
    }
    
    public static List<BottlerRecipeWrapper> getBottlerRecipes(final IIngredientRegistry ingredientRegistry) {
        final List<BottlerRecipeWrapper> recipes = new ArrayList<BottlerRecipeWrapper>();
        for (final ItemStack stack : ingredientRegistry.getAllIngredients(VanillaTypes.ITEM)) {
            if (stack.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null)) {
                final IFluidHandlerItem fluidHandler = (IFluidHandlerItem)stack.func_77946_l().getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (fluidHandler == null) {
                    continue;
                }
                if (hasDrainProperty((IFluidHandler)fluidHandler)) {
                    final FluidStack drainedFluid = fluidHandler.drain(Integer.MAX_VALUE, true);
                    if (drainedFluid != null) {
                        final ItemStack drained = fluidHandler.getContainer();
                        recipes.add(new BottlerRecipeWrapper(stack, drainedFluid, drained, false));
                    }
                }
                if (!hasFillProperty((IFluidHandler)fluidHandler)) {
                    continue;
                }
                final IFluidHandlerItem fillingCapability = (IFluidHandlerItem)stack.func_77946_l().getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                if (fillingCapability == null) {
                    continue;
                }
                for (final Fluid fluid : FluidRegistry.getRegisteredFluids().values()) {
                    final int testFill = fillingCapability.fill(new FluidStack(fluid, Integer.MAX_VALUE), false);
                    if (testFill > 0) {
                        final IFluidHandlerItem copiedCap = (IFluidHandlerItem)stack.func_77946_l().getCapability(CapabilityFluidHandler.FLUID_HANDLER_ITEM_CAPABILITY, (EnumFacing)null);
                        final int fill = copiedCap.fill(new FluidStack(fluid, Integer.MAX_VALUE), true);
                        final FluidStack filledFluid = new FluidStack(fluid, fill);
                        final ItemStack filled = copiedCap.getContainer();
                        recipes.add(new BottlerRecipeWrapper(stack, filledFluid, filled, true));
                    }
                }
            }
        }
        return recipes;
    }
    
    private static boolean hasDrainProperty(final IFluidHandler fluidHandler) {
        for (final IFluidTankProperties properties : fluidHandler.getTankProperties()) {
            if (properties.canDrain()) {
                return true;
            }
        }
        return false;
    }
    
    private static boolean hasFillProperty(final IFluidHandler fluidHandler) {
        for (final IFluidTankProperties properties : fluidHandler.getTankProperties()) {
            if (properties.canFill()) {
                return true;
            }
        }
        return false;
    }
}
