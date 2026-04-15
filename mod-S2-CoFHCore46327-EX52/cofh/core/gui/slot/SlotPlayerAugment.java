// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.gui.slot;

import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.Slot;

public class SlotPlayerAugment extends Slot
{
    public static final String AUGMENT_KEY = "cofhAugment";
    EntityPlayer thePlayer;
    
    public SlotPlayerAugment(final EntityPlayer thePlayer, final int slotIndex, final int x, final int y) {
        super((IInventory)null, slotIndex, x, y);
        this.thePlayer = thePlayer;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return !stack.func_190926_b();
    }
    
    public ItemStack func_75211_c() {
        if (this.thePlayer.getEntityData().func_74764_b("cofhAugment" + this.getSlotIndex())) {
            return new ItemStack(this.thePlayer.getEntityData().func_74775_l("cofhAugment" + this.getSlotIndex()));
        }
        return ItemStack.field_190927_a;
    }
    
    public void func_75215_d(final ItemStack newStack) {
        if (newStack.func_190926_b() || newStack.func_190916_E() <= 0) {
            this.thePlayer.getEntityData().func_82580_o("cofhAugment" + this.getSlotIndex());
        }
        else {
            final NBTTagCompound temp = new NBTTagCompound();
            newStack.func_77955_b(temp);
            this.thePlayer.getEntityData().func_74782_a("cofhAugment" + this.getSlotIndex(), (NBTBase)temp);
        }
        this.func_75218_e();
    }
    
    public void func_75218_e() {
    }
    
    public int func_75219_a() {
        return 1;
    }
    
    public ItemStack func_75209_a(final int amt) {
        final ItemStack tempStack = this.func_75211_c();
        if (tempStack.func_190926_b()) {
            return ItemStack.field_190927_a;
        }
        if (tempStack.func_190916_E() <= amt) {
            this.func_75215_d(ItemStack.field_190927_a);
            return tempStack;
        }
        final ItemStack itemstack = tempStack.func_77979_a(amt);
        if (tempStack.func_190916_E() == 0) {
            this.func_75215_d(ItemStack.field_190927_a);
        }
        else {
            this.func_75215_d(tempStack);
        }
        return itemstack;
    }
}
