// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.common;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistry;
import li.cil.scannable.common.init.Items;
import net.minecraft.item.Item;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import li.cil.scannable.common.network.Network;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import li.cil.scannable.integration.Integration;
import li.cil.scannable.common.capabilities.CapabilityScanResultProvider;
import li.cil.scannable.api.API;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public class ProxyCommon
{
    public void onPreInit(final FMLPreInitializationEvent event) {
        API.creativeTab = new CreativeTab();
        CapabilityScanResultProvider.register();
        Integration.preInit(event);
    }
    
    public void onInit(final FMLInitializationEvent event) {
        Network.INSTANCE.init();
        Integration.init(event);
    }
    
    public void onPostInit(final FMLPostInitializationEvent event) {
        Integration.postInit(event);
    }
    
    @SubscribeEvent
    public static void handleRegisterItemsEvent(final RegistryEvent.Register<Item> event) {
        Items.register((IForgeRegistry<Item>)event.getRegistry());
    }
}
