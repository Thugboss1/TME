// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.core;

import net.minecraft.init.MobEffects;
import arcaratus.bloodarsenal.entity.projectile.EntityWarpBlade;
import arcaratus.bloodarsenal.entity.projectile.EntitySummonedTool;
import net.minecraftforge.fml.common.registry.EntityEntryBuilder;
import net.minecraftforge.fml.common.registry.EntityEntry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import arcaratus.bloodarsenal.potion.PotionBloodArsenal;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.potion.Potion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodarsenal")
@GameRegistry.ObjectHolder("bloodarsenal")
public class RegistrarBloodArsenal
{
    public static final Potion BLEEDING;
    
    @SubscribeEvent
    public static void registerPotions(final RegistryEvent.Register<Potion> event) {
        event.getRegistry().registerAll((IForgeRegistryEntry[])new Potion[] { new PotionBloodArsenal("Bleeding", "bleeding", true, 16711680, 1, 0) });
    }
    
    @SubscribeEvent
    public static void registerEntities(final RegistryEvent.Register<EntityEntry> event) {
        int entities = 0;
        final int chunk = 16;
        event.getRegistry().registerAll((IForgeRegistryEntry[])new EntityEntry[] { EntityEntryBuilder.create().id("summoned_tool", ++entities).entity((Class)EntitySummonedTool.class).name("summoned_tool").tracker(64, 3, true).build(), EntityEntryBuilder.create().id("warp_blade", ++entities).entity((Class)EntityWarpBlade.class).name("warp_blade").tracker(64, 3, true).build() });
    }
    
    static {
        BLEEDING = MobEffects.field_76422_e;
    }
}
