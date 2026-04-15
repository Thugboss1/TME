// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.init.MobEffects;
import net.minecraftforge.fluids.Fluid;
import com.buuz135.industrial.utils.apihandlers.straw.PotionStrawHandler;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.buuz135.industrial.utils.apihandlers.straw.EssenceStrawHandler;
import com.buuz135.industrial.utils.apihandlers.straw.MilkStrawHandler;
import com.buuz135.industrial.utils.apihandlers.straw.LavaStrawHandler;
import com.buuz135.industrial.utils.apihandlers.straw.WaterStrawHandler;
import com.buuz135.industrial.api.straw.StrawHandler;
import net.minecraftforge.event.RegistryEvent;

public class StrawRegistry
{
    @SubscribeEvent
    public void register(final RegistryEvent.Register<StrawHandler> event) {
        final IForgeRegistry<StrawHandler> registry = (IForgeRegistry<StrawHandler>)event.getRegistry();
        registry.registerAll((IForgeRegistryEntry[])new StrawHandler[] { new WaterStrawHandler(), new LavaStrawHandler(), new MilkStrawHandler(), new EssenceStrawHandler() });
        registry.register(new PotionStrawHandler(FluidsRegistry.BIOFUEL).addPotion(MobEffects.field_76424_c, 800, 0).addPotion(MobEffects.field_76422_e, 800, 0).setRegistryName("biofuel"));
        registry.register(new PotionStrawHandler(FluidsRegistry.SLUDGE).addPotion(MobEffects.field_82731_v, 600, 0).addPotion(MobEffects.field_76440_q, 1000, 0).addPotion(MobEffects.field_76421_d, 1200, 1).setRegistryName("sludge"));
        registry.register(new PotionStrawHandler(FluidsRegistry.SEWAGE).addPotion(MobEffects.field_76431_k, 1200, 0).addPotion(MobEffects.field_76421_d, 1200, 0).setRegistryName("sewage"));
        registry.register(new PotionStrawHandler(FluidsRegistry.MEAT).addPotion(MobEffects.field_76444_x, 100, 2).addPotion(MobEffects.field_76443_y, 300, 2).setRegistryName("meat"));
        registry.register(new PotionStrawHandler(FluidsRegistry.PROTEIN).addPotion(MobEffects.field_76444_x, 100, 3).addPotion(MobEffects.field_76443_y, 300, 3).setRegistryName("protein"));
        registry.register(new PotionStrawHandler(FluidsRegistry.LATEX).addPotion(MobEffects.field_76436_u, 1000, 2).addPotion(MobEffects.field_76421_d, 1000, 2).setRegistryName("latex"));
    }
}
