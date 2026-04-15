// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.containers;

import net.minecraft.item.ItemStack;
import com.zuxelus.energycontrol.api.ICardReader;
import com.zuxelus.energycontrol.items.cards.ItemCardReader;
import com.zuxelus.energycontrol.items.cards.ItemCardMain;
import net.minecraft.entity.player.EntityPlayerMP;
import com.zuxelus.energycontrol.init.ModItems;
import com.zuxelus.energycontrol.containers.slots.SlotRange;
import net.minecraft.inventory.Slot;
import com.zuxelus.energycontrol.containers.slots.SlotCard;
import net.minecraft.inventory.IInventory;
import net.minecraft.entity.player.EntityPlayer;
import com.zuxelus.energycontrol.items.InventoryPortablePanel;
import com.zuxelus.zlib.containers.ContainerBase;

public class ContainerPortablePanel extends ContainerBase<InventoryPortablePanel>
{
    private EntityPlayer player;
    
    public ContainerPortablePanel(final EntityPlayer player) {
        super((IInventory)new InventoryPortablePanel(player.func_184614_ca(), "item.portable_panel.name"));
        this.player = player;
        this.func_75146_a((Slot)new SlotCard(this.te, 0, 174, 17));
        this.func_75146_a((Slot)new SlotRange(this.te, 1, 174, 35));
        this.addPlayerInventoryTopSlots(player, 8, 188, ModItems.itemPortablePanel);
    }
    
    public void func_75142_b() {
        this.processCard();
        if (this.player instanceof EntityPlayerMP && ((EntityPlayerMP)this.player).field_71137_h) {
            ((EntityPlayerMP)this.player).field_71137_h = false;
            super.func_75142_b();
            ((EntityPlayerMP)this.player).field_71137_h = true;
        }
        else {
            super.func_75142_b();
        }
    }
    
    private void processCard() {
        final ItemStack card = ((InventoryPortablePanel)this.te).func_70301_a(0);
        if (ItemCardMain.isCard(card)) {
            final ItemCardReader reader = new ItemCardReader(card);
            ItemCardMain.updateCardNBT(card, this.player.field_70170_p, this.player.func_180425_c(), reader, ((InventoryPortablePanel)this.te).func_70301_a(1));
        }
    }
}
