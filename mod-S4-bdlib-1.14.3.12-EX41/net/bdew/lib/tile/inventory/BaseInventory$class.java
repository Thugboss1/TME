// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import scala.runtime.AbstractFunction0;
import scala.Serializable;
import scala.Function0;
import scala.reflect.ClassTag$;
import scala.Array$;
import net.minecraft.item.ItemStack;
import scala.Function1;
import scala.Predef$;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.text.ITextComponent;

public abstract class BaseInventory$class
{
    public static int getInventoryStackLimit(final BaseInventory $this) {
        return 64;
    }
    
    public static boolean hasCustomName(final BaseInventory $this) {
        return false;
    }
    
    public static ITextComponent getDisplayName(final BaseInventory $this) {
        return null;
    }
    
    public static String getName(final BaseInventory $this) {
        return "";
    }
    
    public static boolean isUsableByPlayer(final BaseInventory $this, final EntityPlayer player) {
        return true;
    }
    
    public static void closeInventory(final BaseInventory $this, final EntityPlayer player) {
    }
    
    public static void openInventory(final BaseInventory $this, final EntityPlayer player) {
    }
    
    public static boolean isEmpty(final BaseInventory $this) {
        return Predef$.MODULE$.refArrayOps((Object[])$this.inv()).forall((Function1)new BaseInventory$$anonfun$isEmpty.BaseInventory$$anonfun$isEmpty$1($this));
    }
    
    public static ItemStack getStackInSlot(final BaseInventory $this, final int i) {
        return $this.inv()[i];
    }
    
    public static boolean isItemValidForSlot(final BaseInventory $this, final int slot, final ItemStack stack) {
        return true;
    }
    
    public static void setInventorySlotContents(final BaseInventory $this, final int slot, final ItemStack stack) {
        Predef$.MODULE$.require(stack != null);
        $this.inv()[slot] = stack;
        $this.func_70296_d();
    }
    
    public static ItemStack removeStackFromSlot(final BaseInventory $this, final int slot) {
        final ItemStack st = $this.inv()[slot];
        $this.inv()[slot] = ItemStack.field_190927_a;
        $this.func_70296_d();
        return st;
    }
    
    public static ItemStack decrStackSize(final BaseInventory $this, final int slot, final int n) {
        final ItemStack item = $this.inv()[slot];
        ItemStack itemStack;
        if (item.func_190926_b()) {
            itemStack = item;
        }
        else {
            final ItemStack newStack = item.func_77979_a(n);
            $this.func_70296_d();
            itemStack = newStack;
        }
        return itemStack;
    }
    
    public static void clear(final BaseInventory $this) {
        $this.inv_$eq((ItemStack[])Array$.MODULE$.fill($this.func_70302_i_(), (Function0)new BaseInventory$$anonfun$clear.BaseInventory$$anonfun$clear$1($this), ClassTag$.MODULE$.apply((Class)ItemStack.class)));
        $this.func_70296_d();
    }
    
    public static int getFieldCount(final BaseInventory $this) {
        return 0;
    }
    
    public static int getField(final BaseInventory $this, final int id) {
        return 0;
    }
    
    public static void setField(final BaseInventory $this, final int id, final int value) {
    }
    
    public static void $init$(final BaseInventory $this) {
        $this.inv_$eq((ItemStack[])Array$.MODULE$.fill($this.func_70302_i_(), (Function0)new Serializable($this) {
            public final ItemStack apply() {
                return ItemStack.field_190927_a;
            }
        }, ClassTag$.MODULE$.apply((Class)ItemStack.class)));
    }
}
