// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nullable;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.Config;
import javax.annotation.Nonnull;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.IRotationAcceptor;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityDynamo extends TileEntityIEBase implements EnergyHelper.IIEInternalFluxConnector, IEBlockInterfaces.IDirectionalTile, IRotationAcceptor
{
    public EnumFacing facing;
    EnergyHelper.IEForgeEnergyWrapper wrapper;
    
    public TileEntityDynamo() {
        this.facing = EnumFacing.NORTH;
        this.wrapper = new EnergyHelper.IEForgeEnergyWrapper(this, null);
    }
    
    @Override
    public void inputRotation(final double rotation, @Nonnull final EnumFacing side) {
        if (side != this.facing.func_176734_d()) {
            return;
        }
        int output = (int)(Config.IEConfig.Machines.dynamo_output * rotation);
        for (final EnumFacing fd : EnumFacing.field_82609_l) {
            final BlockPos outputPos = this.func_174877_v().func_177972_a(fd);
            final TileEntity te = Utils.getExistingTileEntity(this.field_145850_b, outputPos);
            output -= EnergyHelper.insertFlux(te, fd.func_176734_d(), output, false);
        }
    }
    
    @Override
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    @Override
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    @Override
    public int getFacingLimitation() {
        return 2;
    }
    
    @Override
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return true;
    }
    
    @Override
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    @Override
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("facing", this.facing.ordinal());
    }
    
    @Nonnull
    @Override
    public IEEnums.SideConfig getEnergySideConfig(@Nullable final EnumFacing facing) {
        return IEEnums.SideConfig.OUTPUT;
    }
    
    @Override
    public boolean canConnectEnergy(final EnumFacing from) {
        return true;
    }
    
    @Override
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        return this.wrapper;
    }
}
