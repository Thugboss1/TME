// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics;

import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.PlayerEvent;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import thaumicenergistics.client.ThEItemColors;
import thaumicenergistics.util.ForgeUtil;
import net.minecraftforge.fml.common.network.IGuiHandler;
import thaumicenergistics.client.gui.GuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import thaumicenergistics.util.ThELog;
import thaumicenergistics.integration.appeng.ThEAppliedEnergistics;
import thaumicenergistics.integration.thaumcraft.ThEThaumcraft;
import thaumicenergistics.network.PacketHandler;
import net.minecraftforge.common.MinecraftForge;
import thaumicenergistics.api.ThEApi;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import thaumicenergistics.integration.IThEIntegration;
import java.util.List;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "thaumicenergistics", name = "Thaumic Energistics", version = "2.2.3", dependencies = "required-after:appliedenergistics2@[rv6-stable-6,);required-after:thaumcraft@[6.1.BETA26,);after:thaumicjei", acceptedMinecraftVersions = "[1.12.2]")
@Mod.EventBusSubscriber
public class ThaumicEnergistics
{
    @Mod.Instance("thaumicenergistics")
    public static ThaumicEnergistics INSTANCE;
    public static Logger LOGGER;
    private static List<IThEIntegration> INTEGRATIONS;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ThaumicEnergistics.LOGGER = event.getModLog();
        ThEApi.instance();
        MinecraftForge.EVENT_BUS.register((Object)this);
        PacketHandler.register();
        ThaumicEnergistics.INTEGRATIONS.add(new ThEThaumcraft());
        ThaumicEnergistics.INTEGRATIONS.add(new ThEAppliedEnergistics());
        ThaumicEnergistics.INTEGRATIONS.removeIf(in -> !in.isLoaded());
        ThELog.info("Integrations: PreInit", new Object[0]);
        ThaumicEnergistics.INTEGRATIONS.forEach(IThEIntegration::preInit);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)ThaumicEnergistics.INSTANCE, (IGuiHandler)new GuiHandler());
        if (ForgeUtil.isClient()) {
            ThEItemColors.registerItemColors();
        }
        ThEApi.instance().items().arcaneTerminal().maybeStack(1).ifPresent(stack -> ThEApi.instance().upgrades().arcaneCharger().registerItem(stack, 1));
        ThELog.info("Integrations: Init", new Object[0]);
        ThaumicEnergistics.INTEGRATIONS.forEach(IThEIntegration::init);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ThELog.info("Integrations: PostInit", new Object[0]);
        ThaumicEnergistics.INTEGRATIONS.forEach(IThEIntegration::postInit);
    }
    
    @Mod.EventHandler
    public void serverLoad(final FMLServerStartingEvent event) {
    }
    
    @SubscribeEvent
    public void onPlayerJoin(final PlayerEvent.PlayerLoggedInEvent event) {
    }
    
    @SubscribeEvent
    public void onConfigChangedEvent(final ConfigChangedEvent.OnConfigChangedEvent event) {
        if (event.getModID().equals("thaumicenergistics")) {
            ConfigManager.sync("thaumicenergistics", Config.Type.INSTANCE);
        }
    }
    
    static {
        ThaumicEnergistics.INTEGRATIONS = new ArrayList<IThEIntegration>();
    }
}
