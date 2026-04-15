// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.machine;

public abstract class PoweredMachine$class
{
    public static float maxReceivedEnergy(final PoweredMachine $this) {
        return $this.tuning().getFloat("MaxReceivedEnergy");
    }
    
    public static float activationEnergy(final PoweredMachine $this) {
        return $this.tuning().getFloat("ActivationEnergy");
    }
    
    public static float maxStoredEnergy(final PoweredMachine $this) {
        return $this.tuning().getFloat("MaxStoredEnergy");
    }
    
    public static void $init$(final PoweredMachine $this) {
    }
}
