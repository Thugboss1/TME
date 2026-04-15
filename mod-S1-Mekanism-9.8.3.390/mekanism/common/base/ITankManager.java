// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.base;

import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;
import net.minecraft.entity.player.EntityPlayerMP;
import mekanism.api.gas.GasStack;
import net.minecraftforge.fluids.FluidUtil;
import mekanism.api.gas.GasTank;
import mekanism.common.item.ItemGaugeDropper;
import net.minecraft.entity.player.EntityPlayer;

public interface ITankManager
{
    Object[] getTanks();
    
    public static class DropperHandler
    {
        public static void useDropper(final EntityPlayer player, final Object tank, final int button) {
            final ItemStack stack = player.field_71071_by.func_70445_o();
            if (stack.func_190926_b() || !(stack.func_77973_b() instanceof ItemGaugeDropper)) {
                return;
            }
            final ItemGaugeDropper dropper = (ItemGaugeDropper)stack.func_77973_b();
            if (!stack.func_190926_b()) {
                if (tank instanceof GasTank) {
                    final GasTank gasTank = (GasTank)tank;
                    final int dropperStored = (dropper.getGas(stack) != null) ? dropper.getGas(stack).amount : 0;
                    if (dropper.getGas(stack) != null && gasTank.getGas() != null && !dropper.getGas(stack).isGasEqual(gasTank.getGas())) {
                        return;
                    }
                    if (button == 0) {
                        if (FluidUtil.getFluidContained(stack) != null || gasTank.getGas() == null) {
                            return;
                        }
                        final int toInsert = Math.min(gasTank.getStored(), ItemGaugeDropper.CAPACITY - dropperStored);
                        final GasStack drawn = gasTank.draw(toInsert, true);
                        if (drawn != null) {
                            dropper.setGas(stack, new GasStack(drawn.getGas(), dropperStored + drawn.amount));
                        }
                        ((EntityPlayerMP)player).func_71120_a(player.field_71070_bA);
                    }
                    else if (button == 1) {
                        if (FluidUtil.getFluidContained(stack) != null || gasTank.getNeeded() == 0) {
                            return;
                        }
                        int toExtract = Math.min(gasTank.getNeeded(), dropperStored);
                        toExtract = gasTank.receive(new GasStack(dropper.getGas(stack).getGas(), toExtract), true);
                        dropper.setGas(stack, new GasStack(dropper.getGas(stack).getGas(), dropperStored - toExtract));
                        ((EntityPlayerMP)player).func_71120_a(player.field_71070_bA);
                    }
                    else if (button == 2) {
                        gasTank.setGas(null);
                    }
                }
                else if (tank instanceof FluidTank) {
                    final FluidTank fluidTank = (FluidTank)tank;
                    final int dropperStored = (FluidUtil.getFluidContained(stack) != null) ? FluidUtil.getFluidContained(stack).amount : 0;
                    if (FluidUtil.getFluidContained(stack) != null && fluidTank.getFluid() != null && !FluidUtil.getFluidContained(stack).isFluidEqual(fluidTank.getFluid())) {
                        return;
                    }
                    if (button == 0) {
                        if (dropper.getGas(stack) != null || fluidTank.getFluid() == null) {
                            return;
                        }
                        final int toInsert = Math.min(fluidTank.getFluidAmount(), ItemGaugeDropper.CAPACITY - dropperStored);
                        FluidUtil.getFluidHandler(stack).fill(fluidTank.drain(toInsert, true), true);
                        ((EntityPlayerMP)player).func_71120_a(player.field_71070_bA);
                    }
                    else if (button == 1) {
                        if (dropper.getGas(stack) != null || fluidTank.getCapacity() - fluidTank.getFluidAmount() == 0) {
                            return;
                        }
                        final int toExtract = Math.min(fluidTank.getCapacity() - fluidTank.getFluidAmount(), dropperStored);
                        fluidTank.fill(FluidUtil.getFluidHandler(stack).drain(toExtract, true), true);
                        ((EntityPlayerMP)player).func_71120_a(player.field_71070_bA);
                    }
                    else if (button == 2) {
                        fluidTank.setFluid((FluidStack)null);
                    }
                }
            }
        }
    }
}
