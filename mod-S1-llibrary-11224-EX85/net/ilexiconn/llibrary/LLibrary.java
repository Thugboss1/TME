// 
// Decompiled by Procyon v0.6.0
// 

package net.ilexiconn.llibrary;

import net.ilexiconn.llibrary.server.world.TickRateHandler;
import net.minecraft.client.renderer.block.model.ItemCameraTransforms;
import net.ilexiconn.llibrary.client.util.ItemTESRContext;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.ilexiconn.llibrary.client.lang.LanguageHandler;
import java.util.Map;
import net.ilexiconn.llibrary.server.core.api.LLibraryCoreAPI;
import net.ilexiconn.llibrary.server.core.plugin.LLibraryPlugin;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.event.FMLFingerprintViolationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.util.Iterator;
import net.ilexiconn.llibrary.server.network.NetworkHandler;
import net.ilexiconn.llibrary.server.config.ConfigHandler;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import java.io.File;
import net.ilexiconn.llibrary.server.network.SurvivalTabMessage;
import net.ilexiconn.llibrary.server.network.BlockEntityMessage;
import net.ilexiconn.llibrary.server.network.SnackbarMessage;
import net.ilexiconn.llibrary.server.network.PropertiesMessage;
import net.ilexiconn.llibrary.server.network.AnimationMessage;
import net.ilexiconn.llibrary.server.network.NetworkWrapper;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.ilexiconn.llibrary.server.config.LLibraryConfig;
import net.minecraftforge.common.capabilities.CapabilityInject;
import net.ilexiconn.llibrary.server.capability.IEntityDataCapability;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.fml.common.SidedProxy;
import net.ilexiconn.llibrary.server.ServerProxy;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "llibrary", name = "LLibrary", version = "1.7.20", acceptedMinecraftVersions = "1.12.2", certificateFingerprint = "b9f30a813bee3b9dd5652c460310cfcd54f6b7ec", guiFactory = "net.ilexiconn.llibrary.client.gui.LLibraryGUIFactory", updateJSON = "https://gist.githubusercontent.com/Gegy/a6639456aeb8edd92cbf7cbfcf9d65d9/raw/llibrary_updates.json", dependencies = "required-after:forge@[14.23.5.2772,)")
public class LLibrary
{
    public static final String VERSION = "1.7.20";
    public static final Logger LOGGER;
    @SidedProxy(serverSide = "net.ilexiconn.llibrary.server.ServerProxy", clientSide = "net.ilexiconn.llibrary.client.ClientProxy")
    public static ServerProxy PROXY;
    @Mod.Instance("llibrary")
    public static LLibrary INSTANCE;
    @CapabilityInject(IEntityDataCapability.class)
    public static Capability<IEntityDataCapability> ENTITY_DATA_CAPABILITY;
    public static LLibraryConfig CONFIG;
    @NetworkWrapper({ AnimationMessage.class, PropertiesMessage.class, SnackbarMessage.class, BlockEntityMessage.class, SurvivalTabMessage.class })
    public static SimpleNetworkWrapper NETWORK_WRAPPER;
    public static int QUBBLE_VERSION;
    public static int QUBBLE_VANILLA_VERSION;
    public static final File LLIBRARY_ROOT;
    
    @Mod.EventHandler
    public void onPreInit(final FMLPreInitializationEvent event) {
        if (!LLibrary.LLIBRARY_ROOT.exists()) {
            LLibrary.LLIBRARY_ROOT.mkdirs();
        }
        for (final ModContainer mod : Loader.instance().getModList()) {
            ConfigHandler.INSTANCE.injectConfig(mod, event.getAsmData());
            NetworkHandler.INSTANCE.injectNetworkWrapper(mod, event.getAsmData());
        }
        LLibrary.CONFIG.load();
        LLibrary.PROXY.onPreInit();
    }
    
    @Mod.EventHandler
    public void onInit(final FMLInitializationEvent event) {
        LLibrary.PROXY.onInit();
    }
    
    @Mod.EventHandler
    public void onPostInit(final FMLPostInitializationEvent event) {
        LLibrary.PROXY.onPostInit();
    }
    
    @Mod.EventHandler
    public void onFingerprintViolation(final FMLFingerprintViolationEvent event) {
        LLibrary.LOGGER.warn("Detected invalid fingerprint for file {}! You will not receive support with this tampered version of llibrary!", (Object)event.getSource().getName());
    }
    
    static {
        LOGGER = LogManager.getLogger("LLibrary");
        LLibrary.CONFIG = new LLibraryConfig();
        LLibrary.QUBBLE_VERSION = 1;
        LLibrary.QUBBLE_VANILLA_VERSION = 1;
        LLIBRARY_ROOT = new File(".", "llibrary");
        try {
            LLibraryPlugin.api = (LLibraryCoreAPI)new CoreAPIHandler();
        }
        catch (final Throwable e) {
            LLibrary.LOGGER.error("Failed to load LLibrary Core API. Is it missing?", e);
        }
    }
    
    static class CoreAPIHandler implements LLibraryCoreAPI
    {
        @SideOnly(Side.CLIENT)
        public void addRemoteLocalizations(final String language, final Map<String, String> properties) {
            LanguageHandler.INSTANCE.addRemoteLocalizations(language, properties);
        }
        
        @SideOnly(Side.CLIENT)
        public void provideStackContext(@Nonnull final ItemStack stack) {
            ItemTESRContext.INSTANCE.provideStackContext(stack);
        }
        
        @SideOnly(Side.CLIENT)
        public void providePerspectiveContext(@Nonnull final ItemCameraTransforms.TransformType transform) {
            ItemTESRContext.INSTANCE.providePerspectiveContext(transform);
        }
        
        public long getTickRate() {
            return TickRateHandler.INSTANCE.getTickRate();
        }
    }
}
