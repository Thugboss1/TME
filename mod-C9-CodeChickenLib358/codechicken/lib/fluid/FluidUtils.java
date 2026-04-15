// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.fluid;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraftforge.fluids.capability.templates.EmptyFluidHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.EnumFacing;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.Fluid;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.common.capabilities.Capability;

public class FluidUtils
{
    @CapabilityInject(IFluidHandler.class)
    public static final Capability<IFluidHandler> FLUID_HANDLER;
    public static int B;
    public static FluidStack water;
    public static FluidStack lava;
    
    public static FluidStack copy(FluidStack liquid, final int quantity) {
        liquid = liquid.copy();
        liquid.amount = quantity;
        return liquid;
    }
    
    public static FluidStack read(final NBTTagCompound tag) {
        final FluidStack stack = FluidStack.loadFluidStackFromNBT(tag);
        return (stack != null) ? stack : emptyFluid();
    }
    
    public static NBTTagCompound write(final FluidStack fluid, final NBTTagCompound tag) {
        return (fluid == null || fluid.getFluid() == null) ? tag : fluid.writeToNBT(tag);
    }
    
    public static int getLuminosity(final FluidStack stack, final double density) {
        final Fluid fluid = stack.getFluid();
        if (fluid == null) {
            return 0;
        }
        int light = fluid.getLuminosity(stack);
        if (fluid.isGaseous()) {
            light *= (int)density;
        }
        return light;
    }
    
    public static FluidStack emptyFluid() {
        return new FluidStack(FluidUtils.water, 0);
    }
    
    public static boolean hasFluidHandler(final TileEntity tile, final EnumFacing face) {
        return tile != null && tile.hasCapability((Capability)FluidUtils.FLUID_HANDLER, face);
    }
    
    public static boolean hasFluidHandler(final TileEntity tile, final int face) {
        return hasFluidHandler(tile, EnumFacing.field_82609_l[face]);
    }
    
    public static boolean hasFluidHandler(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return hasFluidHandler(world.func_175625_s(pos), face);
    }
    
    public static boolean hasFluidHandler(final IBlockAccess world, final BlockPos pos, final int face) {
        return hasFluidHandler(world.func_175625_s(pos), face);
    }
    
    public static IFluidHandler getFluidHandler_Raw(final TileEntity tile, final EnumFacing face) {
        return (IFluidHandler)tile.getCapability((Capability)FluidUtils.FLUID_HANDLER, face);
    }
    
    public static IFluidHandler getFluidHandler_Raw(final TileEntity tile, final int face) {
        return getFluidHandler_Raw(tile, EnumFacing.field_82609_l[face]);
    }
    
    public static IFluidHandler getFluidHandler_Raw(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return getFluidHandler_Raw(world.func_175625_s(pos), face);
    }
    
    public static IFluidHandler getFluidHandler_Raw(final IBlockAccess world, final BlockPos pos, final int face) {
        return getFluidHandler_Raw(world.func_175625_s(pos), face);
    }
    
    public static IFluidHandler getFluidHandlerOr(final TileEntity tile, final EnumFacing face, final IFluidHandler _default) {
        final IFluidHandler handler = hasFluidHandler(tile, face) ? getFluidHandler_Raw(tile, face) : null;
        return (handler != null) ? handler : _default;
    }
    
    public static IFluidHandler getFluidHandlerOr(final TileEntity tile, final int face, final IFluidHandler _default) {
        return hasFluidHandler(tile, face) ? getFluidHandler_Raw(tile, face) : _default;
    }
    
    public static IFluidHandler getFluidHandlerOr(final IBlockAccess world, final BlockPos pos, final EnumFacing face, final IFluidHandler _default) {
        return getFluidHandlerOr(world.func_175625_s(pos), face, _default);
    }
    
    public static IFluidHandler getFluidHandlerOr(final IBlockAccess world, final BlockPos pos, final int face, final IFluidHandler _default) {
        return getFluidHandlerOr(world.func_175625_s(pos), face, _default);
    }
    
    public static IFluidHandler getFluidHandler(final TileEntity tile, final EnumFacing face) {
        return getFluidHandlerOr(tile, face, null);
    }
    
    public static IFluidHandler getFluidHandler(final TileEntity tile, final int face) {
        return getFluidHandlerOr(tile, face, null);
    }
    
    public static IFluidHandler getFluidHandler(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return getFluidHandlerOr(world, pos, face, null);
    }
    
    public static IFluidHandler getFluidHandler(final IBlockAccess world, final BlockPos pos, final int face) {
        return getFluidHandlerOr(world, pos, face, null);
    }
    
    public static IFluidHandler getFluidHandlerOrEmpty(final TileEntity tile, final EnumFacing face) {
        return getFluidHandlerOr(tile, face, (IFluidHandler)EmptyFluidHandler.INSTANCE);
    }
    
    public static IFluidHandler getFluidHandlerOrEmpty(final TileEntity tile, final int face) {
        return getFluidHandlerOr(tile, face, (IFluidHandler)EmptyFluidHandler.INSTANCE);
    }
    
    public static IFluidHandler getFluidHandlerOrEmpty(final IBlockAccess world, final BlockPos pos, final EnumFacing face) {
        return getFluidHandlerOr(world.func_175625_s(pos), face, (IFluidHandler)EmptyFluidHandler.INSTANCE);
    }
    
    public static IFluidHandler getFluidHandlerOrEmpty(final IBlockAccess world, final BlockPos pos, final int face) {
        return getFluidHandlerOr(world.func_175625_s(pos), face, (IFluidHandler)EmptyFluidHandler.INSTANCE);
    }
    
    static {
        FLUID_HANDLER = null;
        FluidUtils.B = 1000;
        FluidUtils.water = new FluidStack(FluidRegistry.WATER, 1000);
        FluidUtils.lava = new FluidStack(FluidRegistry.LAVA, 1000);
    }
}
