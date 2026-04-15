// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalcultivation.proxy;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermalcultivation.item.ItemSeedBag;
import cofh.thermalcultivation.gui.container.ContainerSeedBag;
import net.minecraftforge.event.entity.player.EntityItemPickupEvent;

public class EventHandler
{
    public static final EventHandler INSTANCE;
    
    @SubscribeEvent
    public void handleEntityItemPickup(final EntityItemPickupEvent event) {
        final EntityPlayer player = event.getEntityPlayer();
        if (player.field_71070_bA instanceof ContainerSeedBag) {
            return;
        }
        final InventoryPlayer inventory = player.field_71071_by;
        for (int i = 0; i < inventory.func_70302_i_(); ++i) {
            final ItemStack stack = inventory.func_70301_a(i);
            if (stack.func_77973_b() instanceof ItemSeedBag && ItemSeedBag.onItemPickup(event, stack)) {
                event.setCanceled(true);
                return;
            }
        }
    }
    
    static {
        INSTANCE = new EventHandler();
    }
}
