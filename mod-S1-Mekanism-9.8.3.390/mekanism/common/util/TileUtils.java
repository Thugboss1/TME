// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.util;

import java.util.Set;
import net.minecraft.tileentity.TileEntity;
import java.util.EnumSet;
import net.minecraft.util.EnumFacing;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import net.minecraft.item.ItemStack;
import mekanism.api.gas.GasStack;
import mekanism.common.PacketHandler;
import io.netty.buffer.ByteBuf;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidTank;
import mekanism.api.gas.GasTank;
import mekanism.api.TileNetworkList;
import net.minecraft.nbt.NBTTagCompound;

public class TileUtils
{
    private static final NBTTagCompound EMPTY_TAG_COMPOUND;
    
    public static void addTankData(final TileNetworkList data, final GasTank tank) {
        if (tank.getGas() != null) {
            data.add((Object)tank.getGas().write(new NBTTagCompound()));
        }
        else {
            data.add((Object)TileUtils.EMPTY_TAG_COMPOUND);
        }
    }
    
    public static void addTankData(final TileNetworkList data, final FluidTank tank) {
        addFluidStack(data, tank.getFluid());
    }
    
    public static void addFluidStack(final TileNetworkList data, final FluidStack stack) {
        if (stack != null) {
            data.add((Object)stack.writeToNBT(new NBTTagCompound()));
        }
        else {
            data.add((Object)TileUtils.EMPTY_TAG_COMPOUND);
        }
    }
    
    public static void readTankData(final ByteBuf dataStream, final GasTank tank) {
        tank.setGas(GasStack.readFromNBT(PacketHandler.readNBT(dataStream)));
    }
    
    public static void readTankData(final ByteBuf dataStream, final FluidTank tank) {
        tank.setFluid(readFluidStack(dataStream));
    }
    
    public static FluidStack readFluidStack(final ByteBuf dataStream) {
        return FluidStack.loadFluidStackFromNBT(PacketHandler.readNBT(dataStream));
    }
    
    public static boolean receiveGas(final ItemStack stack, final GasTank tank) {
        if (!stack.func_190926_b() && (tank.getGas() == null || tank.getStored() < tank.getMaxGas())) {
            tank.receive(GasUtils.removeGas(stack, tank.getGasType(), tank.getNeeded()), true);
            return true;
        }
        return false;
    }
    
    public static void drawGas(final ItemStack stack, final GasTank tank) {
        drawGas(stack, tank, true);
    }
    
    public static void drawGas(final ItemStack stack, final GasTank tank, final boolean doDraw) {
        if (!stack.func_190926_b() && tank.getGas() != null) {
            tank.draw(GasUtils.addGas(stack, tank.getGas()), doDraw);
        }
    }
    
    public static void emitGas(final TileEntityBasicBlock tile, final GasTank tank, final int gasOutput, final EnumFacing facing) {
        if (tank.getGas() != null) {
            final GasStack toSend = new GasStack(tank.getGas().getGas(), Math.min(tank.getStored(), gasOutput));
            tank.draw(GasUtils.emit(toSend, tile, EnumSet.of(facing)), true);
        }
    }
    
    static {
        EMPTY_TAG_COMPOUND = new NBTTagCompound();
    }
}
