// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import net.minecraftforge.fluids.capability.FluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidTankProperties;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.math.Vec3i;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.util.Utils;
import net.minecraftforge.fluids.FluidStack;
import javax.annotation.Nonnull;
import net.minecraftforge.fluids.IFluidTank;
import net.minecraftforge.fluids.capability.CapabilityFluidHandler;
import javax.annotation.Nullable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;

public abstract class TileEntityMultiblockPart<T extends TileEntityMultiblockPart<T>> extends TileEntityIEBase implements ITickable, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IBlockBounds, IEBlockInterfaces.IGeneralMultiblock
{
    public boolean formed;
    public int field_174879_c;
    public int[] offset;
    public boolean mirrored;
    public EnumFacing facing;
    public long onlyLocalDissassembly;
    protected final int[] structureDimensions;
    
    protected TileEntityMultiblockPart(final int[] structureDimensions) {
        this.formed = false;
        this.field_174879_c = -1;
        this.offset = new int[] { 0, 0, 0 };
        this.mirrored = false;
        this.facing = EnumFacing.NORTH;
        this.onlyLocalDissassembly = -1L;
        this.structureDimensions = structureDimensions;
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 2;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return false;
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return false;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return false;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.formed = nbt.func_74767_n("formed");
        this.field_174879_c = nbt.func_74762_e("pos");
        this.offset = nbt.func_74759_k("offset");
        this.mirrored = nbt.func_74767_n("mirrored");
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74757_a("formed", this.formed);
        nbt.func_74768_a("pos", this.field_174879_c);
        nbt.func_74783_a("offset", this.offset);
        nbt.func_74757_a("mirrored", this.mirrored);
        nbt.func_74768_a("facing", this.facing.ordinal());
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.getAccessibleFluidTanks(facing).length > 0) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityFluidHandler.FLUID_HANDLER_CAPABILITY && this.getAccessibleFluidTanks(facing).length > 0) {
            return (T)new MultiblockFluidWrapper(this, facing);
        }
        return super.getCapability(capability, facing);
    }
    
    @Nonnull
    protected abstract IFluidTank[] getAccessibleFluidTanks(@Nullable final EnumFacing p0);
    
    protected abstract boolean canFillTankFrom(final int p0, final EnumFacing p1, final FluidStack p2);
    
    protected abstract boolean canDrainTankFrom(final int p0, final EnumFacing p1);
    
    public void func_145843_s() {
        super.func_145843_s();
    }
    
    public static boolean _Immovable() {
        return true;
    }
    
    @Nullable
    public T master() {
        if (this.offset[0] == 0 && this.offset[1] == 0 && this.offset[2] == 0) {
            return (T)this;
        }
        final BlockPos masterPos = this.func_174877_v().func_177982_a(-this.offset[0], -this.offset[1], -this.offset[2]);
        final TileEntity te = Utils.getExistingTileEntity(this.field_145850_b, masterPos);
        return (T)(this.getClass().isInstance(te) ? ((TileEntityMultiblockPart)te) : null);
    }
    
    public void updateMasterBlock(final IBlockState state, final boolean blockUpdate) {
        final T master = this.master();
        if (master != null) {
            master.func_70296_d();
            if (blockUpdate) {
                master.markContainingBlockForUpdate(state);
            }
        }
    }
    
    public boolean isDummy() {
        return this.offset[0] != 0 || this.offset[1] != 0 || this.offset[2] != 0;
    }
    
    public boolean isLogicDummy() {
        return this.isDummy();
    }
    
    public abstract ItemStack getOriginalBlock();
    
    public void disassemble() {
        if (this.formed && !this.field_145850_b.field_72995_K) {
            final BlockPos startPos = this.getOrigin();
            final BlockPos masterPos = this.func_174877_v().func_177982_a(-this.offset[0], -this.offset[1], -this.offset[2]);
            final long time = this.field_145850_b.func_82737_E();
            for (int yy = 0; yy < this.structureDimensions[0]; ++yy) {
                for (int ll = 0; ll < this.structureDimensions[1]; ++ll) {
                    for (int ww = 0; ww < this.structureDimensions[2]; ++ww) {
                        final int w = this.mirrored ? (-ww) : ww;
                        final BlockPos pos = startPos.func_177967_a(this.facing, ll).func_177967_a(this.facing.func_176746_e(), w).func_177982_a(0, yy, 0);
                        ItemStack s = ItemStack.field_190927_a;
                        final TileEntity te = this.field_145850_b.func_175625_s(pos);
                        if (te instanceof TileEntityMultiblockPart) {
                            final TileEntityMultiblockPart part = (TileEntityMultiblockPart)te;
                            final Vec3i diff = (Vec3i)pos.func_177973_b((Vec3i)masterPos);
                            if (part.offset[0] != diff.func_177958_n() || part.offset[1] != diff.func_177956_o()) {
                                continue;
                            }
                            if (part.offset[2] != diff.func_177952_p()) {
                                continue;
                            }
                            if (time != part.onlyLocalDissassembly) {
                                s = part.getOriginalBlock();
                                part.formed = false;
                            }
                        }
                        if (pos.equals((Object)this.func_174877_v())) {
                            s = this.getOriginalBlock();
                        }
                        final IBlockState state = Utils.getStateFromItemStack(s);
                        if (state != null) {
                            if (pos.equals((Object)this.func_174877_v())) {
                                this.field_145850_b.func_72838_d((Entity)new EntityItem(this.field_145850_b, pos.func_177958_n() + 0.5, pos.func_177956_o() + 0.5, pos.func_177952_p() + 0.5, s));
                            }
                            else {
                                this.replaceStructureBlock(pos, state, s, yy, ll, ww);
                            }
                        }
                    }
                }
            }
        }
    }
    
    public BlockPos getOrigin() {
        return this.getBlockPosForPos(0);
    }
    
    public BlockPos getBlockPosForPos(final int targetPos) {
        final int blocksPerLevel = this.structureDimensions[1] * this.structureDimensions[2];
        final int distH = targetPos / blocksPerLevel - this.field_174879_c / blocksPerLevel;
        final int distL = targetPos % blocksPerLevel / this.structureDimensions[2] - this.field_174879_c % blocksPerLevel / this.structureDimensions[2];
        final int distW = targetPos % this.structureDimensions[2] - this.field_174879_c % this.structureDimensions[2];
        final int w = this.mirrored ? (-distW) : distW;
        return this.func_174877_v().func_177967_a(this.facing, distL).func_177967_a(this.facing.func_176746_e(), w).func_177982_a(0, distH, 0);
    }
    
    public void replaceStructureBlock(final BlockPos pos, final IBlockState state, final ItemStack stack, final int h, final int l, final int w) {
        if (state.func_177230_c() == this.func_145838_q()) {
            this.field_145850_b.func_175698_g(pos);
        }
        this.field_145850_b.func_175656_a(pos, state);
        final TileEntity tile = this.field_145850_b.func_175625_s(pos);
        if (tile instanceof IEBlockInterfaces.ITileDrop) {
            ((IEBlockInterfaces.ITileDrop)tile).readOnPlacement(null, stack);
        }
    }
    
    public static class MultiblockFluidWrapper implements IFluidHandler
    {
        final TileEntityMultiblockPart multiblock;
        final EnumFacing side;
        
        public MultiblockFluidWrapper(final TileEntityMultiblockPart multiblock, final EnumFacing side) {
            this.multiblock = multiblock;
            this.side = side;
        }
        
        public IFluidTankProperties[] getTankProperties() {
            if (!this.multiblock.formed) {
                return new IFluidTankProperties[0];
            }
            final IFluidTank[] tanks = this.multiblock.getAccessibleFluidTanks(this.side);
            final IFluidTankProperties[] array = new IFluidTankProperties[tanks.length];
            for (int i = 0; i < tanks.length; ++i) {
                array[i] = (IFluidTankProperties)new FluidTankProperties(tanks[i].getFluid(), tanks[i].getCapacity());
            }
            return array;
        }
        
        public int fill(final FluidStack resource, final boolean doFill) {
            if (!this.multiblock.formed || resource == null) {
                return 0;
            }
            final IFluidTank[] tanks = this.multiblock.getAccessibleFluidTanks(this.side);
            int fill = -1;
            for (int i = 0; i < tanks.length; ++i) {
                final IFluidTank tank = tanks[i];
                if (tank != null && this.multiblock.canFillTankFrom(i, this.side, resource) && tank.getFluid() != null && tank.getFluid().isFluidEqual(resource)) {
                    fill = tank.fill(resource, doFill);
                    if (fill > 0) {
                        break;
                    }
                }
            }
            if (fill == -1) {
                for (int i = 0; i < tanks.length; ++i) {
                    final IFluidTank tank = tanks[i];
                    if (tank != null && this.multiblock.canFillTankFrom(i, this.side, resource)) {
                        fill = tank.fill(resource, doFill);
                        if (fill > 0) {
                            break;
                        }
                    }
                }
            }
            if (fill > 0) {
                this.multiblock.updateMasterBlock(null, true);
            }
            return (fill < 0) ? 0 : fill;
        }
        
        @Nullable
        public FluidStack drain(final FluidStack resource, final boolean doDrain) {
            if (!this.multiblock.formed || resource == null) {
                return null;
            }
            final IFluidTank[] tanks = this.multiblock.getAccessibleFluidTanks(this.side);
            FluidStack drain = null;
            for (int i = 0; i < tanks.length; ++i) {
                final IFluidTank tank = tanks[i];
                if (tank != null && this.multiblock.canDrainTankFrom(i, this.side)) {
                    if (tank instanceof IFluidHandler) {
                        drain = ((IFluidHandler)tank).drain(resource, doDrain);
                    }
                    else {
                        drain = tank.drain(resource.amount, doDrain);
                    }
                    if (drain != null) {
                        break;
                    }
                }
            }
            if (drain != null) {
                this.multiblock.updateMasterBlock(null, true);
            }
            return drain;
        }
        
        @Nullable
        public FluidStack drain(final int maxDrain, final boolean doDrain) {
            if (!this.multiblock.formed || maxDrain == 0) {
                return null;
            }
            final IFluidTank[] tanks = this.multiblock.getAccessibleFluidTanks(this.side);
            FluidStack drain = null;
            for (int i = 0; i < tanks.length; ++i) {
                final IFluidTank tank = tanks[i];
                if (tank != null && this.multiblock.canDrainTankFrom(i, this.side)) {
                    drain = tank.drain(maxDrain, doDrain);
                    if (drain != null) {
                        break;
                    }
                }
            }
            if (drain != null) {
                this.multiblock.updateMasterBlock(null, true);
            }
            return drain;
        }
    }
}
