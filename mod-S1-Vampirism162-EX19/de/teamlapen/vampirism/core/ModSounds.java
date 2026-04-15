// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.core;

import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.util.SoundEvent;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class ModSounds
{
    public static final SoundEvent entity_vampire_scream;
    public static final SoundEvent player_bite;
    public static final SoundEvent ambient_castle;
    public static final SoundEvent coffin_lid;
    public static final SoundEvent crossbow;
    public static final SoundEvent bat_swarm;
    public static final SoundEvent boiling;
    
    static void registerSounds(final IForgeRegistry<SoundEvent> registry) {
        registry.register((IForgeRegistryEntry)create("entity.vampire.scream"));
        registry.register((IForgeRegistryEntry)create("player.bite"));
        registry.register((IForgeRegistryEntry)create("ambient.castle"));
        registry.register((IForgeRegistryEntry)create("coffin_lid"));
        registry.register((IForgeRegistryEntry)create("crossbow"));
        registry.register((IForgeRegistryEntry)create("bat_swarm"));
        registry.register((IForgeRegistryEntry)create("boiling"));
    }
    
    private static SoundEvent create(final String soundNameIn) {
        final ResourceLocation resourcelocation = new ResourceLocation("vampirism", soundNameIn);
        final SoundEvent event = new SoundEvent(resourcelocation);
        event.setRegistryName("vampirism", soundNameIn.replaceAll("\\.", "_"));
        return event;
    }
    
    static {
        entity_vampire_scream = UtilLib.getNull();
        player_bite = UtilLib.getNull();
        ambient_castle = UtilLib.getNull();
        coffin_lid = UtilLib.getNull();
        crossbow = UtilLib.getNull();
        bat_swarm = UtilLib.getNull();
        boiling = UtilLib.getNull();
    }
}
