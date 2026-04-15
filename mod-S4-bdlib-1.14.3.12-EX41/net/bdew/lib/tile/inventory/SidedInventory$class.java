// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import net.minecraft.item.ItemStack;
import scala.reflect.ClassTag$;
import scala.Predef$;
import net.minecraft.util.EnumFacing;

public abstract class SidedInventory$class
{
    public static int[] getSlotsForFace(final SidedInventory $this, final EnumFacing side) {
        return (int[])Predef$.MODULE$.refArrayOps((Object[])$this.inv()).indices().toArray(ClassTag$.MODULE$.Int());
    }
    
    public static boolean canExtractItem(final SidedInventory $this, final int slot, final ItemStack stack, final EnumFacing direction) {
        return $this.allowSided();
    }
    
    public static boolean canInsertItem(final SidedInventory $this, final int slot, final ItemStack stack, final EnumFacing direction) {
        return $this.allowSided() && $this.func_94041_b(slot, stack);
    }
    
    public static void $init$(final SidedInventory $this) {
        $this.allowSided_$eq(false);
    }
}
