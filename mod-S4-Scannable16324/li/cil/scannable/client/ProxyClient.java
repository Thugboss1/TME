// 
// Decompiled by Procyon v0.6.0
// 

package li.cil.scannable.client;

import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;
import org.apache.commons.lang3.ObjectUtils;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.Item;
import li.cil.scannable.common.init.Items;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import li.cil.scannable.client.renderer.OverlayRenderer;
import li.cil.scannable.client.renderer.ScannerRenderer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.IGuiHandler;
import li.cil.scannable.client.gui.GuiHandlerClient;
import li.cil.scannable.common.Scannable;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;
import li.cil.scannable.common.ProxyCommon;

@Mod.EventBusSubscriber({ Side.CLIENT })
public final class ProxyClient extends ProxyCommon
{
    @Override
    public void onInit(final FMLInitializationEvent event) {
        super.onInit(event);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)Scannable.instance, (IGuiHandler)new GuiHandlerClient());
        MinecraftForge.EVENT_BUS.register((Object)ScannerRenderer.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)OverlayRenderer.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)ScanManager.INSTANCE);
    }
    
    @Override
    public void onPostInit(final FMLPostInitializationEvent event) {
        super.onPostInit(event);
        ScannerRenderer.INSTANCE.init();
    }
    
    @SubscribeEvent
    public static void handleModelRegistryEvent(final ModelRegistryEvent event) {
        for (final Item item : Items.getAllItems()) {
            final ResourceLocation registryName = item.getRegistryName();
            assert registryName != null;
            final ModelResourceLocation location = new ModelResourceLocation(registryName, "inventory");
            ModelLoader.setCustomModelResourceLocation(item, 0, location);
        }
    }
    
    @SubscribeEvent
    public static void handleConfigChanged(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (ObjectUtils.notEqual((Object)"scannable", (Object)event.getModID())) {
            return;
        }
        ConfigManager.sync("scannable", Config.Type.INSTANCE);
    }
}
