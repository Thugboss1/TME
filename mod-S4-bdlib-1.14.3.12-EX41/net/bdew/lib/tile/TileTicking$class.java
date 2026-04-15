// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile;

import net.bdew.lib.Event$;
import net.minecraft.tileentity.TileEntity;

public abstract class TileTicking$class
{
    public static final void update(final TileTicking $this) {
        if (((TileEntity)$this).func_145831_w() != null) {
            if (((TileEntity)$this).func_145831_w().field_72995_K) {
                $this.clientTick().trigger();
            }
            else {
                $this.serverTick().trigger();
            }
        }
    }
    
    public static void $init$(final TileTicking $this) {
        $this.net$bdew$lib$tile$TileTicking$_setter_$clientTick_$eq(Event$.MODULE$.apply());
        $this.net$bdew$lib$tile$TileTicking$_setter_$serverTick_$eq(Event$.MODULE$.apply());
    }
}
