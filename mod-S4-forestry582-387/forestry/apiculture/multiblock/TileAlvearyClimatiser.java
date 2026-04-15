// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import forestry.core.utils.NetworkUtil;
import forestry.core.network.packets.PacketActiveUpdate;
import net.minecraft.nbt.NBTTagCompound;
import forestry.energy.EnergyHelper;
import forestry.api.climate.IClimateControlled;
import forestry.energy.EnergyTransferMode;
import forestry.energy.EnergyManager;
import forestry.api.multiblock.IAlvearyComponent;
import forestry.core.tiles.IActivatable;

public abstract class TileAlvearyClimatiser extends TileAlveary implements IActivatable, IAlvearyComponent.Climatiser
{
    private static final int WORK_CYCLES = 1;
    private static final int ENERGY_PER_OPERATION = 50;
    private final EnergyManager energyManager;
    private final IClimitiserDefinition definition;
    private int workingTime;
    private boolean active;
    
    protected TileAlvearyClimatiser(final IClimitiserDefinition definition) {
        this.workingTime = 0;
        this.definition = definition;
        (this.energyManager = new EnergyManager(1000, 2000)).setExternalMode(EnergyTransferMode.RECEIVE);
    }
    
    @Override
    public void changeClimate(final int tick, final IClimateControlled climateControlled) {
        if (this.workingTime < 20 && EnergyHelper.consumeEnergyToDoWork(this.energyManager, 1, 50)) {
            this.workingTime += 5;
        }
        if (this.workingTime > 0) {
            --this.workingTime;
            climateControlled.addTemperatureChange(this.definition.getChangePerTransfer(), this.definition.getBoundaryDown(), this.definition.getBoundaryUp());
        }
        this.setActive(this.workingTime > 0);
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbttagcompound) {
        super.func_145839_a(nbttagcompound);
        this.energyManager.readFromNBT(nbttagcompound);
        this.workingTime = nbttagcompound.func_74762_e("Heating");
        this.setActive(this.workingTime > 0);
    }
    
    @Override
    public NBTTagCompound func_189515_b(NBTTagCompound nbttagcompound) {
        nbttagcompound = super.func_189515_b(nbttagcompound);
        this.energyManager.writeToNBT(nbttagcompound);
        nbttagcompound.func_74768_a("Heating", this.workingTime);
        return nbttagcompound;
    }
    
    @Override
    protected void encodeDescriptionPacket(final NBTTagCompound packetData) {
        super.encodeDescriptionPacket(packetData);
        packetData.func_74757_a("Active", this.active);
    }
    
    @Override
    protected void decodeDescriptionPacket(final NBTTagCompound packetData) {
        super.decodeDescriptionPacket(packetData);
        this.setActive(packetData.func_74767_n("Active"));
    }
    
    @Override
    public boolean isActive() {
        return this.active;
    }
    
    @Override
    public void setActive(final boolean active) {
        if (this.active == active) {
            return;
        }
        this.active = active;
        if (this.field_145850_b != null) {
            if (this.field_145850_b.field_72995_K) {
                this.field_145850_b.func_175704_b(this.func_174877_v(), this.func_174877_v());
            }
            else {
                NetworkUtil.sendNetworkPacket(new PacketActiveUpdate(this), this.field_174879_c, this.field_145850_b);
            }
        }
    }
    
    @Override
    public boolean hasCapability(final Capability<?> capability, @Nullable final EnumFacing facing) {
        return this.energyManager.hasCapability(capability) || super.hasCapability(capability, facing);
    }
    
    @Override
    public <T> T getCapability(final Capability<T> capability, @Nullable final EnumFacing facing) {
        final T energyCapability = this.energyManager.getCapability(capability);
        if (energyCapability != null) {
            return energyCapability;
        }
        return super.getCapability(capability, facing);
    }
    
    protected interface IClimitiserDefinition
    {
        float getChangePerTransfer();
        
        float getBoundaryUp();
        
        float getBoundaryDown();
    }
}
