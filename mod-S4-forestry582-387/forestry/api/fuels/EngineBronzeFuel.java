// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.fuels;

import net.minecraftforge.fluids.Fluid;

public class EngineBronzeFuel
{
    private final Fluid liquid;
    private final int powerPerCycle;
    private final int burnDuration;
    private final int dissipationMultiplier;
    
    public EngineBronzeFuel(final Fluid liquid, final int powerPerCycle, final int burnDuration, final int dissipationMultiplier) {
        this.liquid = liquid;
        this.powerPerCycle = powerPerCycle;
        this.burnDuration = burnDuration;
        this.dissipationMultiplier = dissipationMultiplier;
    }
    
    public Fluid getLiquid() {
        return this.liquid;
    }
    
    public int getPowerPerCycle() {
        return this.powerPerCycle;
    }
    
    public int getBurnDuration() {
        return this.burnDuration;
    }
    
    public int getDissipationMultiplier() {
        return this.dissipationMultiplier;
    }
}
