// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.tile.inventory;

import net.minecraftforge.items.IItemHandler;
import net.minecraft.inventory.ISidedInventory;
import net.minecraftforge.items.wrapper.SidedInvWrapper;
import net.minecraft.util.EnumFacing;
import scala.runtime.AbstractFunction1;
import scala.Serializable;
import net.bdew.lib.capabilities.Capabilities$;
import scala.Predef$;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import scala.runtime.BoxesRunTime;
import scala.Function0;
import scala.Function1;
import net.minecraft.entity.player.EntityPlayer;

public abstract class InventoryProxy$class
{
    public static void openInventory(final InventoryProxy $this, final EntityPlayer player) {
        $this.targetInventory().foreach((Function1)new InventoryProxy$$anonfun$openInventory.InventoryProxy$$anonfun$openInventory$1($this, player));
    }
    
    public static void closeInventory(final InventoryProxy $this, final EntityPlayer player) {
        $this.targetInventory().foreach((Function1)new InventoryProxy$$anonfun$closeInventory.InventoryProxy$$anonfun$closeInventory$1($this, player));
    }
    
    public static void markDirty(final InventoryProxy $this) {
        $this.targetInventory().foreach((Function1)new InventoryProxy$$anonfun$markDirty.InventoryProxy$$anonfun$markDirty$1($this));
        $this.net$bdew$lib$tile$inventory$InventoryProxy$$super$markDirty();
    }
    
    public static int getSizeInventory(final InventoryProxy $this) {
        return BoxesRunTime.unboxToInt($this.targetInventory().map((Function1)new InventoryProxy$$anonfun$getSizeInventory.InventoryProxy$$anonfun$getSizeInventory$2($this)).getOrElse((Function0)new InventoryProxy$$anonfun$getSizeInventory.InventoryProxy$$anonfun$getSizeInventory$1($this)));
    }
    
    public static int getInventoryStackLimit(final InventoryProxy $this) {
        return BoxesRunTime.unboxToInt($this.targetInventory().map((Function1)new InventoryProxy$$anonfun$getInventoryStackLimit.InventoryProxy$$anonfun$getInventoryStackLimit$2($this)).getOrElse((Function0)new InventoryProxy$$anonfun$getInventoryStackLimit.InventoryProxy$$anonfun$getInventoryStackLimit$1($this)));
    }
    
    public static ItemStack getStackInSlot(final InventoryProxy $this, final int slot) {
        return (ItemStack)$this.targetInventory().map((Function1)new InventoryProxy$$anonfun$getStackInSlot.InventoryProxy$$anonfun$getStackInSlot$1($this, slot)).getOrElse((Function0)new InventoryProxy$$anonfun$getStackInSlot.InventoryProxy$$anonfun$getStackInSlot$2($this));
    }
    
    public static void setInventorySlotContents(final InventoryProxy $this, final int slot, final ItemStack item) {
        $this.targetInventory().foreach((Function1)new InventoryProxy$$anonfun$setInventorySlotContents.InventoryProxy$$anonfun$setInventorySlotContents$1($this, slot, item));
    }
    
    public static ItemStack decrStackSize(final InventoryProxy $this, final int slot, final int num) {
        return (ItemStack)$this.targetInventory().map((Function1)new InventoryProxy$$anonfun$decrStackSize.InventoryProxy$$anonfun$decrStackSize$1($this, slot, num)).getOrElse((Function0)new InventoryProxy$$anonfun$decrStackSize.InventoryProxy$$anonfun$decrStackSize$2($this));
    }
    
    public static ItemStack removeStackFromSlot(final InventoryProxy $this, final int slot) {
        return (ItemStack)$this.targetInventory().map((Function1)new InventoryProxy$$anonfun$removeStackFromSlot.InventoryProxy$$anonfun$removeStackFromSlot$1($this, slot)).getOrElse((Function0)new InventoryProxy$$anonfun$removeStackFromSlot.InventoryProxy$$anonfun$removeStackFromSlot$2($this));
    }
    
    public static boolean isItemValidForSlot(final InventoryProxy $this, final int slot, final ItemStack item) {
        return $this.targetInventory().exists((Function1)new InventoryProxy$$anonfun$isItemValidForSlot.InventoryProxy$$anonfun$isItemValidForSlot$1($this, slot, item));
    }
    
    public static boolean isUsableByPlayer(final InventoryProxy $this, final EntityPlayer player) {
        return $this.targetInventory().exists((Function1)new InventoryProxy$$anonfun$isUsableByPlayer.InventoryProxy$$anonfun$isUsableByPlayer$1($this, player));
    }
    
    public static void clear(final InventoryProxy $this) {
        $this.targetInventory().foreach((Function1)new InventoryProxy$$anonfun$clear.InventoryProxy$$anonfun$clear$1($this));
    }
    
    public static boolean isEmpty(final InventoryProxy $this) {
        return $this.targetInventory().exists((Function1)new InventoryProxy$$anonfun$isEmpty.InventoryProxy$$anonfun$isEmpty$1($this));
    }
    
    public static int getFieldCount(final InventoryProxy $this) {
        return BoxesRunTime.unboxToInt($this.targetInventory().map((Function1)new InventoryProxy$$anonfun$getFieldCount.InventoryProxy$$anonfun$getFieldCount$2($this)).getOrElse((Function0)new InventoryProxy$$anonfun$getFieldCount.InventoryProxy$$anonfun$getFieldCount$1($this)));
    }
    
    public static int getField(final InventoryProxy $this, final int id) {
        return BoxesRunTime.unboxToInt($this.targetInventory().map((Function1)new InventoryProxy$$anonfun$getField.InventoryProxy$$anonfun$getField$2($this, id)).getOrElse((Function0)new InventoryProxy$$anonfun$getField.InventoryProxy$$anonfun$getField$1($this)));
    }
    
    public static void setField(final InventoryProxy $this, final int id, final int value) {
        $this.targetInventory().foreach((Function1)new InventoryProxy$$anonfun$setField.InventoryProxy$$anonfun$setField$1($this, id, value));
    }
    
    public static ITextComponent getDisplayName(final InventoryProxy $this) {
        return (ITextComponent)$this.targetInventory().map((Function1)new InventoryProxy$$anonfun$getDisplayName.InventoryProxy$$anonfun$getDisplayName$1($this)).orNull(Predef$.MODULE$.$conforms());
    }
    
    public static String getName(final InventoryProxy $this) {
        return (String)$this.targetInventory().map((Function1)new InventoryProxy$$anonfun$getName.InventoryProxy$$anonfun$getName$1($this)).orNull(Predef$.MODULE$.$conforms());
    }
    
    public static boolean hasCustomName(final InventoryProxy $this) {
        return $this.targetInventory().exists((Function1)new InventoryProxy$$anonfun$hasCustomName.InventoryProxy$$anonfun$hasCustomName$1($this));
    }
    
    public static void $init$(final InventoryProxy $this) {
        $this.addCachedSidedCapability(Capabilities$.MODULE$.CAP_ITEM_HANDLER(), (scala.Function1<EnumFacing, IItemHandler>)new Serializable() {
            public final SidedInvWrapper apply(final EnumFacing x$1) {
                return new SidedInvWrapper((ISidedInventory)$this, x$1);
            }
        });
    }
}
