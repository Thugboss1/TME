// 
// Decompiled by Procyon v0.6.0
// 

package appeng.tile.networking;

import appeng.me.GridAccessException;
import appeng.api.config.PowerMultiplier;
import appeng.api.config.AccessRestriction;
import appeng.api.networking.events.MENetworkEvent;
import appeng.api.networking.events.MENetworkPowerStorage;
import appeng.api.config.Actionable;
import appeng.util.SettingsFrom;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.block.properties.IProperty;
import appeng.block.networking.BlockEnergyCell;
import appeng.api.util.AECableType;
import appeng.api.util.AEPartLocation;
import appeng.api.networking.energy.IAEPowerStorage;
import appeng.tile.grid.AENetworkTile;

public class TileEnergyCell extends AENetworkTile implements IAEPowerStorage
{
    private double internalCurrentPower;
    private double internalMaxPower;
    private byte currentMeta;
    
    public TileEnergyCell() {
        this.internalCurrentPower = 0.0;
        this.internalMaxPower = 200000.0;
        this.currentMeta = -1;
        this.getProxy().setIdlePowerUsage(0.0);
    }
    
    @Override
    public AECableType getCableConnectionType(final AEPartLocation dir) {
        return AECableType.COVERED;
    }
    
    @Override
    public void onReady() {
        super.onReady();
        final int value = (int)this.field_145850_b.func_180495_p(this.field_174879_c).func_177229_b((IProperty)BlockEnergyCell.ENERGY_STORAGE);
        this.currentMeta = (byte)value;
        this.changePowerLevel();
    }
    
    public static int getStorageLevelFromFillFactor(final double fillFactor) {
        byte boundMetadata = (byte)(8.0 * fillFactor);
        if (boundMetadata > 7) {
            boundMetadata = 7;
        }
        if (boundMetadata < 0) {
            boundMetadata = 0;
        }
        return boundMetadata;
    }
    
    private void changePowerLevel() {
        if (this.notLoaded() || this.func_145837_r()) {
            return;
        }
        final int storageLevel = getStorageLevelFromFillFactor(this.internalCurrentPower / this.getInternalMaxPower());
        if (this.currentMeta != storageLevel) {
            this.currentMeta = (byte)storageLevel;
            this.field_145850_b.func_175656_a(this.field_174879_c, this.field_145850_b.func_180495_p(this.field_174879_c).func_177226_a((IProperty)BlockEnergyCell.ENERGY_STORAGE, (Comparable)storageLevel));
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound data) {
        super.func_189515_b(data);
        data.func_74780_a("internalCurrentPower", this.internalCurrentPower);
        return data;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound data) {
        super.func_145839_a(data);
        this.internalCurrentPower = data.func_74769_h("internalCurrentPower");
    }
    
    @Override
    public boolean canBeRotated() {
        return false;
    }
    
    @Override
    public void uploadSettings(final SettingsFrom from, final NBTTagCompound compound) {
        if (from == SettingsFrom.DISMANTLE_ITEM) {
            this.internalCurrentPower = compound.func_74769_h("internalCurrentPower");
        }
    }
    
    @Override
    public NBTTagCompound downloadSettings(final SettingsFrom from) {
        if (from == SettingsFrom.DISMANTLE_ITEM) {
            final NBTTagCompound tag = new NBTTagCompound();
            tag.func_74780_a("internalCurrentPower", this.internalCurrentPower);
            tag.func_74780_a("internalMaxPower", this.getInternalMaxPower());
            return tag;
        }
        return null;
    }
    
    @Override
    public final double injectAEPower(double amt, final Actionable mode) {
        if (mode == Actionable.SIMULATE) {
            final double fakeBattery = this.internalCurrentPower + amt;
            if (fakeBattery > this.getInternalMaxPower()) {
                return fakeBattery - this.getInternalMaxPower();
            }
            return 0.0;
        }
        else {
            if (this.internalCurrentPower < 0.01 && amt > 0.01) {
                this.getProxy().getNode().getGrid().postEvent(new MENetworkPowerStorage(this, MENetworkPowerStorage.PowerEventType.PROVIDE_POWER));
            }
            this.internalCurrentPower += amt;
            if (this.internalCurrentPower > this.getInternalMaxPower()) {
                amt = this.internalCurrentPower - this.getInternalMaxPower();
                this.internalCurrentPower = this.getInternalMaxPower();
                this.changePowerLevel();
                return amt;
            }
            this.changePowerLevel();
            return 0.0;
        }
    }
    
    @Override
    public double getAEMaxPower() {
        return this.getInternalMaxPower();
    }
    
    @Override
    public double getAECurrentPower() {
        return this.internalCurrentPower;
    }
    
    @Override
    public boolean isAEPublicPowerStorage() {
        return true;
    }
    
    @Override
    public AccessRestriction getPowerFlow() {
        return AccessRestriction.READ_WRITE;
    }
    
    @Override
    public final double extractAEPower(final double amt, final Actionable mode, final PowerMultiplier pm) {
        return pm.divide(this.extractAEPower(pm.multiply(amt), mode));
    }
    
    private double extractAEPower(double amt, final Actionable mode) {
        if (mode == Actionable.SIMULATE) {
            if (this.internalCurrentPower > amt) {
                return amt;
            }
            return this.internalCurrentPower;
        }
        else {
            final boolean wasFull = this.internalCurrentPower >= this.getInternalMaxPower() - 0.001;
            if (wasFull && amt > 0.001) {
                try {
                    this.getProxy().getGrid().postEvent(new MENetworkPowerStorage(this, MENetworkPowerStorage.PowerEventType.REQUEST_POWER));
                }
                catch (final GridAccessException ex) {}
            }
            if (this.internalCurrentPower > amt) {
                this.internalCurrentPower -= amt;
                this.changePowerLevel();
                return amt;
            }
            amt = this.internalCurrentPower;
            this.internalCurrentPower = 0.0;
            this.changePowerLevel();
            return amt;
        }
    }
    
    private double getInternalMaxPower() {
        return this.internalMaxPower;
    }
    
    void setInternalMaxPower(final double internalMaxPower) {
        this.internalMaxPower = internalMaxPower;
    }
}
