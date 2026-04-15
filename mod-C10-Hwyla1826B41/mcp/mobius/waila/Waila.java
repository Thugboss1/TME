// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila;

import org.apache.logging.log4j.LogManager;
import net.minecraft.command.ICommand;
import mcp.mobius.waila.commands.CommandDumpHandlers;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.google.common.collect.UnmodifiableIterator;
import mcp.mobius.waila.api.impl.ModuleRegistrar;
import mcp.mobius.waila.api.impl.ConfigHandler;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import mcp.mobius.waila.network.MessageReceiveData;
import mcp.mobius.waila.network.MessageRequestEntity;
import mcp.mobius.waila.network.MessageRequestTile;
import net.minecraftforge.fml.relauncher.Side;
import mcp.mobius.waila.network.MessageServerPing;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.io.File;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.util.Set;
import net.minecraftforge.fml.common.SidedProxy;
import mcp.mobius.waila.proxy.IProxy;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "waila", name = "Waila", version = "1.8.26", dependencies = "", acceptableRemoteVersions = "*", guiFactory = "mcp.mobius.waila.gui.ConfigGuiFactory", acceptedMinecraftVersions = "[1.12.2]")
public class Waila
{
    public static final String MODID = "waila";
    public static final String NAME = "Waila";
    public static final String VERSION = "1.8.26";
    public static final String DEPEND = "";
    public static final Logger LOGGER;
    public static final SimpleNetworkWrapper NETWORK_WRAPPER;
    @Mod.Instance("waila")
    public static Waila instance;
    @SidedProxy(clientSide = "mcp.mobius.waila.proxy.ProxyClient", serverSide = "mcp.mobius.waila.proxy.ProxyServer")
    public static IProxy proxy;
    public static Set<ASMDataTable.ASMData> plugins;
    public static File configDir;
    public static File themeDir;
    public boolean serverPresent;
    
    public Waila() {
        this.serverPresent = false;
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        Waila.NETWORK_WRAPPER.registerMessage((Class)MessageServerPing.Handler.class, (Class)MessageServerPing.class, 0, Side.CLIENT);
        Waila.NETWORK_WRAPPER.registerMessage((Class)MessageRequestTile.Handler.class, (Class)MessageRequestTile.class, 1, Side.SERVER);
        Waila.NETWORK_WRAPPER.registerMessage((Class)MessageRequestEntity.Handler.class, (Class)MessageRequestEntity.class, 2, Side.SERVER);
        Waila.NETWORK_WRAPPER.registerMessage((Class)MessageReceiveData.Handler.class, (Class)MessageReceiveData.class, 3, Side.CLIENT);
        Waila.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void initialize(final FMLInitializationEvent event) {
        Waila.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        Waila.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        Waila.proxy.loadComplete(event);
    }
    
    @Mod.EventHandler
    public void processIMC(final FMLInterModComms.IMCEvent event) {
        for (final FMLInterModComms.IMCMessage imcMessage : event.getMessages()) {
            if (!imcMessage.isStringMessage()) {
                continue;
            }
            if (imcMessage.key.equalsIgnoreCase("addconfig")) {
                final String[] params = imcMessage.getStringValue().split("\\$\\$");
                if (params.length != 3) {
                    Waila.LOGGER.warn("Error while parsing config option from [ {} ] for {}", (Object)imcMessage.getSender(), (Object)imcMessage.getStringValue());
                    continue;
                }
                Waila.LOGGER.debug("Receiving config request from [ {} ] for {}", (Object)imcMessage.getSender(), (Object)imcMessage.getStringValue());
                ConfigHandler.instance().addConfig(params[0], params[1], params[2]);
            }
            if (!imcMessage.key.equalsIgnoreCase("register")) {
                continue;
            }
            Waila.LOGGER.debug("Receiving registration request from [ {} ] for method {}", (Object)imcMessage.getSender(), (Object)imcMessage.getStringValue());
            ModuleRegistrar.instance().addIMCRequest(imcMessage.getStringValue(), imcMessage.getSender());
        }
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandDumpHandlers());
    }
    
    static {
        LOGGER = LogManager.getLogger("Waila");
        NETWORK_WRAPPER = new SimpleNetworkWrapper("waila");
    }
}
