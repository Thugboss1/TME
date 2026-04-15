// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import net.minecraft.inventory.ClickType;
import noppes.npcs.trade.TradeOfferFinance;
import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Slot;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.roles.RoleMoneyTrader;

public class ContainerNPCMoneyTraderSetup extends ContainerNPCMarket<RoleMoneyTrader>
{
    public static boolean changeSlotUnconditionally;
    
    public ContainerNPCMoneyTraderSetup(final EntityNPCInterface npc, final EntityPlayer player) {
        super(npc, player);
        for (int i = 0; i < 6; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a((Slot)new MutableSlot((IInventory)this.getRole().inventorySold, j + i * 9, 6 + j * 18 + 40, 17 + i * 18 + 10));
            }
        }
        for (int i = 0; i < 3; ++i) {
            for (int j = 0; j < 9; ++j) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, j + i * 9 + 9, 6 + j * 18 + 40, 140 + i * 18 + 7));
            }
        }
        for (int i = 0; i < 9; ++i) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, i, 6 + i * 18 + 40, 205));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int i) {
        return ItemStack.field_190927_a;
    }
    
    @Override
    public boolean func_75145_c(final EntityPlayer entityplayer) {
        return true;
    }
    
    public TradeOfferFinance getOffer(final int index, final TradeOfferFinance.Type type) {
        return ((RoleMoneyTrader)this.role).getOffer(index, type);
    }
    
    public void setOffer(final TradeOfferFinance offer, final int index, final TradeOfferFinance.Type type) {
        if (index >= 0 && index < 54 && type != null) {
            ((RoleMoneyTrader)this.role).setOffer(offer, index, type);
            ContainerNPCMoneyTraderSetup.changeSlotUnconditionally = true;
            this.func_75141_a(index, (offer == null) ? ItemStack.field_190927_a : offer.getMaterial().getIcon());
            ContainerNPCMoneyTraderSetup.changeSlotUnconditionally = false;
        }
    }
    
    public ItemStack func_184996_a(final int slotId, final int dragType, final ClickType clickTypeIn, final EntityPlayer player) {
        return super.func_184996_a(slotId, dragType, clickTypeIn, player);
    }
    
    static {
        ContainerNPCMoneyTraderSetup.changeSlotUnconditionally = false;
    }
    
    private static class MutableSlot extends Slot
    {
        public MutableSlot(final IInventory inventoryIn, final int index, final int xPosition, final int yPosition) {
            super(inventoryIn, index, xPosition, yPosition);
        }
        
        public void func_75215_d(final ItemStack p_75215_1_) {
            if (ContainerNPCMoneyTraderSetup.changeSlotUnconditionally) {
                super.func_75215_d(p_75215_1_);
            }
        }
    }
}
