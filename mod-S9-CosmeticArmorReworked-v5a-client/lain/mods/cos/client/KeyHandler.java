// 
// Decompiled by Procyon v0.6.0
// 

package lain.mods.cos.client;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import lain.mods.cos.network.NetworkPacket;
import lain.mods.cos.network.packet.PacketOpenCosArmorInventory;
import lain.mods.cos.CosmeticArmorReworked;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;

public class KeyHandler
{
    public KeyBinding keyOpenCosArmorInventory;
    
    public KeyHandler() {
        ClientRegistry.registerKeyBinding(this.keyOpenCosArmorInventory = new KeyBinding("cos.key.opencosarmorinventory", 0, "key.categories.inventory"));
    }
    
    @SubscribeEvent
    public void handleEvent(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.START && this.keyOpenCosArmorInventory.func_151468_f() && FMLClientHandler.instance().getClient().field_71415_G) {
            CosmeticArmorReworked.network.sendToServer(new PacketOpenCosArmorInventory());
        }
    }
}
