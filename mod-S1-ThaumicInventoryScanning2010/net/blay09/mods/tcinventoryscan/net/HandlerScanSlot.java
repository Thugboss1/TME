// 
// Decompiled by Procyon v0.6.0
// 

package net.blay09.mods.tcinventoryscan.net;

import net.minecraft.item.ItemStack;
import net.minecraft.inventory.Container;
import net.minecraft.entity.player.EntityPlayer;
import thaumcraft.api.research.ScanningManager;
import net.minecraft.inventory.SlotCrafting;
import net.minecraft.inventory.Slot;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class HandlerScanSlot implements IMessageHandler<MessageScanSlot, IMessage>
{
    public IMessage onMessage(final MessageScanSlot message, final MessageContext ctx) {
        final EntityPlayer entityPlayer = (EntityPlayer)ctx.getServerHandler().field_147369_b;
        final Container container = entityPlayer.field_71070_bA;
        if (container != null && message.getSlotNumber() >= 0 && message.getSlotNumber() < container.field_75151_b.size()) {
            final Slot slot = container.field_75151_b.get(message.getSlotNumber());
            if (!slot.func_75211_c().func_190926_b() && slot.func_82869_a(entityPlayer) && !(slot instanceof SlotCrafting)) {
                final ItemStack itemStack = slot.func_75211_c();
                ScanningManager.scanTheThing(entityPlayer, (Object)itemStack);
            }
        }
        return null;
    }
}
