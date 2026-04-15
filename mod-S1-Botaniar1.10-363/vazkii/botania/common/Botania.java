// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common;

import org.apache.logging.log4j.LogManager;
import vazkii.botania.common.block.tile.TileLightRelay;
import vazkii.botania.common.entity.EntitySpark;
import vazkii.botania.common.entity.EntitySignalFlare;
import vazkii.botania.common.entity.EntityPinkWither;
import vazkii.botania.common.entity.EntityMagicMissile;
import vazkii.botania.common.entity.EntityMagicLandmine;
import vazkii.botania.common.entity.EntityFlameRing;
import vazkii.botania.common.entity.EntityDoppleganger;
import vazkii.botania.common.entity.EntityCorporeaSpark;
import net.minecraft.entity.item.EntityPainting;
import net.minecraft.entity.item.EntityEnderCrystal;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.entity.boss.EntityWither;
import net.minecraft.entity.MultiPartEntityPart;
import net.minecraft.entity.boss.EntityDragon;
import net.minecraft.util.text.translation.I18n;
import com.google.common.collect.ImmutableList;
import vazkii.botania.common.core.handler.IMCHandler;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import vazkii.botania.common.core.command.CommandSkyblockSpread;
import vazkii.botania.common.core.command.CommandOpen;
import net.minecraft.command.ICommand;
import vazkii.botania.common.core.command.CommandShare;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import java.util.Iterator;
import net.minecraft.entity.Entity;
import vazkii.botania.api.lexicon.ITwoNamedPage;
import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import vazkii.botania.common.integration.buildcraft.StatementAPIPlugin;
import vazkii.botania.common.integration.thaumcraft.TCAspects;
import vazkii.botania.common.block.ModBlocks;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import vazkii.botania.common.entity.EntityManaBurst;
import vazkii.botania.common.world.SkyblockWorldEvents;
import vazkii.botania.common.core.loot.LootHandler;
import vazkii.botania.common.block.tile.corporea.TileCorporeaIndex;
import vazkii.botania.common.core.handler.ManaNetworkHandler;
import vazkii.botania.common.core.handler.BiomeDecorationHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.IGuiHandler;
import vazkii.botania.common.network.GuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import vazkii.botania.common.lexicon.LexiconData;
import vazkii.botania.common.crafting.ModCraftingRecipes;
import vazkii.botania.common.crafting.ModBrewRecipes;
import vazkii.botania.common.crafting.ModElvenTradeRecipes;
import vazkii.botania.common.crafting.ModManaInfusionRecipes;
import vazkii.botania.common.crafting.ModManaConjurationRecipes;
import vazkii.botania.common.crafting.ModManaAlchemyRecipes;
import vazkii.botania.common.crafting.ModRuneRecipes;
import vazkii.botania.common.crafting.ModPureDaisyRecipes;
import vazkii.botania.common.crafting.ModPetalRecipes;
import vazkii.botania.common.block.ModBanners;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import vazkii.botania.common.advancements.UseItemSuccessTrigger;
import vazkii.botania.common.advancements.RelicBindTrigger;
import vazkii.botania.common.advancements.DopplegangerNoArmorTrigger;
import vazkii.botania.common.advancements.CorporeaRequestTrigger;
import net.minecraft.advancements.ICriterionTrigger;
import net.minecraft.advancements.CriteriaTriggers;
import vazkii.botania.common.advancements.AlfPortalTrigger;
import vazkii.botania.common.world.WorldTypeSkyblock;
import vazkii.botania.common.block.ModMultiblocks;
import vazkii.botania.common.brew.ModBrews;
import vazkii.botania.common.entity.ModEntities;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.core.handler.ConfigHandler;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.common.core.handler.InternalMethodHandler;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.SidedProxy;
import vazkii.botania.common.core.proxy.IProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "botania", name = "Botania", version = "r1.10-363", dependencies = "required-after:baubles@[1.5.2,);after:thaumcraft@[6.1.BETA21,);after:jei@[1.12.2-4.13.1.220,);after:albedo@[1.0.0,)", guiFactory = "vazkii.botania.client.core.proxy.GuiFactory", acceptedMinecraftVersions = "[1.12.2]")
public class Botania
{
    public static boolean gardenOfGlassLoaded;
    public static boolean thaumcraftLoaded;
    public static boolean bcApiLoaded;
    public static boolean bloodMagicLoaded;
    public static boolean coloredLightsLoaded;
    public static boolean etFuturumLoaded;
    @Mod.Instance("botania")
    public static Botania instance;
    @SidedProxy(serverSide = "vazkii.botania.common.core.proxy.ServerProxy", clientSide = "vazkii.botania.client.core.proxy.ClientProxy")
    public static IProxy proxy;
    public static final Logger LOGGER;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        Botania.gardenOfGlassLoaded = Loader.isModLoaded("gardenofglass");
        Botania.thaumcraftLoaded = Loader.isModLoaded("thaumcraft");
        Botania.bcApiLoaded = Loader.isModLoaded("buildcraftlib");
        Botania.bloodMagicLoaded = Loader.isModLoaded("bloodmagic");
        Botania.coloredLightsLoaded = Loader.isModLoaded("easycoloredlights");
        Botania.etFuturumLoaded = Loader.isModLoaded("etfuturum");
        BotaniaAPI.internalHandler = new InternalMethodHandler();
        ConfigHandler.loadConfig(event.getSuggestedConfigurationFile());
        PacketHandler.init();
        ModEntities.init();
        ModBrews.init();
        ModMultiblocks.init();
        if (Botania.gardenOfGlassLoaded) {
            new WorldTypeSkyblock();
        }
        CriteriaTriggers.func_192118_a((ICriterionTrigger)AlfPortalTrigger.INSTANCE);
        CriteriaTriggers.func_192118_a((ICriterionTrigger)CorporeaRequestTrigger.INSTANCE);
        CriteriaTriggers.func_192118_a((ICriterionTrigger)DopplegangerNoArmorTrigger.INSTANCE);
        CriteriaTriggers.func_192118_a((ICriterionTrigger)RelicBindTrigger.INSTANCE);
        CriteriaTriggers.func_192118_a((ICriterionTrigger)UseItemSuccessTrigger.INSTANCE);
        Botania.proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        ModBanners.init();
        ModPetalRecipes.init();
        ModPureDaisyRecipes.init();
        ModRuneRecipes.init();
        ModManaAlchemyRecipes.init();
        ModManaConjurationRecipes.init();
        ModManaInfusionRecipes.init();
        ModElvenTradeRecipes.init();
        ModBrewRecipes.init();
        ModCraftingRecipes.init();
        LexiconData.init();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)Botania.instance, (IGuiHandler)new GuiHandler());
        MinecraftForge.TERRAIN_GEN_BUS.register((Object)BiomeDecorationHandler.class);
        MinecraftForge.EVENT_BUS.register((Object)ManaNetworkHandler.instance);
        MinecraftForge.EVENT_BUS.register((Object)TileCorporeaIndex.getInputHandler());
        MinecraftForge.EVENT_BUS.register((Object)new LootHandler());
        if (Botania.gardenOfGlassLoaded) {
            MinecraftForge.EVENT_BUS.register((Object)SkyblockWorldEvents.class);
        }
        FMLInterModComms.sendMessage("projecte", "interdictionblacklist", EntityManaBurst.class.getCanonicalName());
        for (final Block b : new Block[] { ModBlocks.manaGlass, ModBlocks.elfGlass, ModBlocks.bifrostPerm }) {
            FMLInterModComms.sendMessage("chiselsandbits", "ignoreblocklogic", b.getRegistryName().toString());
        }
        if (Botania.thaumcraftLoaded) {
            if (ConfigHandler.enableThaumcraftAspects) {
                MinecraftForge.EVENT_BUS.register((Object)TCAspects.class);
            }
            ModBrews.initTC();
            ModBrewRecipes.initTC();
        }
        if (Botania.bcApiLoaded) {
            new StatementAPIPlugin();
        }
        Botania.proxy.init(event);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        if (Botania.thaumcraftLoaded) {
            try {
                final Class<? extends Entity> clazz = (Class<? extends Entity>)Class.forName("thaumcraft.common.entities.EntityFluxRift");
                BotaniaAPI.blacklistEntityFromGravityRod(clazz);
            }
            catch (final ClassNotFoundException ex) {}
        }
        ModBlocks.addDispenserBehaviours();
        ConfigHandler.loadPostInit();
        LexiconData.postInit();
        int words = 0;
        for (final LexiconEntry entry : BotaniaAPI.getAllEntries()) {
            for (final LexiconPage page : entry.pages) {
                words += this.countWords(page.getUnlocalizedName());
                if (page instanceof ITwoNamedPage) {
                    words += this.countWords(((ITwoNamedPage)page).getSecondUnlocalizedName());
                }
            }
        }
        Botania.LOGGER.info("The Lexica Botania has {} words.", (Object)words);
        this.registerDefaultEntityBlacklist();
        Botania.proxy.postInit(event);
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerAboutToStartEvent event) {
        final String clname = BotaniaAPI.internalHandler.getClass().getName();
        final String expect = "vazkii.botania.common.core.handler.InternalMethodHandler";
        if (!clname.equals(expect)) {
            new IllegalAccessError("The Botania API internal method handler has been overriden. This will cause crashes and compatibility issues, and that's why it's marked as \"Do not Override\". Whoever had the brilliant idea of overriding it needs to go back to elementary school and learn to read. (Expected classname: " + expect + ", Actual classname: " + clname + ")").printStackTrace();
            FMLCommonHandler.instance().exitJava(1, true);
        }
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandShare());
        event.registerServerCommand((ICommand)new CommandOpen());
        if (Botania.gardenOfGlassLoaded) {
            event.registerServerCommand((ICommand)new CommandSkyblockSpread());
        }
    }
    
    @Mod.EventHandler
    public void serverStopping(final FMLServerStoppingEvent event) {
        ManaNetworkHandler.instance.clear();
    }
    
    @Mod.EventHandler
    public void handleIMC(final FMLInterModComms.IMCEvent event) {
        IMCHandler.processMessages((ImmutableList<FMLInterModComms.IMCMessage>)event.getMessages());
    }
    
    private int countWords(final String s) {
        final String s2 = I18n.func_74838_a(s);
        return s2.split("\\s+").length;
    }
    
    private void registerDefaultEntityBlacklist() {
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)EntityDragon.class);
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)MultiPartEntityPart.class);
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)EntityWither.class);
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)EntityItemFrame.class);
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)EntityEnderCrystal.class);
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)EntityPainting.class);
        BotaniaAPI.blacklistEntityFromGravityRod(EntityCorporeaSpark.class);
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)EntityDoppleganger.class);
        BotaniaAPI.blacklistEntityFromGravityRod(EntityFlameRing.class);
        BotaniaAPI.blacklistEntityFromGravityRod(EntityMagicLandmine.class);
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)EntityMagicMissile.class);
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)EntityManaBurst.class);
        BotaniaAPI.blacklistEntityFromGravityRod((Class<? extends Entity>)EntityPinkWither.class);
        BotaniaAPI.blacklistEntityFromGravityRod(EntitySignalFlare.class);
        BotaniaAPI.blacklistEntityFromGravityRod(EntitySpark.class);
        BotaniaAPI.blacklistEntityFromGravityRod(TileLightRelay.EntityPlayerMover.class);
    }
    
    static {
        Botania.gardenOfGlassLoaded = false;
        Botania.thaumcraftLoaded = false;
        Botania.bcApiLoaded = false;
        Botania.bloodMagicLoaded = false;
        Botania.coloredLightsLoaded = false;
        Botania.etFuturumLoaded = false;
        LOGGER = LogManager.getLogger("botania");
    }
}
