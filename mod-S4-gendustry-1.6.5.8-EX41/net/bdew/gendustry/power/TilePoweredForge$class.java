// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import net.bdew.lib.power.TilePoweredBase;
import net.minecraftforge.energy.CapabilityEnergy;
import net.bdew.gendustry.compat.PowerProxy$;

public abstract class TilePoweredForge$class
{
    public static void $init$(final TilePoweredForge $this) {
        if (PowerProxy$.MODULE$.ForgeEnabled()) {
            $this.addCapability(CapabilityEnergy.ENERGY, (Object)new EnergyHandlerTile((TilePoweredBase)$this));
        }
    }
}
