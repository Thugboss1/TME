// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism;

import net.minecraft.init.SoundEvents;
import de.teamlapen.vampirism.api.entity.vampire.IVampireMob;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.block.material.Material;
import de.teamlapen.vampirism.api.entity.hunter.IHunterMob;
import net.minecraft.item.Item;
import de.teamlapen.vampirism.core.ModItems;
import net.minecraft.item.ItemStack;
import de.teamlapen.vampirism.network.ModPacketDispatcher;
import de.teamlapen.vampirism.player.vampire.BloodVision;
import de.teamlapen.vampirism.player.vampire.NightVision;
import java.awt.Color;
import de.teamlapen.vampirism.api.entity.player.hunter.IHunterPlayer;
import net.minecraft.util.text.TextFormatting;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import de.teamlapen.vampirism.api.items.IAlchemicalCauldronCraftingManager;
import de.teamlapen.vampirism.api.world.IGarlicChunkHandler;
import de.teamlapen.vampirism.api.items.IHunterWeaponCraftingManager;
import de.teamlapen.vampirism.inventory.AlchemicalCauldronCraftingManager;
import de.teamlapen.vampirism.world.GarlicChunkHandler;
import de.teamlapen.vampirism.inventory.HunterWeaponCraftingManager;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionManager;
import de.teamlapen.vampirism.api.items.IBloodPotionRegistry;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampireVisionRegistry;
import de.teamlapen.vampirism.api.entity.player.skills.ISkillManager;
import de.teamlapen.vampirism.api.entity.player.actions.IActionManager;
import de.teamlapen.vampirism.api.entity.IVampirismEntityRegistry;
import de.teamlapen.vampirism.api.entity.ISundamageRegistry;
import de.teamlapen.vampirism.api.entity.factions.IFactionRegistry;
import de.teamlapen.vampirism.potion.blood.BloodPotionRegistry;
import de.teamlapen.vampirism.entity.converted.DefaultConvertingHandler;
import de.teamlapen.vampirism.entity.action.EntityActionManager;
import de.teamlapen.vampirism.util.GeneralRegistryImpl;
import de.teamlapen.vampirism.player.actions.ActionManager;
import de.teamlapen.vampirism.entity.SundamageRegistry;
import de.teamlapen.vampirism.player.skills.SkillManager;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.entity.factions.FactionRegistry;
import net.minecraft.launchwrapper.Launch;
import de.teamlapen.vampirism.modcompat.guide.GuideAPICompat;
import de.teamlapen.vampirism.modcompat.SpongeModCompat;
import de.teamlapen.lib.lib.util.IModCompat;
import de.teamlapen.vampirism.modcompat.jei.JEIModCompat;
import net.minecraftforge.common.util.ModFixs;
import de.teamlapen.vampirism.util.ScoreboardUtil;
import net.minecraftforge.fml.common.network.IGuiHandler;
import de.teamlapen.vampirism.network.ModGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import de.teamlapen.vampirism.tileentity.TileTent;
import de.teamlapen.vampirism.core.ModBlocks;
import net.minecraft.util.datafix.IFixType;
import de.teamlapen.vampirism.core.ModEntities;
import net.minecraft.util.datafix.FixTypes;
import net.minecraftforge.fml.common.FMLCommonHandler;
import de.teamlapen.vampirism.config.BloodGrinderValueLoader;
import de.teamlapen.vampirism.config.Balance;
import java.io.File;
import de.teamlapen.vampirism.world.villages.VampirismVillage;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import de.teamlapen.vampirism.tests.Tests;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import de.teamlapen.vampirism.config.BloodValueLoader;
import de.teamlapen.vampirism.entity.converted.VampirismEntityRegistry;
import de.teamlapen.vampirism.core.TestCommand;
import net.minecraft.command.ICommand;
import de.teamlapen.vampirism.core.VampirismCommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.google.common.collect.ImmutableList;
import de.teamlapen.vampirism.modcompat.IMCHandler;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import de.teamlapen.vampirism.util.HalloweenSpecial;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import de.teamlapen.vampirism.entity.VampirismEntitySelectors;
import de.teamlapen.vampirism.util.Permissions;
import de.teamlapen.vampirism.world.gen.structure.StructureManager;
import de.teamlapen.vampirism.potion.blood.BloodPotions;
import de.teamlapen.vampirism.util.VampireBookManager;
import de.teamlapen.vampirism.util.SupporterManager;
import de.teamlapen.vampirism.entity.factions.FactionPlayerHandler;
import de.teamlapen.lib.lib.network.ISyncable;
import de.teamlapen.vampirism.util.REFERENCE;
import de.teamlapen.vampirism.entity.ExtendedCreature;
import de.teamlapen.vampirism.player.hunter.HunterPlayer;
import de.teamlapen.lib.lib.entity.IPlayerEventListener;
import net.minecraftforge.common.capabilities.Capability;
import de.teamlapen.lib.HelperRegistry;
import de.teamlapen.vampirism.player.vampire.VampirePlayer;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import de.teamlapen.vampirism.world.gen.VampirismWorldGen;
import de.teamlapen.vampirism.world.loot.LootHandler;
import de.teamlapen.vampirism.entity.ModEntityEventHandler;
import de.teamlapen.vampirism.player.ModPlayerEventHandler;
import de.teamlapen.vampirism.core.ModEventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import de.teamlapen.vampirism.config.Configs;
import de.teamlapen.lib.lib.util.VersionChecker;
import de.teamlapen.vampirism.core.RegistryManager;
import de.teamlapen.lib.lib.util.ModCompatLoader;
import net.minecraftforge.fml.common.SidedProxy;
import de.teamlapen.vampirism.proxy.IProxy;
import net.minecraft.item.ItemArmor;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.entity.EnumCreatureType;
import net.minecraft.creativetab.CreativeTabs;
import de.teamlapen.lib.lib.network.AbstractPacketDispatcher;
import de.teamlapen.lib.lib.util.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "vampirism", name = "Vampirism", version = "1.6.2", acceptedMinecraftVersions = "[1.12,)", dependencies = "required-after:forge@[14.23.1.2554,);after:guideapi", guiFactory = "de.teamlapen.vampirism.client.core.ModGuiFactory", updateJSON = "https://maxanier.de/projects/vampirism/versions.json")
public class VampirismMod
{
    public static final Logger log;
    public static final AbstractPacketDispatcher dispatcher;
    public static final CreativeTabs creativeTab;
    private static final EnumCreatureType HUNTER_CREATURE_TYPE;
    private static final EnumCreatureType VAMPIRE_CREATURE_TYPE;
    private static final EnumCreatureAttribute VAMPIRE_CREATURE_ATTRIBUTE;
    private static final ItemArmor.ArmorMaterial OBSIDIAN_ARMOR_MATERIAL;
    @Mod.Instance("vampirism")
    public static VampirismMod instance;
    @SidedProxy(clientSide = "de.teamlapen.vampirism.proxy.ClientProxy", serverSide = "de.teamlapen.vampirism.proxy.ServerProxy")
    public static IProxy proxy;
    public static boolean inDev;
    public final ModCompatLoader modCompatLoader;
    private final RegistryManager registryManager;
    private VersionChecker.VersionInfo versionInfo;
    
    public static boolean isRealism() {
        return Configs.realism_mode;
    }
    
    public VampirismMod() {
        this.modCompatLoader = new ModCompatLoader("vampirism/vampirism_mod_compat.cfg");
        this.addModCompats();
        this.registryManager = new RegistryManager();
        MinecraftForge.EVENT_BUS.register((Object)this.registryManager);
        this.setupAPI1();
    }
    
    public VersionChecker.VersionInfo getVersionInfo() {
        return this.versionInfo;
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        this.finishAPI1();
        final String currentVersion = "@VERSION@".equals("1.6.2") ? "0.0.0-test" : "1.6.2";
        if (Configs.disable_versionCheck) {
            this.versionInfo = new VersionChecker.VersionInfo(currentVersion);
        }
        else {
            this.versionInfo = VersionChecker.executeVersionCheck("https://maxanier.de/projects/vampirism/versions.php", currentVersion, !VampirismMod.inDev && !Configs.disable_collectVersionStat);
        }
        final ModEventHandler eventHandler = new ModEventHandler();
        MinecraftForge.EVENT_BUS.register((Object)eventHandler);
        MinecraftForge.TERRAIN_GEN_BUS.register((Object)eventHandler);
        MinecraftForge.EVENT_BUS.register((Object)new ModPlayerEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new ModEntityEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)LootHandler.getInstance());
        GameRegistry.registerWorldGenerator((IWorldGenerator)VampirismWorldGen.getInstance(), 1000);
        HelperRegistry.registerPlayerEventReceivingCapability(VampirePlayer.CAP, VampirePlayer.class);
        HelperRegistry.registerPlayerEventReceivingCapability(HunterPlayer.CAP, HunterPlayer.class);
        HelperRegistry.registerSyncableEntityCapability(ExtendedCreature.CAP, REFERENCE.EXTENDED_CREATURE_KEY, ExtendedCreature.class);
        HelperRegistry.registerSyncablePlayerCapability(VampirePlayer.CAP, REFERENCE.VAMPIRE_PLAYER_KEY, VampirePlayer.class);
        HelperRegistry.registerSyncablePlayerCapability(HunterPlayer.CAP, REFERENCE.HUNTER_PLAYER_KEY, HunterPlayer.class);
        HelperRegistry.registerSyncablePlayerCapability(FactionPlayerHandler.CAP, REFERENCE.FACTION_PLAYER_HANDLER_KEY, FactionPlayerHandler.class);
        SupporterManager.getInstance().initAsync();
        VampireBookManager.getInstance().init();
        BloodPotions.register();
        StructureManager.init();
        Permissions.init();
        VampirismEntitySelectors.registerSelectors();
        this.registryManager.onInitStep(IInitListener.Step.INIT, (FMLStateEvent)event);
        VampirismMod.proxy.onInitStep(IInitListener.Step.INIT, (FMLStateEvent)event);
        this.modCompatLoader.onInitStep(IInitListener.Step.INIT, (FMLStateEvent)event);
        if (HalloweenSpecial.shouldEnable()) {
            HalloweenSpecial.enable();
            MinecraftForge.EVENT_BUS.register((Object)new HalloweenSpecial());
        }
    }
    
    @Mod.EventHandler
    public void interModComm(final FMLInterModComms.IMCEvent event) {
        IMCHandler.handleInterModMessage((ImmutableList<FMLInterModComms.IMCMessage>)event.getMessages());
    }
    
    @Mod.EventHandler
    public void onServerStart(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new VampirismCommand());
        event.registerServerCommand((ICommand)new TestCommand());
        VampirismEntityRegistry.getBiteableEntryManager().initDynamic();
        BloodValueLoader.onServerStarting(event.getServer());
    }
    
    @Mod.EventHandler
    public void onServerStarted(final FMLServerStartedEvent event) {
        if (!LootHandler.getInstance().checkAndResetInsertedAll()) {
            VampirismMod.log.w("LootTables", "-------------------------------", new Object[0]);
            VampirismMod.log.w("LootTables", "Failed to inject all loottables", new Object[0]);
            VampirismMod.log.w("LootTables", "-------------------------------", new Object[0]);
        }
    }
    
    @Mod.EventHandler
    public void onServerStopping(final FMLServerStoppingEvent event) {
        BloodValueLoader.onServerStopping();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        this.finishAPI2();
        this.registryManager.onInitStep(IInitListener.Step.POST_INIT, (FMLStateEvent)event);
        VampirismMod.proxy.onInitStep(IInitListener.Step.POST_INIT, (FMLStateEvent)event);
        this.modCompatLoader.onInitStep(IInitListener.Step.POST_INIT, (FMLStateEvent)event);
        if (VampirismMod.inDev) {
            Tests.runBackgroundTests();
        }
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        this.checkDevEnv();
        HunterPlayer.registerCapability();
        VampirePlayer.registerCapability();
        FactionPlayerHandler.registerCapability();
        ExtendedCreature.registerCapability();
        VampirismVillage.registerCapability();
        this.setupAPI2();
        Configs.init(new File(event.getModConfigurationDirectory(), "vampirism"), VampirismMod.inDev);
        Balance.init(new File(event.getModConfigurationDirectory(), "vampirism"), VampirismMod.inDev);
        BloodValueLoader.init(new File(event.getModConfigurationDirectory(), "vampirism"));
        BloodGrinderValueLoader.init(new File(event.getModConfigurationDirectory(), "vampirism"));
        this.modCompatLoader.onInitStep(IInitListener.Step.PRE_INIT, (FMLStateEvent)event);
        this.setupAPI3();
        final ModFixs fixer = FMLCommonHandler.instance().getDataFixer().init("vampirism", 5);
        fixer.registerFix((IFixType)FixTypes.ENTITY, ModEntities.getEntityIDFixer());
        fixer.registerFix((IFixType)FixTypes.BLOCK_ENTITY, ModBlocks.getTileEntityIDFixer());
        fixer.registerFix((IFixType)FixTypes.BLOCK_ENTITY, TileTent.getTentFixer());
        fixer.registerFix((IFixType)FixTypes.ENTITY, ModEntities.getEntityCapabilityFixer());
        fixer.registerFix((IFixType)FixTypes.PLAYER, ModEntities.getPlayerCapabilityFixer());
        VampirismMod.dispatcher.registerPackets();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)VampirismMod.instance, (IGuiHandler)new ModGuiHandler());
        this.registryManager.onInitStep(IInitListener.Step.PRE_INIT, (FMLStateEvent)event);
        VampirismMod.proxy.onInitStep(IInitListener.Step.PRE_INIT, (FMLStateEvent)event);
        ScoreboardUtil.init();
    }
    
    private void addModCompats() {
        this.modCompatLoader.addModCompat(new JEIModCompat());
        this.modCompatLoader.addModCompat(new SpongeModCompat());
        this.modCompatLoader.addModCompat(new GuideAPICompat());
    }
    
    private void checkDevEnv() {
        if (Launch.blackboard.get("fml.deobfuscatedEnvironment")) {
            VampirismMod.inDev = true;
            VampirismMod.log.setDebug(true);
            if (FMLCommonHandler.instance().getSide().isClient()) {
                VampirismMod.log.displayModID();
            }
        }
    }
    
    private void finishAPI1() {
        ((FactionRegistry)VampirismAPI.factionRegistry()).finish();
        ((SkillManager)VampirismAPI.skillManager()).buildSkillTrees();
    }
    
    private void finishAPI2() {
        ((VampirismEntityRegistry)VampirismAPI.entityRegistry()).finishRegistration();
    }
    
    private void setupAPI1() {
        final FactionRegistry factionRegistry = new FactionRegistry();
        final SundamageRegistry sundamageRegistry = new SundamageRegistry();
        final VampirismEntityRegistry biteableRegistry = new VampirismEntityRegistry();
        final ActionManager actionManager = new ActionManager();
        final SkillManager skillManager = new SkillManager();
        final GeneralRegistryImpl generalRegistry = new GeneralRegistryImpl();
        final EntityActionManager entityActionManager = new EntityActionManager();
        biteableRegistry.setDefaultConvertingHandlerCreator(DefaultConvertingHandler::new);
        final BloodPotionRegistry bloodPotionRegistry = new BloodPotionRegistry();
        VampirismAPI.setUpRegistries(factionRegistry, sundamageRegistry, biteableRegistry, actionManager, skillManager, generalRegistry, bloodPotionRegistry, entityActionManager);
        VampirismAPI.setUpAccessors(HunterWeaponCraftingManager.getInstance(), new GarlicChunkHandler.Provider(), AlchemicalCauldronCraftingManager.getInstance());
    }
    
    private void setupAPI2() {
        VReference.VAMPIRE_FACTION = VampirismAPI.factionRegistry().registerPlayableFaction("Vampire", IVampirePlayer.class, -8909405, REFERENCE.VAMPIRE_PLAYER_KEY, VampirePlayer.CAP, 15);
        VReference.VAMPIRE_FACTION.setChatColor(TextFormatting.DARK_PURPLE).setUnlocalizedName("text.vampirism.vampire", "text.vampirism.vampires");
        VReference.HUNTER_FACTION = VampirismAPI.factionRegistry().registerPlayableFaction("Hunter", IHunterPlayer.class, Color.BLUE.getRGB(), REFERENCE.HUNTER_PLAYER_KEY, HunterPlayer.CAP, 15);
        VReference.HUNTER_FACTION.setChatColor(TextFormatting.DARK_BLUE).setUnlocalizedName("text.vampirism.hunter", "text.vampirism.hunters");
        VReference.HUNTER_CREATURE_TYPE = VampirismMod.HUNTER_CREATURE_TYPE;
        VReference.VAMPIRE_CREATURE_TYPE = VampirismMod.VAMPIRE_CREATURE_TYPE;
        VReference.VAMPIRE_CREATURE_ATTRIBUTE = VampirismMod.VAMPIRE_CREATURE_ATTRIBUTE;
        VReference.OBSIDIAN_ARMOR_MATERIAL = VampirismMod.OBSIDIAN_ARMOR_MATERIAL;
    }
    
    private void setupAPI3() {
        VReference.vision_nightVision = VampirismAPI.vampireVisionRegistry().registerVision("nightVision", new NightVision());
        VReference.vision_bloodVision = VampirismAPI.vampireVisionRegistry().registerVision("bloodVision", new BloodVision());
    }
    
    static {
        log = new Logger("vampirism", "de.teamlapen.vampirism");
        dispatcher = new ModPacketDispatcher();
        creativeTab = new CreativeTabs("vampirism") {
            public ItemStack func_78016_d() {
                return new ItemStack((Item)ModItems.vampire_fang);
            }
        };
        HUNTER_CREATURE_TYPE = EnumHelper.addCreatureType("VAMPIRISM_HUNTER", (Class)IHunterMob.class, 25, Material.field_151579_a, false, false);
        VAMPIRE_CREATURE_TYPE = EnumHelper.addCreatureType("VAMPIRISM_VAMPIRE", (Class)IVampireMob.class, 30, Material.field_151579_a, false, false);
        VAMPIRE_CREATURE_ATTRIBUTE = EnumHelper.addCreatureAttribute("VAMPIRISM_VAMPIRE");
        OBSIDIAN_ARMOR_MATERIAL = EnumHelper.addArmorMaterial("obsidian", "diamond", 37, new int[] { 3, 7, 9, 3 }, 10, SoundEvents.field_187716_o, 2.0f);
        VampirismMod.inDev = false;
    }
}
