// 
// Decompiled by Procyon v0.6.0
// 

package baubles.common.container;

import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import baubles.api.cap.BaublesCapabilities;
import baubles.api.IBauble;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraftforge.items.IItemHandler;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.items.SlotItemHandler;

public class SlotBauble extends SlotItemHandler
{
    int baubleSlot;
    EntityPlayer player;
    
    public SlotBauble(final EntityPlayer player, final IBaublesItemHandler itemHandler, final int slot, final int par4, final int par5) {
        super((IItemHandler)itemHandler, slot, par4, par5);
        this.baubleSlot = slot;
        this.player = player;
    }
    
    public boolean func_75214_a(final ItemStack stack) {
        return ((IBaublesItemHandler)this.getItemHandler()).isItemValidForSlot(this.baubleSlot, stack, (EntityLivingBase)this.player);
    }
    
    public boolean func_82869_a(final EntityPlayer player) {
        final ItemStack stack = this.func_75211_c();
        if (stack.func_190926_b()) {
            return false;
        }
        final IBauble bauble = (IBauble)stack.getCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null);
        return bauble.canUnequip(stack, (EntityLivingBase)player);
    }
    
    public ItemStack func_190901_a(final EntityPlayer playerIn, final ItemStack stack) {
        if (!this.func_75216_d() && !((IBaublesItemHandler)this.getItemHandler()).isEventBlocked() && stack.hasCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null)) {
            ((IBauble)stack.getCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null)).onUnequipped(stack, (EntityLivingBase)playerIn);
        }
        super.func_190901_a(playerIn, stack);
        return stack;
    }
    
    public void func_75215_d(final ItemStack stack) {
        if (this.func_75216_d() && !ItemStack.func_77989_b(stack, this.func_75211_c()) && !((IBaublesItemHandler)this.getItemHandler()).isEventBlocked() && this.func_75211_c().hasCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null)) {
            ((IBauble)this.func_75211_c().getCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null)).onUnequipped(this.func_75211_c(), (EntityLivingBase)this.player);
        }
        final ItemStack oldstack = this.func_75211_c().func_77946_l();
        super.func_75215_d(stack);
        if (this.func_75216_d() && !ItemStack.func_77989_b(oldstack, this.func_75211_c()) && !((IBaublesItemHandler)this.getItemHandler()).isEventBlocked() && this.func_75211_c().hasCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null)) {
            ((IBauble)this.func_75211_c().getCapability((Capability)BaublesCapabilities.CAPABILITY_ITEM_BAUBLE, (EnumFacing)null)).onEquipped(this.func_75211_c(), (EntityLivingBase)this.player);
        }
    }
    
    public int func_75219_a() {
        return 1;
    }
}
