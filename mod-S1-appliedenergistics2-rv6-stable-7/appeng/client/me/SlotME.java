// 
// Decompiled by Procyon v0.6.0
// 

package appeng.client.me;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.IInventory;
import net.minecraft.item.ItemStack;
import appeng.api.storage.data.IAEItemStack;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.SlotItemHandler;

public class SlotME extends SlotItemHandler
{
    private final InternalSlotME mySlot;
    
    public SlotME(final InternalSlotME me) {
        super((IItemHandler)null, 0, me.getxPosition(), me.getyPosition());
        this.mySlot = me;
    }
    
    public IAEItemStack getAEStack() {
        if (this.mySlot.hasPower()) {
            return this.mySlot.getAEStack();
        }
        return null;
    }
    
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return false;
    }
    
    public ItemStack func_75211_c() {
        if (this.mySlot.hasPower()) {
            return this.mySlot.getStack();
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75216_d() {
        return this.mySlot.hasPower() && !this.func_75211_c().func_190926_b();
    }
    
    public void func_75215_d(final ItemStack par1ItemStack) {
    }
    
    public int func_75219_a() {
        return 0;
    }
    
    public ItemStack func_75209_a(final int par1) {
        return ItemStack.field_190927_a;
    }
    
    public boolean func_75217_a(final IInventory inv, final int slotIn) {
        return false;
    }
    
    public boolean func_82869_a(final EntityPlayer par1EntityPlayer) {
        return false;
    }
}
