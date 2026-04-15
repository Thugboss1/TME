// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import scala.Function1;
import scala.Predef$;
import net.minecraft.tileentity.TileEntity;

public abstract class BreakableInventoryTile$class
{
    public static void dropItems(final BreakableInventoryTile $this) {
        if (((TileEntity)$this).func_145831_w() != null && !((TileEntity)$this).func_145831_w().field_72995_K) {
            Predef$.MODULE$.refArrayOps((Object[])$this.inv()).withFilter((Function1)new BreakableInventoryTile$$anonfun$dropItems.BreakableInventoryTile$$anonfun$dropItems$1($this)).foreach((Function1)new BreakableInventoryTile$$anonfun$dropItems.BreakableInventoryTile$$anonfun$dropItems$2($this));
            $this.func_174888_l();
        }
    }
    
    public static void $init$(final BreakableInventoryTile $this) {
    }
}
