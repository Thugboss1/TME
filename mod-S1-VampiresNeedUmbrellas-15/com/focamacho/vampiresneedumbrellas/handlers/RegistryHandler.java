// 
// Decompiled by Procyon v0.6.0
// 

package com.focamacho.vampiresneedumbrellas.handlers;

import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.io.File;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.focamacho.vampiresneedumbrellas.VampiresNeedUmbrellas;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.potion.Potion;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import java.lang.reflect.Method;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.focamacho.vampiresneedumbrellas.config.ConfigUmbrella;
import com.focamacho.vampiresneedumbrellas.utils.Utils;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class RegistryHandler
{
    @SubscribeEvent
    public static void onItemRegister(final RegistryEvent.Register<Item> event) {
        if (Utils.isBaublesLoaded && ConfigUmbrella.umbrellaBauble) {
            try {
                final Class<?> cls = Class.forName("com.focamacho.vampiresneedumbrellas.handlers.BaublesHandler");
                final Object obj = cls.newInstance();
                final Method method = cls.getDeclaredMethod("initBaublesItems", (Class<?>[])new Class[0]);
                method.invoke(obj, new Object[0]);
                for (final Item item : ModObjects.itemsList) {
                    event.getRegistry().register((IForgeRegistryEntry)item);
                }
            }
            catch (final Exception e) {
                e.printStackTrace();
            }
        }
        else {
            ModObjects.initItems((IForgeRegistry<Item>)event.getRegistry());
        }
    }
    
    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onPotionRegister(final RegistryEvent.Register<Potion> event) {
        if (ConfigUmbrella.overrideSunscreen) {
            ModObjects.initPotion((IForgeRegistry<Potion>)event.getRegistry());
        }
    }
    
    @SubscribeEvent
    public static void onModelRegister(final ModelRegistryEvent event) {
        for (final Item item : ModObjects.itemsList) {
            VampiresNeedUmbrellas.proxy.registerItemRenderer(item, 0, "inventory");
        }
    }
    
    public static void preInit(final FMLPreInitializationEvent event) {
        ConfigUmbrella.init(new File(event.getModConfigurationDirectory(), "vampiresNeedUmbrellas.cfg"));
    }
    
    public static void init(final FMLInitializationEvent event) {
    }
}
