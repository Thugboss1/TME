// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs;

import net.minecraft.client.Minecraft;
import com.mojang.authlib.GameProfile;
import net.minecraftforge.common.util.FakePlayer;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.command.ICommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import noppes.npcs.items.ItemScripted;
import net.minecraftforge.fml.common.event.FMLServerStoppedEvent;
import noppes.npcs.controllers.ServerCloneController;
import noppes.npcs.controllers.QuestController;
import noppes.npcs.controllers.DialogController;
import noppes.npcs.controllers.BankController;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import java.util.Iterator;
import java.util.Set;
import net.minecraft.block.BlockIce;
import net.minecraft.block.BlockVine;
import net.minecraft.block.BlockLeaves;
import net.minecraft.util.ResourceLocation;
import net.minecraft.block.Block;
import noppes.npcs.api.wrapper.WrapperNpcAPI;
import noppes.npcs.controllers.MassBlockController;
import noppes.npcs.controllers.LinkedNpcController;
import noppes.npcs.controllers.SpawnController;
import noppes.npcs.controllers.GlobalDataController;
import noppes.npcs.controllers.TransportController;
import noppes.npcs.controllers.PlayerDataController;
import noppes.npcs.controllers.FactionController;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import nikedemos.markovnames.generators.MarkovSpanish;
import nikedemos.markovnames.generators.MarkovCustomNPCsClassic;
import nikedemos.markovnames.generators.MarkovAztec;
import nikedemos.markovnames.generators.MarkovAncientGreek;
import nikedemos.markovnames.generators.MarkovOldNorse;
import nikedemos.markovnames.generators.MarkovSaami;
import nikedemos.markovnames.generators.MarkovWelsh;
import nikedemos.markovnames.generators.MarkovSlavic;
import nikedemos.markovnames.generators.MarkovJapanese;
import nikedemos.markovnames.generators.MarkovRoman;
import noppes.npcs.controllers.RecipeController;
import net.minecraftforge.common.ForgeModContainer;
import noppes.npcs.controllers.ScriptController;
import noppes.npcs.controllers.PixelmonHelper;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.ObfuscationReflectionHelper;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.RangedAttribute;
import net.minecraftforge.common.ForgeChunkManager;
import noppes.npcs.controllers.ChunkController;
import noppes.npcs.api.NpcAPI;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.IGuiHandler;
import noppes.npcs.api.wrapper.ItemStackWrapper;
import noppes.npcs.controllers.data.MarkData;
import noppes.npcs.api.wrapper.WrapperEntityData;
import net.minecraft.nbt.NBTBase;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.common.capabilities.Capability;
import noppes.npcs.controllers.data.PlayerData;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import nikedemos.markovnames.generators.MarkovGenerator;
import net.minecraft.server.MinecraftServer;
import noppes.npcs.command.CommandNoppes;
import noppes.npcs.config.ConfigLoader;
import net.minecraftforge.fml.common.network.FMLEventChannel;
import java.io.File;
import net.minecraftforge.fml.common.SidedProxy;
import noppes.npcs.config.ConfigProp;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "customnpcs", name = "CustomNpcs", version = "1.12", acceptedMinecraftVersions = "1.12, 1.12.1, 1.12.2")
public class CustomNpcs
{
    public static final String MODID = "customnpcs";
    @ConfigProp(info = "Whether scripting is enabled or not")
    public static boolean EnableScripting;
    @ConfigProp(info = "Arguments given to the Nashorn scripting library")
    public static String NashorArguments;
    @ConfigProp(info = "Disable Chat Bubbles")
    public static boolean EnableChatBubbles;
    @ConfigProp(info = "Navigation search range for NPCs. Not recommended to increase if you have a slow pc or on a server")
    public static int NpcNavRange;
    @ConfigProp(info = "Set to true if you want the dialog command option to be able to use op commands like tp etc")
    public static boolean NpcUseOpCommands;
    @ConfigProp
    public static boolean InventoryGuiEnabled;
    @ConfigProp
    public static boolean FixUpdateFromPre_1_12;
    @ConfigProp(info = "If you are running sponge and you want to disable the permissions set this to true")
    public static boolean DisablePermissions;
    @ConfigProp
    public static boolean SceneButtonsEnabled;
    @ConfigProp
    public static boolean EnableDefaultEyes;
    public static long ticks;
    @SidedProxy(clientSide = "noppes.npcs.client.ClientProxy", serverSide = "noppes.npcs.CommonProxy")
    public static CommonProxy proxy;
    @ConfigProp(info = "Enables CustomNpcs startup update message")
    public static boolean EnableUpdateChecker;
    public static CustomNpcs instance;
    public static boolean FreezeNPCs;
    @ConfigProp(info = "Only ops can create and edit npcs")
    public static boolean OpsOnly;
    @ConfigProp(info = "Default interact line. Leave empty to not have one")
    public static String DefaultInteractLine;
    @ConfigProp(info = "Number of chunk loading npcs that can be active at the same time")
    public static int ChuckLoaders;
    public static File Dir;
    @ConfigProp(info = "Enables leaves decay")
    public static boolean LeavesDecayEnabled;
    @ConfigProp(info = "Enables Vine Growth")
    public static boolean VineGrowthEnabled;
    @ConfigProp(info = "Enables Ice Melting")
    public static boolean IceMeltsEnabled;
    @ConfigProp(info = "Normal players can use soulstone on animals")
    public static boolean SoulStoneAnimals;
    @ConfigProp(info = "Normal players can use soulstone on all npcs")
    public static boolean SoulStoneNPCs;
    @ConfigProp(info = "Type 0 = Normal, Type 1 = Solid")
    public static int HeadWearType;
    @ConfigProp(info = "When set to Minecraft it will use minecrafts font, when Default it will use OpenSans. Can only use fonts installed on your PC")
    public static String FontType;
    @ConfigProp(info = "Font size for custom fonts (doesn't work with minecrafts font)")
    public static int FontSize;
    @ConfigProp
    public static boolean NpcSpeachTriggersChatEvent;
    @ConfigProp(info = "Enable logging trader transactions")
    public static boolean EnableLog;
    public static FMLEventChannel Channel;
    public static FMLEventChannel ChannelPlayer;
    public static ConfigLoader Config;
    public static CommandNoppes NoppesCommand;
    public static boolean VerboseDebug;
    public static MinecraftServer Server;
    public static final MarkovGenerator[] MARKOV_GENERATOR;
    
    public CustomNpcs() {
        CustomNpcs.instance = this;
    }
    
    @Mod.EventHandler
    public void load(final FMLPreInitializationEvent ev) {
        CustomNpcs.Channel = NetworkRegistry.INSTANCE.newEventDrivenChannel("CustomNPCs");
        CustomNpcs.ChannelPlayer = NetworkRegistry.INSTANCE.newEventDrivenChannel("CustomNPCsPlayer");
        (CustomNpcs.Dir = new File(new File(ev.getModConfigurationDirectory(), ".."), "customnpcs")).mkdir();
        (CustomNpcs.Config = new ConfigLoader(this.getClass(), ev.getModConfigurationDirectory(), "CustomNpcs")).loadConfig();
        if (CustomNpcs.NpcNavRange < 16) {
            CustomNpcs.NpcNavRange = 16;
        }
        CustomItems.load();
        CapabilityManager.INSTANCE.register((Class)PlayerData.class, (Capability.IStorage)new Capability.IStorage() {
            public NBTBase writeNBT(final Capability capability, final Object instance, final EnumFacing side) {
                return null;
            }
            
            public void readNBT(final Capability capability, final Object instance, final EnumFacing side, final NBTBase nbt) {
            }
        }, (Class)PlayerData.class);
        CapabilityManager.INSTANCE.register((Class)WrapperEntityData.class, (Capability.IStorage)new Capability.IStorage() {
            public NBTBase writeNBT(final Capability capability, final Object instance, final EnumFacing side) {
                return null;
            }
            
            public void readNBT(final Capability capability, final Object instance, final EnumFacing side, final NBTBase nbt) {
            }
        }, (Class)WrapperEntityData.class);
        CapabilityManager.INSTANCE.register((Class)MarkData.class, (Capability.IStorage)new Capability.IStorage() {
            public NBTBase writeNBT(final Capability capability, final Object instance, final EnumFacing side) {
                return null;
            }
            
            public void readNBT(final Capability capability, final Object instance, final EnumFacing side, final NBTBase nbt) {
            }
        }, (Class)MarkData.class);
        CapabilityManager.INSTANCE.register((Class)ItemStackWrapper.class, (Capability.IStorage)new Capability.IStorage<ItemStackWrapper>() {
            public NBTBase writeNBT(final Capability capability, final ItemStackWrapper instance, final EnumFacing side) {
                return null;
            }
            
            public void readNBT(final Capability capability, final ItemStackWrapper instance, final EnumFacing side, final NBTBase nbt) {
            }
        }, () -> null);
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)CustomNpcs.proxy);
        MinecraftForge.EVENT_BUS.register((Object)new ServerEventsHandler());
        MinecraftForge.EVENT_BUS.register((Object)new ServerTickHandler());
        MinecraftForge.EVENT_BUS.register((Object)new CustomEntities());
        MinecraftForge.EVENT_BUS.register((Object)CustomNpcs.proxy);
        NpcAPI.Instance().events().register((Object)new AbilityEventHandler());
        ForgeChunkManager.setForcedChunkLoadingCallback((Object)this, (ForgeChunkManager.LoadingCallback)new ChunkController());
        CustomNpcs.proxy.load();
        ObfuscationReflectionHelper.setPrivateValue((Class)RangedAttribute.class, (Object)SharedMonsterAttributes.field_111267_a, (Object)Double.MAX_VALUE, 1);
    }
    
    @Mod.EventHandler
    public void load(final FMLInitializationEvent ev) {
        PixelmonHelper.load();
        final ScriptController controller = new ScriptController();
        if (CustomNpcs.EnableScripting && controller.languages.size() > 0) {
            MinecraftForge.EVENT_BUS.register((Object)controller);
            MinecraftForge.EVENT_BUS.register((Object)new ScriptPlayerEventHandler().registerForgeEvents());
            MinecraftForge.EVENT_BUS.register((Object)new ScriptItemEventHandler());
        }
        ForgeModContainer.fullBoundingBoxLadders = true;
        new RecipeController();
        CustomNpcs.proxy.postload();
        new CustomNpcsPermissions();
        CustomNpcs.MARKOV_GENERATOR[0] = new MarkovRoman(3);
        CustomNpcs.MARKOV_GENERATOR[1] = new MarkovJapanese(4);
        CustomNpcs.MARKOV_GENERATOR[2] = new MarkovSlavic(3);
        CustomNpcs.MARKOV_GENERATOR[3] = new MarkovWelsh(3);
        CustomNpcs.MARKOV_GENERATOR[4] = new MarkovSaami(3);
        CustomNpcs.MARKOV_GENERATOR[5] = new MarkovOldNorse(4);
        CustomNpcs.MARKOV_GENERATOR[6] = new MarkovAncientGreek(3);
        CustomNpcs.MARKOV_GENERATOR[7] = new MarkovAztec(3);
        CustomNpcs.MARKOV_GENERATOR[8] = new MarkovCustomNPCsClassic(3);
        CustomNpcs.MARKOV_GENERATOR[9] = new MarkovSpanish(3);
        System.out.println("Markov dictionaries loaded!");
    }
    
    @Mod.EventHandler
    public void setAboutToStart(final FMLServerAboutToStartEvent event) {
        CustomNpcs.Server = event.getServer();
        ChunkController.instance.clear();
        FactionController.instance.load();
        new PlayerDataController();
        new TransportController();
        new GlobalDataController();
        new SpawnController();
        new LinkedNpcController();
        new MassBlockController();
        ScriptController.Instance.loadCategories();
        ScriptController.Instance.loadStoredData();
        ScriptController.Instance.loadPlayerScripts();
        ScriptController.Instance.loadForgeScripts();
        ScriptController.HasStart = false;
        WrapperNpcAPI.clearCache();
        final Set<ResourceLocation> names = Block.field_149771_c.func_148742_b();
        for (final ResourceLocation name : names) {
            final Block block = (Block)Block.field_149771_c.func_82594_a((Object)name);
            if (block instanceof BlockLeaves) {
                block.func_149675_a(CustomNpcs.LeavesDecayEnabled);
            }
            if (block instanceof BlockVine) {
                block.func_149675_a(CustomNpcs.VineGrowthEnabled);
            }
            if (block instanceof BlockIce) {
                block.func_149675_a(CustomNpcs.IceMeltsEnabled);
            }
        }
    }
    
    @Mod.EventHandler
    public void started(final FMLServerStartedEvent event) {
        RecipeController.instance.load();
        new BankController();
        DialogController.instance.load();
        QuestController.instance.load();
        ScriptController.HasStart = true;
        ServerCloneController.Instance = new ServerCloneController();
    }
    
    @Mod.EventHandler
    public void stopped(final FMLServerStoppedEvent event) {
        ServerCloneController.Instance = null;
        CustomNpcs.Server = null;
        ItemScripted.Resources.clear();
    }
    
    @Mod.EventHandler
    public void serverstart(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)CustomNpcs.NoppesCommand);
        EntityNPCInterface.ChatEventPlayer = new FakePlayer(event.getServer().func_71218_a(0), (GameProfile)EntityNPCInterface.ChatEventProfile);
        EntityNPCInterface.CommandPlayer = new FakePlayer(event.getServer().func_71218_a(0), (GameProfile)EntityNPCInterface.CommandProfile);
        EntityNPCInterface.GenericPlayer = new FakePlayer(event.getServer().func_71218_a(0), (GameProfile)EntityNPCInterface.GenericProfile);
    }
    
    public static File getWorldSaveDirectory() {
        return getWorldSaveDirectory(null);
    }
    
    public static File getWorldSaveDirectory(final String s) {
        try {
            File dir = new File(".");
            if (CustomNpcs.Server != null) {
                if (!CustomNpcs.Server.func_71262_S()) {
                    dir = new File(Minecraft.func_71410_x().field_71412_D, "saves");
                }
                dir = new File(new File(dir, CustomNpcs.Server.func_71270_I()), "customnpcs");
            }
            if (s != null) {
                dir = new File(dir, s);
            }
            if (!dir.exists()) {
                dir.mkdirs();
            }
            return dir;
        }
        catch (final Exception var2) {
            LogWriter.error("Error getting worldsave", var2);
            return null;
        }
    }
    
    static {
        CustomNpcs.EnableScripting = true;
        CustomNpcs.NashorArguments = "-strict";
        CustomNpcs.EnableChatBubbles = true;
        CustomNpcs.NpcNavRange = 32;
        CustomNpcs.NpcUseOpCommands = false;
        CustomNpcs.InventoryGuiEnabled = true;
        CustomNpcs.FixUpdateFromPre_1_12 = false;
        CustomNpcs.DisablePermissions = false;
        CustomNpcs.SceneButtonsEnabled = true;
        CustomNpcs.EnableDefaultEyes = true;
        CustomNpcs.EnableUpdateChecker = true;
        CustomNpcs.FreezeNPCs = false;
        CustomNpcs.OpsOnly = false;
        CustomNpcs.DefaultInteractLine = "Hello @p";
        CustomNpcs.ChuckLoaders = 20;
        CustomNpcs.LeavesDecayEnabled = true;
        CustomNpcs.VineGrowthEnabled = true;
        CustomNpcs.IceMeltsEnabled = true;
        CustomNpcs.SoulStoneAnimals = true;
        CustomNpcs.SoulStoneNPCs = false;
        CustomNpcs.HeadWearType = 1;
        CustomNpcs.FontType = "Default";
        CustomNpcs.FontSize = 18;
        CustomNpcs.NpcSpeachTriggersChatEvent = false;
        CustomNpcs.EnableLog = false;
        CustomNpcs.NoppesCommand = new CommandNoppes();
        CustomNpcs.VerboseDebug = false;
        MARKOV_GENERATOR = new MarkovGenerator[10];
    }
}
