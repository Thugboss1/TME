// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import net.bdew.lib.power.ItemPoweredBase;
import net.bdew.gendustry.compat.PowerProxy$;

public abstract class ItemPoweredTesla$class
{
    public static void $init$(final ItemPoweredTesla $this) {
        if (PowerProxy$.MODULE$.haveTesla() && PowerProxy$.MODULE$.TeslaEnabled()) {
            Tesla$.MODULE$.injectTesla((ItemPoweredBase)$this);
        }
    }
}
