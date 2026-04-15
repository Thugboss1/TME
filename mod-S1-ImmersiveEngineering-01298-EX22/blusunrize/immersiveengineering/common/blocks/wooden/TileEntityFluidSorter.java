// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.wooden;

import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import java.util.ArrayList;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import java.util.HashSet;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.util.math.BlockPos;
import java.util.Set;
import net.minecraftforge.fluids.FluidStack;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityFluidSorter extends TileEntityIEBase implements IEBlockInterfaces.IGuiTile
{
    public byte[] sortWithNBT;
    public FluidStack[][] filters;
    private static Set<BlockPos> usedRouters;
    IFluidHandler[] insertionHandlers;
    
    public TileEntityFluidSorter() {
        this.sortWithNBT = new byte[] { 1, 1, 1, 1, 1, 1 };
        this.filters = new FluidStack[6][8];
        this.insertionHandlers = new IFluidHandler[] { (IFluidHandler)new SorterFluidHandler(this, EnumFacing.DOWN), (IFluidHandler)new SorterFluidHandler(this, EnumFacing.UP), (IFluidHandler)new SorterFluidHandler(this, EnumFacing.NORTH), (IFluidHandler)new SorterFluidHandler(this, EnumFacing.SOUTH), (IFluidHandler)new SorterFluidHandler(this, EnumFacing.WEST), (IFluidHandler)new SorterFluidHandler(this, EnumFacing.EAST) };
    }
    
    public int routeFluid(final EnumFacing inputSide, final FluidStack stack, final boolean doFill) {
        int ret = 0;
        if (!this.field_145850_b.field_72995_K && this.canRoute()) {
            final boolean first = this.startRouting();
            final EnumFacing[][] validOutputs = this.getValidOutputs(inputSide, stack);
            ret += this.doInsert(stack, validOutputs[0], doFill);
            ret += this.doInsert(stack, validOutputs[1], doFill);
            if (first) {
                TileEntityFluidSorter.usedRouters = null;
            }
        }
        return ret;
    }
    
    private boolean canRoute() {
        return TileEntityFluidSorter.usedRouters == null || !TileEntityFluidSorter.usedRouters.contains(this.field_174879_c);
    }
    
    private boolean startRouting() {
        final boolean first = TileEntityFluidSorter.usedRouters == null;
        if (first) {
            TileEntityFluidSorter.usedRouters = new HashSet<BlockPos>();
        }
        TileEntityFluidSorter.usedRouters.add(this.field_174879_c);
        return first;
    }
    
    private int doInsert(final FluidStack stack, final EnumFacing[] sides, final boolean doFill) {
        int ret = 0;
        for (int lengthFiltered = sides.length; lengthFiltered > 0 && stack.amount > 0; --lengthFiltered) {
            final int rand = Utils.RAND.nextInt(lengthFiltered);
            final EnumFacing currentSide = sides[rand];
            final TileEntity te = Utils.getExistingTileEntity(this.field_145850_b, this.field_174879_c.func_177972_a(currentSide));
            if (te != null && te.hasCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, currentSide.func_176734_d())) {
                final IFluidHandler fluidOut = (IFluidHandler)te.getCapability(CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY, currentSide.func_176734_d());
                assert fluidOut != null;
                final int filledHere = fluidOut.fill(stack, doFill);
                stack.amount -= filledHere;
                ret += filledHere;
            }
            sides[rand] = sides[lengthFiltered - 1];
        }
        return ret;
    }
    
    public boolean doNBT(final int side) {
        return side >= 0 && side < this.sortWithNBT.length && this.sortWithNBT[side] == 1;
    }
    
    @Override
    public boolean canOpenGui() {
        return true;
    }
    
    @Override
    public int getGuiID() {
        return 14;
    }
    
    @Override
    public TileEntity getGuiMaster() {
        return this;
    }
    
    @Override
    public void receiveMessageFromClient(final NBTTagCompound message) {
        if (message.func_74764_b("sideConfig")) {
            this.sortWithNBT = message.func_74770_j("sideConfig");
        }
        if (message.func_74764_b("filter_side")) {
            final int side = message.func_74762_e("filter_side");
            final int slot = message.func_74762_e("filter_slot");
            this.filters[side][slot] = FluidStack.loadFluidStackFromNBT(message.func_74775_l("filter"));
        }
        this.func_70296_d();
    }
    
    public EnumFacing[][] getValidOutputs(final EnumFacing inputSide, @Nullable final FluidStack fluidStack) {
        if (fluidStack == null) {
            return new EnumFacing[2][0];
        }
        final ArrayList<EnumFacing> validFilteredInvOuts = new ArrayList<EnumFacing>(6);
        final ArrayList<EnumFacing> validUnfilteredInvOuts = new ArrayList<EnumFacing>(6);
        for (final EnumFacing side : EnumFacing.values()) {
            if (side != inputSide && this.field_145850_b.func_175667_e(this.func_174877_v().func_177972_a(side))) {
                boolean unmapped = true;
                boolean allowed = false;
                for (final FluidStack filterStack : this.filters[side.ordinal()]) {
                    if (filterStack != null) {
                        unmapped = false;
                        boolean b = filterStack.getFluid() == fluidStack.getFluid();
                        if (this.doNBT(side.ordinal())) {
                            b &= FluidStack.areFluidStackTagsEqual(filterStack, fluidStack);
                        }
                        if (b) {
                            allowed = true;
                            break;
                        }
                    }
                }
                if (allowed) {
                    validFilteredInvOuts.add(side);
                }
                else if (unmapped) {
                    validUnfilteredInvOuts.add(side);
                }
            }
        }
        return new EnumFacing[][] { validFilteredInvOuts.toArray(new EnumFacing[0]), validUnfilteredInvOuts.toArray(new EnumFacing[0]) };
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.sortWithNBT = nbt.func_74770_j("sortWithNBT");
        for (int side = 0; side < 6; ++side) {
            final NBTTagList filterList = nbt.func_150295_c("filter_" + side, 10);
            for (int i = 0; i < filterList.func_74745_c(); ++i) {
                this.filters[side][i] = FluidStack.loadFluidStackFromNBT(filterList.func_150305_b(i));
            }
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74773_a("sortWithNBT", this.sortWithNBT);
        for (int side = 0; side < 6; ++side) {
            final NBTTagList filterList = new NBTTagList();
            for (int i = 0; i < this.filters[side].length; ++i) {
                final NBTTagCompound tag = new NBTTagCompound();
                if (this.filters[side][i] != null) {
                    this.filters[side][i].writeToNBT(tag);
                }
                filterList.func_74742_a((NBTBase)tag);
            }
            nbt.func_74782_a("filter_" + side, (NBTBase)filterList);
        }
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, final EnumFacing facing) {
        return (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && facing != null) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && facing != null) {
            return (T)this.insertionHandlers[facing.ordinal()];
        }
        return super.getCapability(capability, facing);
    }
    
    static {
        TileEntityFluidSorter.usedRouters = null;
    }
    
    static class SorterFluidHandler implements IFluidHandler
    {
        TileEntityFluidSorter tile;
        EnumFacing facing;
        
        SorterFluidHandler(final TileEntityFluidSorter tile, final EnumFacing facing) {
            this.tile = tile;
            this.facing = facing;
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            if (resource == null) {
                return 0;
            }
            return this.tile.routeFluid(this.facing, resource, doFill);
        }
        
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            return null;
        }
        
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            return null;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            return new IFluidTankProperties[] { (IFluidTankProperties)new FluidTankProperties((FluidStack)null, 0) };
        }
    }
}
