// 
// Decompiled by Procyon v0.6.0
// 

package cofh;

import org.apache.logging.log4j.LogManager;
import net.minecraft.item.Item;
import net.minecraft.init.Items;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import cofh.core.network.PacketTile;
import cofh.core.network.PacketTileInfo;
import cofh.core.key.PacketKey;
import cofh.core.network.PacketSocial;
import cofh.core.network.PacketIndexedChat;
import cofh.core.network.PacketCore;
import cofh.core.util.RegistrySocial;
import cofh.core.key.KeyHandlerCore;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import cofh.core.energy.FurnaceFuelHandler;
import cofh.core.util.oredict.OreDictionaryArbiter;
import net.minecraftforge.fml.common.event.FMLModIdMappingEvent;
import net.minecraft.command.ICommand;
import cofh.core.command.CommandHandler;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import cofh.core.enchantment.EnchantmentSmashing;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import cofh.core.network.PacketHandler;
import cofh.core.init.CorePotions;
import cofh.core.init.CoreEnchantments;
import net.minecraftforge.common.config.Configuration;
import java.io.File;
import cofh.core.init.CoreProps;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import cofh.core.gui.GuiHandler;
import cofh.core.util.ConfigHandler;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import cofh.core.proxy.Proxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "cofhcore", name = "CoFH Core", version = "4.6.3", dependencies = "required-after:forge@[14.23.4.2705,15.0.0.0);required-after:redstoneflux@[2.1.0,2.2.0);", updateJSON = "https://raw.github.com/cofh/version/master/cofhcore_update.json", acceptedMinecraftVersions = "[1.12.2]")
public class CoFHCore
{
    public static final String MOD_ID = "cofhcore";
    public static final String MOD_NAME = "CoFH Core";
    public static final String VERSION = "4.6.3";
    public static final String VERSION_MAX = "4.7.0";
    public static final String VERSION_GROUP = "required-after:cofhcore@[4.6.3,4.7.0);";
    public static final String UPDATE_URL = "https://raw.github.com/cofh/version/master/cofhcore_update.json";
    public static final String DEPENDENCIES = "required-after:forge@[14.23.4.2705,15.0.0.0);required-after:redstoneflux@[2.1.0,2.2.0);";
    public static final String MOD_GUI_FACTORY = "cofh.core.gui.GuiConfigCoreFactory";
    @Mod.Instance("cofhcore")
    public static CoFHCore instance;
    @SidedProxy(clientSide = "cofh.core.proxy.ProxyClient", serverSide = "cofh.core.proxy.Proxy")
    public static Proxy proxy;
    public static final Logger LOG;
    public static final ConfigHandler CONFIG_CORE;
    public static final ConfigHandler CONFIG_LOOT;
    public static final ConfigHandler CONFIG_CLIENT;
    public static final GuiHandler GUI_HANDLER;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        CoreProps.configDir = event.getModConfigurationDirectory();
        CoFHCore.CONFIG_CORE.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/core/common.cfg"), true));
        CoFHCore.CONFIG_CLIENT.setConfiguration(new Configuration(new File(CoreProps.configDir, "/cofh/core/client.cfg"), true));
        CoreProps.preInit();
        CoreEnchantments.preInit();
        CorePotions.preInit();
        PacketHandler.preInit();
        this.addOreDictionaryEntries();
        CoreEnchantments.register();
        this.registerHandlers();
        CoFHCore.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void initialize(final FMLInitializationEvent event) {
        CoFHCore.proxy.initialize(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        PacketHandler.postInit();
        EnchantmentSmashing.initialize();
        CoFHCore.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        CoFHCore.CONFIG_CORE.cleanUp(false, true);
        CoFHCore.CONFIG_CLIENT.cleanUp(false, true);
        CoFHCore.LOG.info("CoFH Core: Load Complete.");
    }
    
    @Mod.EventHandler
    public void serverStart(final FMLServerAboutToStartEvent event) {
        CoreProps.server = event.getServer();
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)CommandHandler.INSTANCE);
    }
    
    @Mod.EventHandler
    public void handleIdMappingEvent(final FMLModIdMappingEvent event) {
        OreDictionaryArbiter.refresh();
        FurnaceFuelHandler.refresh();
    }
    
    @Mod.EventHandler
    public void handleIMC(final FMLInterModComms.IMCEvent event) {
        OreDictionaryArbiter.initialize();
    }
    
    private void registerHandlers() {
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)CoFHCore.instance, (IGuiHandler)CoFHCore.GUI_HANDLER);
        MinecraftForge.EVENT_BUS.register((Object)KeyHandlerCore.INSTANCE);
        CommandHandler.initialize();
        FurnaceFuelHandler.initialize();
        RegistrySocial.initialize();
        PacketCore.initialize();
        PacketIndexedChat.initialize();
        PacketSocial.initialize();
        PacketKey.initialize();
        PacketTileInfo.initialize();
        PacketTile.initialize();
    }
    
    private void addOreDictionaryEntries() {
        OreDictionary.registerOre("blockGlowstone", new ItemStack(Blocks.field_150426_aN));
        OreDictionary.registerOre("blockWool", new ItemStack(Blocks.field_150325_L, 1, 32767));
        OreDictionary.registerOre("coal", new ItemStack(Items.field_151044_h));
        OreDictionary.registerOre("charcoal", new ItemStack(Items.field_151044_h, 1, 1));
        OreDictionary.registerOre("dustBlaze", new ItemStack(Items.field_151065_br));
        OreDictionary.registerOre("rodBlaze", new ItemStack(Items.field_151072_bj));
        OreDictionary.registerOre("cropBeetroot", Items.field_185164_cV);
        OreDictionary.registerOre("cropMelon", Blocks.field_150440_ba);
        OreDictionary.registerOre("cropPumpkin", Blocks.field_150423_aK);
        OreDictionary.registerOre("cropWheat", Items.field_151015_O);
        OreDictionary.registerOre("seedBeetroot", Items.field_185163_cU);
        OreDictionary.registerOre("seedMelon", Items.field_151081_bc);
        OreDictionary.registerOre("seedPumpkin", Items.field_151080_bb);
        OreDictionary.registerOre("seedWheat", Items.field_151014_N);
        OreDictionary.registerOre("cofh:potion", (Item)Items.field_151068_bn);
    }
    
    static {
        LOG = LogManager.getLogger("cofhcore");
        CONFIG_CORE = new ConfigHandler("4.6.3");
        CONFIG_LOOT = new ConfigHandler("4.6.3");
        CONFIG_CLIENT = new ConfigHandler("4.6.3");
        GUI_HANDLER = new GuiHandler();
    }
}
