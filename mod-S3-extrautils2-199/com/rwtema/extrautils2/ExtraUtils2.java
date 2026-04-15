// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2;

import java.net.URL;
import com.rwtema.extrautils2.utils.errors.LegalException;
import com.rwtema.extrautils2.compatibility.MyCreativeTabs;
import com.rwtema.extrautils2.asm.CoreXU2;
import com.rwtema.extrautils2.utils.LogHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.fml.common.event.FMLInterModComms;
import com.rwtema.extrautils2.backend.save.SaveManager;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import com.rwtema.extrautils2.potion.PotionsHelper;
import com.rwtema.extrautils2.commands.CommandDebug;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.rwtema.extrautils2.power.PowerManager;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraft.command.ICommand;
import com.rwtema.extrautils2.commands.CommandPowerSharing;
import net.minecraftforge.client.ClientCommandHandler;
import com.rwtema.extrautils2.interblock.FlatTransferNodeHandler;
import com.rwtema.extrautils2.gui.ContainerPlayerAlliances;
import java.util.Iterator;
import net.minecraft.client.renderer.color.ItemColors;
import net.minecraft.client.renderer.color.BlockColors;
import com.rwtema.extrautils2.backend.IRegisterItemColors;
import com.google.common.collect.Iterables;
import com.rwtema.extrautils2.backend.XUBlock;
import com.rwtema.extrautils2.backend.XUItemBlock;
import com.rwtema.extrautils2.backend.XUItem;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.rwtema.extrautils2.book.BookHandler;
import com.rwtema.extrautils2.backend.ClientRunnable;
import com.rwtema.extrautils2.banner.Banner;
import com.rwtema.extrautils2.utils.helpers.OreDicHelper;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import com.rwtema.extrautils2.worldgen.SingleChunkWorldGenManager;
import com.rwtema.extrautils2.chunkloading.XUChunkLoaderManager;
import com.rwtema.extrautils2.power.Freq;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.entity.player.EntityPlayer;
import com.rwtema.extrautils2.keyhandler.KeyAlt;
import com.rwtema.extrautils2.backend.entries.EntryHandler;
import com.rwtema.extrautils2.entity.XUEntityManager;
import com.rwtema.extrautils2.backend.entries.XU2EntriesDev;
import com.rwtema.extrautils2.compatibility.CompatHelper112;
import com.rwtema.extrautils2.backend.entries.XU2Entries;
import com.rwtema.extrautils2.backend.model.ModelHandler;
import net.minecraftforge.fml.common.network.IGuiHandler;
import com.rwtema.extrautils2.gui.backend.GuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.rwtema.extrautils2.network.NetworkHandler;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraftforge.common.config.Configuration;
import java.util.Random;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "extrautils2", version = "1.0", dependencies = "after:tconstruct", acceptedMinecraftVersions = "[1.12,1.12.1]")
public class ExtraUtils2
{
    public static final String MODID = "extrautils2";
    public static final String RESOURCE_FOLDER = "extrautils2";
    public static final String VERSION = "1.0";
    public static final boolean deobf;
    public static final boolean deobf_folder;
    public static final Random RANDOM;
    public static Configuration config;
    public static CreativeTabs creativeTabExtraUtils;
    @SidedProxy(clientSide = "com.rwtema.extrautils2.XUProxyClient", serverSide = "com.rwtema.extrautils2.XUProxyServer")
    public static XUProxy proxy;
    @Mod.Instance("extrautils2")
    public static ExtraUtils2 instance;
    public static String version;
    public static RuntimeException toThrow;
    public static boolean allowNonCreativeHarvest;
    public static boolean allowNonCreativeConfig;
    public static boolean allowCreativeBlocksToBeBroken;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        this.checkThrow();
        ExtraUtils2.version = event.getModMetadata().version;
        NetworkHandler.init(event.getAsmData());
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)new GuiHandler());
        ModelHandler.init();
        ExtraUtils2.config = new Configuration(event.getSuggestedConfigurationFile());
        ExtraUtils2.allowNonCreativeHarvest = ExtraUtils2.config.getBoolean("gameplay", "Creative Blocks: Breakable", false, "Allow Non-Creative players to break/harvest creative blocks.");
        ExtraUtils2.allowNonCreativeConfig = ExtraUtils2.config.getBoolean("gameplay", "Creative Blocks: Configurable", false, "Allow Non-Creative players to configure creative blocks.");
        ExtraUtils2.allowCreativeBlocksToBeBroken = ExtraUtils2.config.getBoolean("allowCreativeBlocksToBeBroken", "gameplay", true, "Allow players to break/harvest creative blocks.");
        XU2Entries.init();
        CompatHelper112.loadVersionSpecificEntries();
        if (ExtraUtils2.deobf_folder) {
            ((Runnable)XU2EntriesDev::init).run();
        }
        XUEntityManager.init();
        EntryHandler.loadModEntries(event.getAsmData());
        EntryHandler.loadConfig(ExtraUtils2.config);
        KeyAlt.isAltSneaking(null);
        EntryHandler.preInit();
        ExtraUtils2.proxy.registerHandlers();
        ExtraUtils2.proxy.registerClientCommand();
        MinecraftForge.EVENT_BUS.register((Object)Freq.INSTANCE);
        XUChunkLoaderManager.init();
        GameRegistry.registerWorldGenerator((IWorldGenerator)SingleChunkWorldGenManager.INSTANCE, 0);
        this.checkThrow();
    }
    
    public <R> R test() {
        return null;
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        this.checkThrow();
        OreDicHelper.extendVanillaOre("bricksStone", Blocks.field_150417_aV);
        OreDicHelper.extendVanillaOre("endstone", Blocks.field_150377_bs);
        OreDicHelper.extendVanillaOre("obsidian", Blocks.field_150343_Z);
        Banner.init();
        EntryHandler.init();
        ExtraUtils2.proxy.run(new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                BookHandler.init();
            }
        });
        this.checkThrow();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        this.checkThrow();
        EntryHandler.postInit();
        ExtraUtils2.proxy.run(new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                final Minecraft minecraft = Minecraft.func_71410_x();
                final BlockColors blockColors = minecraft.func_184125_al();
                final ItemColors itemColors = minecraft.getItemColors();
                for (final IRegisterItemColors iRegisterItemColors : Iterables.concat((Iterable)XUItem.items, (Iterable)XUItemBlock.itemBlocks, (Iterable)XUBlock.blocks)) {
                    iRegisterItemColors.addItemColors(itemColors, blockColors);
                }
            }
        });
        ContainerPlayerAlliances.init();
        FlatTransferNodeHandler.INSTANCE.init();
        ExtraUtils2.proxy.run(new ClientRunnable() {
            @SideOnly(Side.CLIENT)
            @Override
            public void run() {
                ClientCommandHandler.instance.func_71560_a((ICommand)new CommandPowerSharing());
            }
        });
        this.checkThrow();
    }
    
    @Mod.EventHandler
    public void complete(final FMLLoadCompleteEvent event) {
        this.checkThrow();
        if (ExtraUtils2.config.hasChanged()) {
            ExtraUtils2.config.save();
        }
    }
    
    @Mod.EventHandler
    public void serverAboutToStart(final FMLServerAboutToStartEvent event) {
        PowerManager.init();
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandDebug());
        PotionsHelper.serverStart();
    }
    
    @Mod.EventHandler
    public void serverStarted(final FMLServerStartedEvent event) {
        SaveManager.init();
    }
    
    @Mod.EventHandler
    public void getIMC(final FMLInterModComms.IMCEvent event) {
        for (final FMLInterModComms.IMCMessage message : event.getMessages()) {
            IMCHandler.handle(message);
        }
    }
    
    public void checkThrow() {
        if (ExtraUtils2.toThrow != null) {
            throw ExtraUtils2.toThrow;
        }
    }
    
    static {
        RANDOM = new Random();
        ExtraUtils2.toThrow = null;
        ExtraUtils2.allowNonCreativeHarvest = false;
        ExtraUtils2.allowNonCreativeConfig = false;
        boolean d;
        try {
            World.class.getMethod("getBlockState", BlockPos.class);
            d = true;
            LogHelper.info("Dev Environment detected. Releasing hounds...", new Object[0]);
        }
        catch (final NoSuchMethodException | SecurityException e) {
            d = false;
        }
        deobf = d;
        if (ExtraUtils2.deobf) {
            final URL resource = ExtraUtils2.class.getClassLoader().getResource(ExtraUtils2.class.getName().replace('.', '/').concat(".class"));
            deobf_folder = (resource != null && "file".equals(resource.getProtocol()));
        }
        else {
            deobf_folder = false;
        }
        if (ExtraUtils2.deobf_folder && !CoreXU2.loaded) {
            String message = "ExtraUtilities2 Dev CoreMod Failed To Load";
            message = message + ": Add to VM Options:  \"-Dfml.coreMods.load=" + CoreXU2.class.getName() + "\"";
        }
        ExtraUtils2.creativeTabExtraUtils = new MyCreativeTabs();
        if (System.getProperty("os.name").equals("GovtOS")) {
            throw new LegalException(LegalException.LawLevel.CONSTITUTIONAL, "Unconstitutional search method detected. Taking ethical stand.");
        }
        ExtraUtils2.allowCreativeBlocksToBeBroken = false;
    }
}
