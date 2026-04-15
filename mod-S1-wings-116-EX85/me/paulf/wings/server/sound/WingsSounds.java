// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.sound;

import net.minecraft.init.SoundEvents;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "wings")
public final class WingsSounds
{
    private static final SoundEvent NIL;
    @GameRegistry.ObjectHolder("wings:item.armor.equip_wings")
    public static final SoundEvent ITEM_ARMOR_EQUIP_WINGS;
    @GameRegistry.ObjectHolder("wings:item.wings.flying")
    public static final SoundEvent ITEM_WINGS_FLYING;
    
    private WingsSounds() {
    }
    
    @SubscribeEvent
    public static void register(final RegistryEvent.Register<SoundEvent> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new SoundEvent[] { create("item.armor.equip_wings"), create("item.wings.flying") });
    }
    
    private static SoundEvent create(final String name) {
        return (SoundEvent)new SoundEvent(new ResourceLocation("wings", name)).setRegistryName(name);
    }
    
    static {
        NIL = SoundEvents.field_187697_dL;
        ITEM_ARMOR_EQUIP_WINGS = WingsSounds.NIL;
        ITEM_WINGS_FLYING = WingsSounds.NIL;
    }
}
