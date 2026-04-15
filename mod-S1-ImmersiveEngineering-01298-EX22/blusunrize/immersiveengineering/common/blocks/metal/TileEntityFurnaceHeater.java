// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.metal;

import net.minecraft.entity.EntityLivingBase;
import blusunrize.immersiveengineering.api.IEEnums;
import javax.annotation.Nonnull;
import net.minecraft.nbt.NBTTagCompound;
import blusunrize.immersiveengineering.api.IEProperties;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import blusunrize.immersiveengineering.api.tool.ExternalHeaterHandler;
import blusunrize.immersiveengineering.common.util.Utils;
import blusunrize.immersiveengineering.common.Config;
import net.minecraft.util.EnumFacing;
import blusunrize.immersiveengineering.api.energy.immersiveflux.FluxStorage;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.util.EnergyHelper;
import net.minecraft.util.ITickable;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityFurnaceHeater extends TileEntityIEBase implements ITickable, EnergyHelper.IIEInternalFluxHandler, IEBlockInterfaces.IActiveState, IEBlockInterfaces.IDirectionalTile
{
    public FluxStorage energyStorage;
    public boolean active;
    public EnumFacing facing;
    EnergyHelper.IEForgeEnergyWrapper wrapper;
    
    public TileEntityFurnaceHeater() {
        this.energyStorage = new FluxStorage(32000, Math.max(256, Math.max(Config.IEConfig.Machines.heater_consumption, Config.IEConfig.Machines.heater_speedupConsumption)));
        this.active = false;
        this.facing = EnumFacing.NORTH;
        this.wrapper = new EnergyHelper.IEForgeEnergyWrapper(this, this.facing);
    }
    
    public void func_73660_a() {
        if (!this.field_145850_b.field_72995_K) {
            final boolean a = this.active;
            final boolean redstonePower = this.field_145850_b.func_175687_A(this.func_174877_v()) > 0;
            if (this.active && !redstonePower) {
                this.active = false;
            }
            if (this.energyStorage.getEnergyStored() > 3200 || a) {
                for (final EnumFacing fd : EnumFacing.field_82609_l) {
                    final TileEntity tileEntity = Utils.getExistingTileEntity(this.field_145850_b, this.func_174877_v().func_177972_a(fd));
                    int consumed = 0;
                    if (tileEntity != null) {
                        if (tileEntity instanceof ExternalHeaterHandler.IExternalHeatable) {
                            consumed = ((ExternalHeaterHandler.IExternalHeatable)tileEntity).doHeatTick(this.energyStorage.getEnergyStored(), redstonePower);
                        }
                        else {
                            final ExternalHeaterHandler.HeatableAdapter adapter = ExternalHeaterHandler.getHeatableAdapter(tileEntity.getClass());
                            if (adapter != null) {
                                consumed = adapter.doHeatTick(tileEntity, this.energyStorage.getEnergyStored(), redstonePower);
                            }
                        }
                    }
                    if (consumed > 0) {
                        this.energyStorage.extractEnergy(consumed, false);
                        if (!this.active) {
                            this.active = true;
                        }
                    }
                }
            }
            if (this.active != a) {
                this.func_70296_d();
                this.markContainingBlockForUpdate(null);
                this.field_145850_b.func_175641_c(this.func_174877_v(), this.func_145838_q(), 1, (int)(this.active ? 1 : 0));
            }
        }
    }
    
    public IEProperties.PropertyBoolInverted getBoolProperty(final Class<? extends IEBlockInterfaces.IUsesBooleanProperty> inf) {
        return (inf == IEBlockInterfaces.IActiveState.class) ? IEProperties.BOOLEANS[0] : null;
    }
    
    public boolean getIsActive() {
        return this.active || this.field_145850_b.func_175687_A(this.func_174877_v()) > 0;
    }
    
    @Override
    public boolean func_145842_c(final int id, final int arg) {
        if (id == 1) {
            this.active = (arg == 1);
        }
        this.markContainingBlockForUpdate(null);
        return true;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.energyStorage.readFromNBT(nbt);
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
        this.active = nbt.func_74767_n("active");
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.energyStorage.writeToNBT(nbt);
        nbt.func_74768_a("facing", this.facing.ordinal());
        nbt.func_74757_a("active", this.active);
    }
    
    @Nonnull
    public FluxStorage getFluxStorage() {
        return this.energyStorage;
    }
    
    @Nonnull
    public IEEnums.SideConfig getEnergySideConfig(final EnumFacing facing) {
        return (facing == this.facing) ? IEEnums.SideConfig.INPUT : IEEnums.SideConfig.NONE;
    }
    
    public EnergyHelper.IEForgeEnergyWrapper getCapabilityWrapper(final EnumFacing facing) {
        if (facing == this.facing) {
            if (this.wrapper.side != this.facing) {
                this.wrapper = new EnergyHelper.IEForgeEnergyWrapper(this, this.facing);
            }
            return this.wrapper;
        }
        return null;
    }
    
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    public int getFacingLimitation() {
        return 1;
    }
    
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return placer.func_70093_af();
    }
    
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
}
