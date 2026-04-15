// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.power;

import net.bdew.lib.machine.PoweredMachine;

public abstract class TilePoweredBase$class
{
    public static void configurePower(final TilePoweredBase $this, final PoweredMachine cfg) {
        $this.power().configure(cfg);
    }
    
    public static void $init$(final TilePoweredBase $this) {
    }
}
