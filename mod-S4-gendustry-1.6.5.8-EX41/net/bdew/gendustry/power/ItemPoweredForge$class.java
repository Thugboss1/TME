// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import scala.Function1;
import net.bdew.lib.power.ItemPoweredBase;
import net.minecraft.item.ItemStack;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import net.minecraftforge.energy.CapabilityEnergy;
import net.bdew.gendustry.compat.PowerProxy$;

public abstract class ItemPoweredForge$class
{
    public static void $init$(final ItemPoweredForge $this) {
        if (PowerProxy$.MODULE$.ForgeEnabled()) {
            $this.addCapability(CapabilityEnergy.ENERGY, (Function1)new Serializable() {
                public final EnergyHandlerItem apply(final ItemStack x$1) {
                    return new EnergyHandlerItem((ItemPoweredBase)$this, x$1);
                }
            });
        }
    }
}
