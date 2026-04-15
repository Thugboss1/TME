// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.machine;

public abstract class ProcessorMachine$class
{
    public static float mjPerItem(final ProcessorMachine $this) {
        return $this.tuning().getFloat("MjPerItem");
    }
    
    public static float powerUseRate(final ProcessorMachine $this) {
        return $this.tuning().getFloat("PowerUseRate");
    }
    
    public static void $init$(final ProcessorMachine $this) {
    }
}
