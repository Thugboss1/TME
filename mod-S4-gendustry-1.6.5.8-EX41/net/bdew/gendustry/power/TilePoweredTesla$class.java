// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.power;

import net.bdew.lib.power.TilePoweredBase;
import net.bdew.gendustry.compat.PowerProxy$;

public abstract class TilePoweredTesla$class
{
    public static void $init$(final TilePoweredTesla $this) {
        if (PowerProxy$.MODULE$.haveTesla() && PowerProxy$.MODULE$.TeslaEnabled()) {
            Tesla$.MODULE$.injectTesla((TilePoweredBase)$this);
        }
    }
}
