// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.proxy;

import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermalexpansion.item.ItemSatchel;
import cofh.thermalexpansion.gui.container.storage.ContainerSatchelFilter;
import cofh.thermalexpansion.gui.container.storage.ContainerSatchel;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import cofh.thermalexpansion.network.PacketTEBase;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;

public class EventHandler
{
    public static final EventHandler INSTANCE;
    
    @SubscribeEvent
    public void handlePlayerLoggedInEvent(final PlayerEvent.PlayerLoggedInEvent event) {
        PacketTEBase.sendConfigSyncPacketToClient(event.player);
    }
    
    @SubscribeEvent
    public void handleEntityItemPickup(final EntityItemPickupEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (player.field_71070_bA instanceof ContainerSatchel || player.field_71070_bA instanceof ContainerSatchelFilter) {
            return;
        }
        final InventoryPlayer inventory = player.field_71071_by;
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (stack.func_77973_b() instanceof ItemSatchel && ItemSatchel.onItemPickup(event, stack)) {
                event.setCanceled(true);
                return;
            }
        }
    }
    
    static {
        INSTANCE = new EventHandler();
    }
}
