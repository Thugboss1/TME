// 
// Decompiled by Procyon v0.6.0
// 

package appeng.container.slot;

import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;

public class NullSlot extends Slot
{
    public NullSlot() {
        super((IInventory)null, 0, 0, 0);
    }
    
    public void func_75220_a(final ItemStack par1ItemStack, final ItemStack par2ItemStack) {
    }
    
    public ItemStack func_190901_a(final EntityPlayer par1EntityPlayer, final ItemStack par2ItemStack) {
        return par2ItemStack;
    }
    
    public boolean func_75214_a(final ItemStack par1ItemStack) {
        return false;
    }
    
    @Nonnull
    public ItemStack func_75211_c() {
        return ItemStack.field_190927_a;
    }
    
    public void func_75215_d(final ItemStack par1ItemStack) {
    }
    
    public void func_75218_e() {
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
    
    public int getSlotIndex() {
        return 0;
    }
}
