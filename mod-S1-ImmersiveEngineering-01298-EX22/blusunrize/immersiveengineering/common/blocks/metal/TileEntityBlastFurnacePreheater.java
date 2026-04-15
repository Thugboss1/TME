// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nonnull;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityBlastFurnacePreheater extends TileEntityIEBase implements EnergyHelper.IIEInternalFluxHandler, IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.IHasDummyBlocks
{
    public boolean active;
    public int dummy;
    public FluxStorage energyStorage;
    public EnumFacing facing;
    public float angle;
    public long lastRenderTick;
    EnergyHelper.IEForgeEnergyWrapper wrapper;
    
    public TileEntityBlastFurnacePreheater() {
        this.dummy = 0;
        this.energyStorage = new FluxStorage(8000);
        this.facing = EnumFacing.NORTH;
        this.angle = 0.0f;
        this.lastRenderTick = -1L;
        this.wrapper = new EnergyHelper.IEForgeEnergyWrapper(this, EnumFacing.UP);
    }
    
    public int doSpeedup() {
        final int consumed = Config.IEConfig.Machines.preheater_consumption;
        if (this.energyStorage.extractEnergy(consumed, true) == consumed) {
            if (!this.active) {
                this.active = true;
                this.markContainingBlockForUpdate(null);
            }
            this.energyStorage.extractEnergy(consumed, false);
            return 1;
        }
        if (this.active) {
            this.active = false;
            this.markContainingBlockForUpdate(null);
        }
        return 0;
    }
    
    @Override
    public boolean isDummy() {
        return this.dummy > 0;
    }
    
    @Override
    public void placeDummies(final BlockPos pos, final IBlockState state, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        for (int i = 1; i <= 2; ++i) {
            this.field_145850_b.func_175656_a(pos.func_177982_a(0, i, 0), state);
            ((TileEntityBlastFurnacePreheater)this.field_145850_b.func_175625_s(pos.func_177982_a(0, i, 0))).dummy = i;
            ((TileEntityBlastFurnacePreheater)this.field_145850_b.func_175625_s(pos.func_177982_a(0, i, 0))).facing = this.facing;
        }
    }
    
    @Override
    public void breakDummies(final BlockPos pos, final IBlockState state) {
        for (int i = 0; i <= 2; ++i) {
            if (this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0)) instanceof TileEntityBlastFurnacePreheater) {
                this.field_145850_b.func_175698_g(this.func_174877_v().func_177982_a(0, -this.dummy, 0).func_177982_a(0, i, 0));
            }
        }
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.dummy = nbt.func_74762_e("dummy");
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.energyStorage.readFromNBT(nbt);
        this.active = nbt.func_74767_n("active");
        if (descPacket) {
            this.markContainingBlockForUpdate(null);
        }
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74768_a("dummy", this.dummy);
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74757_a("active", this.active);
        this.energyStorage.writeToNBT(nbt);
    }
    
    @Nonnull
    @Override
    public FluxStorage getFluxStorage() {
        if (this.dummy > 0) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy, 0));
            if (te instanceof TileEntityBlastFurnacePreheater) {
                return ((TileEntityBlastFurnacePreheater)te).getFluxStorage();
            }
        }
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        return (this.dummy == 2 && facing == EnumFacing.UP) ? IEEnums.SideConfig.INPUT : IEEnums.SideConfig.NONE;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (this.dummy == 2 && facing == EnumFacing.UP) {
            return this.wrapper;
        }
        return null;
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
        return false;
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
    public void afterRotation(final EnumFacing oldDir, final EnumFacing newDir) {
        for (int i = 0; i <= 2; ++i) {
            final TileEntity te = this.field_145850_b.func_175625_s(this.func_174877_v().func_177982_a(0, -this.dummy + i, 0));
            if (te instanceof TileEntityBlastFurnacePreheater) {
                ((TileEntityBlastFurnacePreheater)te).setFacing(newDir);
                te.func_70296_d();
                ((TileEntityBlastFurnacePreheater)te).markContainingBlockForUpdate(null);
            }
        }
    }
}
