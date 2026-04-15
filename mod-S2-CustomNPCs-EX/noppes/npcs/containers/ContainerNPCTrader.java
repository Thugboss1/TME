// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.containers;

import noppes.npcs.NoppesUtilServer;
import noppes.npcs.NoppesUtilPlayer;
import noppes.npcs.EventHooks;
import noppes.npcs.api.event.RoleEvent;
import net.minecraft.inventory.ClickType;
import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.roles.RoleTrader;

public class ContainerNPCTrader extends ContainerNpcInterface
{
    public RoleTrader role;
    private EntityNPCInterface npc;
    
    public ContainerNPCTrader(final EntityNPCInterface npc, final EntityPlayer player) {
        super(player);
        this.npc = npc;
        this.role = (RoleTrader)npc.roleInterface;
        for (int i = 0; i < 18; ++i) {
            int x = 53;
            x += i % 3 * 72;
            int y = 7;
            y += i / 3 * 21;
            ItemStack item = (ItemStack)this.role.inventoryCurrency.items.get(i);
            ItemStack item2 = (ItemStack)this.role.inventoryCurrency.items.get(i + 18);
            if (item == null) {
                item = item2;
                item2 = null;
            }
            this.func_75146_a(new Slot((IInventory)this.role.inventorySold, i, x, y));
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            for (int l1 = 0; l1 < 9; ++l1) {
                this.func_75146_a(new Slot((IInventory)player.field_71071_by, l1 + i2 * 9 + 9, 32 + l1 * 18, 140 + i2 * 18));
            }
        }
        for (int j1 = 0; j1 < 9; ++j1) {
            this.func_75146_a(new Slot((IInventory)player.field_71071_by, j1, 32 + j1 * 18, 198));
        }
    }
    
    public ItemStack func_82846_b(final EntityPlayer par1EntityPlayer, final int i) {
        return ItemStack.field_190927_a;
    }
    
    public ItemStack func_184996_a(final int i, final int j, final ClickType par3, final EntityPlayer entityplayer) {
        if (par3 != ClickType.PICKUP) {
            return ItemStack.field_190927_a;
        }
        if (i < 0 || i >= 18) {
            return super.func_184996_a(i, j, par3, entityplayer);
        }
        if (j == 1) {
            return ItemStack.field_190927_a;
        }
        final Slot slot = this.field_75151_b.get(i);
        if (slot == null || slot.func_75211_c() == null) {
            return ItemStack.field_190927_a;
        }
        final ItemStack item = slot.func_75211_c();
        if (!this.canGivePlayer(item, entityplayer)) {
            return ItemStack.field_190927_a;
        }
        ItemStack currency = this.role.inventoryCurrency.func_70301_a(i);
        ItemStack currency2 = this.role.inventoryCurrency.func_70301_a(i + 18);
        if (!this.canBuy(currency, currency2, entityplayer)) {
            final RoleEvent.TradeFailedEvent event = new RoleEvent.TradeFailedEvent(entityplayer, this.npc.wrappedNPC, item, currency, currency2);
            EventHooks.onNPCRole(this.npc, event);
            return (event.receiving == null) ? ItemStack.field_190927_a : event.receiving.getMCItemStack();
        }
        final RoleEvent.TraderEvent event2 = new RoleEvent.TraderEvent(entityplayer, this.npc.wrappedNPC, item, currency, currency2);
        if (EventHooks.onNPCRole(this.npc, event2)) {
            return ItemStack.field_190927_a;
        }
        if (event2.currency1 != null) {
            currency = event2.currency1.getMCItemStack();
        }
        if (event2.currency2 != null) {
            currency2 = event2.currency2.getMCItemStack();
        }
        if (!this.canBuy(currency, currency2, entityplayer)) {
            return ItemStack.field_190927_a;
        }
        NoppesUtilPlayer.consumeItem(entityplayer, currency, this.role.ignoreDamage, this.role.ignoreNBT);
        NoppesUtilPlayer.consumeItem(entityplayer, currency2, this.role.ignoreDamage, this.role.ignoreNBT);
        ItemStack soldItem = ItemStack.field_190927_a;
        if (event2.sold != null) {
            soldItem = event2.sold.getMCItemStack();
            this.givePlayer(soldItem.func_77946_l(), entityplayer);
        }
        return soldItem;
    }
    
    public boolean canBuy(ItemStack currency, ItemStack currency2, final EntityPlayer player) {
        if (NoppesUtilServer.IsItemStackNull(currency) && NoppesUtilServer.IsItemStackNull(currency2)) {
            return true;
        }
        if (NoppesUtilServer.IsItemStackNull(currency)) {
            currency = currency2;
            currency2 = ItemStack.field_190927_a;
        }
        if (NoppesUtilPlayer.compareItems(currency, currency2, this.role.ignoreDamage, this.role.ignoreNBT)) {
            currency = currency.func_77946_l();
            currency.func_190917_f(currency2.func_190916_E());
            currency2 = ItemStack.field_190927_a;
        }
        if (NoppesUtilServer.IsItemStackNull(currency2)) {
            return NoppesUtilPlayer.compareItems(player, currency, this.role.ignoreDamage, this.role.ignoreNBT);
        }
        return NoppesUtilPlayer.compareItems(player, currency, this.role.ignoreDamage, this.role.ignoreNBT) && NoppesUtilPlayer.compareItems(player, currency2, this.role.ignoreDamage, this.role.ignoreNBT);
    }
    
    private boolean canGivePlayer(final ItemStack item, final EntityPlayer entityplayer) {
        final ItemStack itemstack3 = entityplayer.field_71071_by.func_70445_o();
        if (NoppesUtilServer.IsItemStackNull(itemstack3)) {
            return true;
        }
        if (NoppesUtilPlayer.compareItems(itemstack3, item, false, false)) {
            final int k1 = item.func_190916_E();
            if (k1 > 0 && k1 + itemstack3.func_190916_E() <= itemstack3.func_77976_d()) {
                return true;
            }
        }
        return false;
    }
    
    private void givePlayer(final ItemStack item, final EntityPlayer entityplayer) {
        final ItemStack itemstack3 = entityplayer.field_71071_by.func_70445_o();
        if (NoppesUtilServer.IsItemStackNull(itemstack3)) {
            entityplayer.field_71071_by.func_70437_b(item);
        }
        else if (NoppesUtilPlayer.compareItems(itemstack3, item, false, false)) {
            final int k1 = item.func_190916_E();
            if (k1 > 0 && k1 + itemstack3.func_190916_E() <= itemstack3.func_77976_d()) {
                itemstack3.func_190917_f(k1);
            }
        }
    }
}
