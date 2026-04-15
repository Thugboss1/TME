// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks;

import blusunrize.immersiveengineering.common.Config;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraftforge.energy.CapabilityEnergy;
import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.ImmersiveEngineering;
import net.minecraftforge.common.property.IExtendedBlockState;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.util.Mirror;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.Rotation;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.tileentity.TileEntity;

public abstract class TileEntityIEBase extends TileEntity
{
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.readCustomNBT(nbt, false);
    }
    
    public abstract void readCustomNBT(final NBTTagCompound p0, final boolean p1);
    
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        this.writeCustomNBT(nbt, false);
        return nbt;
    }
    
    public abstract void writeCustomNBT(final NBTTagCompound p0, final boolean p1);
    
    public SPacketUpdateTileEntity func_189518_D_() {
        final NBTTagCompound nbttagcompound = new NBTTagCompound();
        this.writeCustomNBT(nbttagcompound, true);
        return new SPacketUpdateTileEntity(this.field_174879_c, 3, nbttagcompound);
    }
    
    public NBTTagCompound func_189517_E_() {
        final NBTTagCompound nbt = super.func_189515_b(new NBTTagCompound());
        this.writeCustomNBT(nbt, true);
        return nbt;
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readCustomNBT(pkt.func_148857_g(), true);
    }
    
    public void func_189667_a(final Rotation rot) {
        if (rot != Rotation.NONE && this instanceof IEBlockInterfaces.IDirectionalTile && ((IEBlockInterfaces.IDirectionalTile)this).canRotate(EnumFacing.UP)) {
            EnumFacing f = ((IEBlockInterfaces.IDirectionalTile)this).getFacing();
            switch (rot) {
                case CLOCKWISE_90: {
                    f = f.func_176746_e();
                    break;
                }
                case CLOCKWISE_180: {
                    f = f.func_176734_d();
                    break;
                }
                case COUNTERCLOCKWISE_90: {
                    f = f.func_176735_f();
                    break;
                }
            }
            ((IEBlockInterfaces.IDirectionalTile)this).setFacing(f);
            this.func_70296_d();
            if (this.field_174879_c != null) {
                this.markBlockForUpdate(this.field_174879_c, null);
            }
        }
    }
    
    public void func_189668_a(final Mirror mirrorIn) {
        if (mirrorIn == Mirror.FRONT_BACK && this instanceof IEBlockInterfaces.IDirectionalTile) {
            ((IEBlockInterfaces.IDirectionalTile)this).setFacing(((IEBlockInterfaces.IDirectionalTile)this).getFacing());
            this.func_70296_d();
            if (this.field_174879_c != null) {
                this.markBlockForUpdate(this.field_174879_c, null);
            }
        }
    }
    
    public void receiveMessageFromClient(final NBTTagCompound message) {
    }
    
    public void receiveMessageFromServer(final NBTTagCompound message) {
    }
    
    public void onEntityCollision(final World world, final Entity entity) {
    }
    
    public boolean func_145842_c(final int id, final int type) {
        if (id == 0 || id == 255) {
            this.markContainingBlockForUpdate(null);
            return true;
        }
        if (id == 254) {
            final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (state instanceof IExtendedBlockState) {
                ImmersiveEngineering.proxy.removeStateFromSmartModelCache((IExtendedBlockState)state);
            }
            this.field_145850_b.func_184138_a(this.field_174879_c, state, state, 3);
            return true;
        }
        return super.func_145842_c(id, type);
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, IBlockState newState) {
        if (world.func_175667_e(pos)) {
            newState = world.func_180495_p(pos);
        }
        if (oldState.func_177230_c() != newState.func_177230_c() || !(oldState.func_177230_c() instanceof BlockIEBase) || !(newState.func_177230_c() instanceof BlockIEBase)) {
            return true;
        }
        final IProperty type = (IProperty)((BlockIEBase)oldState.func_177230_c()).getMetaProperty();
        return oldState.func_177229_b(type) != newState.func_177229_b(type);
    }
    
    public void markContainingBlockForUpdate(@Nullable final IBlockState newState) {
        this.markBlockForUpdate(this.func_174877_v(), newState);
    }
    
    public void markBlockForUpdate(final BlockPos pos, @Nullable IBlockState newState) {
        final IBlockState state = this.field_145850_b.func_180495_p(pos);
        if (newState == null) {
            newState = state;
        }
        this.field_145850_b.func_184138_a(pos, state, newState, 3);
        this.field_145850_b.func_175685_c(pos, newState.func_177230_c(), true);
    }
    
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY && this instanceof EnergyHelper.IIEInternalFluxConnector) {
            return ((EnergyHelper.IIEInternalFluxConnector)this).getCapabilityWrapper(facing) != null;
        }
        return super.hasCapability((Capability)capability, facing);
    }
    
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        if (capability == CapabilityEnergy.ENERGY && this instanceof EnergyHelper.IIEInternalFluxConnector) {
            return (T)((EnergyHelper.IIEInternalFluxConnector)this).getCapabilityWrapper(facing);
        }
        return (T)super.getCapability((Capability)capability, facing);
    }
    
    public double func_145833_n() {
        return super.func_145833_n() * Config.IEConfig.increasedTileRenderdistance * Config.IEConfig.increasedTileRenderdistance;
    }
}
