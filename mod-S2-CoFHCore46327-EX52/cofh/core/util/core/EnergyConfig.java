// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.util.core;

public class EnergyConfig
{
    public int minPower;
    public int maxPower;
    public int maxEnergy;
    public int minPowerLevel;
    public int maxPowerLevel;
    public int energyRamp;
    
    public EnergyConfig() {
        this.minPower = 2;
        this.maxPower = 20;
        this.maxEnergy = 20000;
        this.minPowerLevel = this.maxEnergy / 10;
        this.maxPowerLevel = 9 * this.maxEnergy / 10;
        this.energyRamp = this.maxPowerLevel / this.maxPower;
    }
    
    public EnergyConfig(final EnergyConfig config) {
        this.minPower = 2;
        this.maxPower = 20;
        this.maxEnergy = 20000;
        this.minPowerLevel = this.maxEnergy / 10;
        this.maxPowerLevel = 9 * this.maxEnergy / 10;
        this.energyRamp = this.maxPowerLevel / this.maxPower;
        this.minPower = config.minPower;
        this.maxPower = config.maxPower;
        this.maxEnergy = config.maxEnergy;
        this.minPowerLevel = config.minPowerLevel;
        this.maxPowerLevel = config.maxPowerLevel;
        this.energyRamp = config.energyRamp;
    }
    
    public EnergyConfig copy() {
        return new EnergyConfig(this);
    }
    
    public boolean setDefaultParams(final int basePower) {
        this.maxPower = basePower;
        this.minPower = basePower / 10;
        this.maxEnergy = basePower * 1000;
        this.maxPowerLevel = 9 * this.maxEnergy / 10;
        this.minPowerLevel = this.maxEnergy / 10;
        this.energyRamp = this.maxPowerLevel / basePower;
        return true;
    }
    
    public boolean setDefaultParams(final int basePower, final boolean smallStorage) {
        if (!smallStorage) {
            return this.setDefaultParams(basePower);
        }
        this.maxPower = basePower;
        this.minPower = basePower;
        this.maxEnergy = basePower * 10;
        this.maxPowerLevel = this.maxPower;
        this.minPowerLevel = this.maxPower - 1;
        this.energyRamp = 1;
        return true;
    }
}
