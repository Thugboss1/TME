// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.inventory.ClickType;
import net.minecraft.item.ItemStack;
import noppes.npcs.trade.TradeOfferFinance;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.roles.RoleMoneyTrader;

public class ContainerNPCMoneyTrader extends ContainerNPCMarket<RoleMoneyTrader>
{
    public ContainerNPCMoneyTrader(final EntityNPCInterface npc, final EntityPlayer player) {
        super(npc, player);
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a((Slot)new MutableSlot((IInventory)this.getRole().inventorySold, 6 + j * 18, 17 + i * 18));
            }
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, j + i * 9 + 9, 6 + j * 18, 140 + i * 18));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, i, 6 + i * 18, 198));
        }
    }
    
    public TradeOfferFinance getOffer(final int index, final TradeOfferFinance.Type type) {
        return ((RoleMoneyTrader)this.role).getOffer(index, type);
    }
    
    public ItemStack func_82846_b(final EntityPlayer playerIn, final int index) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        if (slotId >= 0 && slotId < 54) {
            return ItemStack.field_190927_a;
        }
        return super.func_184996_a(slotId, dragType, clickTypeIn, player);
    }
    
    public static class MutableSlot extends Slot
    {
        private ItemStack stack;
        
        public MutableSlot(final IInventory inventoryIn, final int xPosition, final int yPosition) {
            super(inventoryIn, -1, xPosition, yPosition);
            this.stack = ItemStack.field_190927_a;
        }
        
        public ItemStack func_75211_c() {
            return this.stack;
        }
        
        public void func_75215_d(final ItemStack stack) {
        }
        
        public void setStack(final ItemStack stack) {
            this.stack = stack;
        }
    }
}
