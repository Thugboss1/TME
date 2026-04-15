// 
// Decompiled by Procyon v0.6.0
// 

package c4.conarm.client.events;

import c4.conarm.client.gui.PreviewPlayer;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import slimeknights.mantle.network.AbstractPacket;
import slimeknights.tconstruct.common.TinkerNetwork;
import c4.conarm.common.network.AccessoryTogglePacket;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraft.client.settings.KeyBinding;

public class ClientArmorEvents
{
    public static KeyBinding toggleHelmet;
    public static KeyBinding toggleChestplate;
    public static KeyBinding toggleLeggings;
    
    public static void init() {
        ClientArmorEvents.toggleHelmet = registerKeybinding(new KeyBinding("key.conarm.toggle_helm.desc", 34, "key.conarm.category"));
        ClientArmorEvents.toggleChestplate = registerKeybinding(new KeyBinding("key.conarm.toggle_chest.desc", 35, "key.conarm.category"));
        ClientArmorEvents.toggleLeggings = registerKeybinding(new KeyBinding("key.conarm.toggle_leg.desc", 36, "key.conarm.category"));
    }
    
    private static KeyBinding registerKeybinding(final KeyBinding key) {
        ClientRegistry.registerKeyBinding(key);
        return key;
    }
    
    @SubscribeEvent
    public void onKeyInput(final TickEvent.ClientTickEvent evt) {
        if (evt.phase != TickEvent.Phase.END) {
            return;
        }
        if (ClientArmorEvents.toggleHelmet.func_151468_f()) {
            TinkerNetwork.sendToServer((AbstractPacket)new AccessoryTogglePacket(EntityEquipmentSlot.HEAD.func_188454_b()));
        }
        else if (ClientArmorEvents.toggleChestplate.func_151468_f()) {
            TinkerNetwork.sendToServer((AbstractPacket)new AccessoryTogglePacket(EntityEquipmentSlot.CHEST.func_188454_b()));
        }
        else if (ClientArmorEvents.toggleLeggings.func_151468_f()) {
            TinkerNetwork.sendToServer((AbstractPacket)new AccessoryTogglePacket(EntityEquipmentSlot.LEGS.func_188454_b()));
        }
    }
    
    @SubscribeEvent
    public void onArmorPreview(final RenderLivingEvent.Specials.Pre evt) {
        if (evt.getEntity() instanceof PreviewPlayer) {
            evt.setCanceled(true);
        }
    }
}
