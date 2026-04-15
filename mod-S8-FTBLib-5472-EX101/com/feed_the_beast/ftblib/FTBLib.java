// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib;

import net.minecraft.launchwrapper.LaunchClassLoader;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.network.NetworkCheckHandler;
import net.minecraftforge.fml.relauncher.Side;
import java.util.Map;
import net.minecraftforge.fml.common.event.FMLServerStoppingEvent;
import net.minecraftforge.fml.common.event.FMLServerStartedEvent;
import com.feed_the_beast.ftblib.command.CmdAddFakePlayer;
import com.feed_the_beast.ftblib.command.team.CmdTeam;
import com.feed_the_beast.ftblib.command.CmdMySettings;
import net.minecraft.command.ICommand;
import com.feed_the_beast.ftblib.command.CmdReload;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.feed_the_beast.ftblib.lib.data.Universe;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import java.util.Locale;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.feed_the_beast.ftblib.lib.command.CommandUtils;
import net.minecraft.command.CommandException;
import com.feed_the_beast.ftblib.lib.util.SidedUtils;
import net.minecraft.util.text.ITextComponent;
import javax.annotation.Nullable;
import net.minecraft.command.ICommandSender;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.SidedProxy;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "ftblib", name = "FTB Library", version = "5.4.7.2", acceptableRemoteVersions = "*", dependencies = "required-after:forge@[14.23.5.2768,);after:jei@[4.6.0,);", acceptedMinecraftVersions = "[1.12.2]")
public class FTBLib
{
    public static final String MOD_ID = "ftblib";
    public static final String MOD_NAME = "FTB Library";
    public static final String VERSION = "5.4.7.2";
    public static final String THIS_DEP = "required-after:ftblib@[5.4.7.2,)";
    public static final Logger LOGGER;
    public static final String KEY_CATEGORY = "key.categories.ftbmods";
    @SidedProxy(serverSide = "com.feed_the_beast.ftblib.FTBLibCommon", clientSide = "com.feed_the_beast.ftblib.client.FTBLibClient")
    public static FTBLibCommon PROXY;
    @GameRegistry.ObjectHolder("ftbquests:custom_icon")
    public static Item CUSTOM_ICON_ITEM;
    
    public static ITextComponent lang(@Nullable final ICommandSender sender, final String key, final Object... args) {
        return SidedUtils.lang(sender, "ftblib", key, args);
    }
    
    public static CommandException error(@Nullable final ICommandSender sender, final String key, final Object... args) {
        return CommandUtils.error(lang(sender, key, args));
    }
    
    public static CommandException errorFeatureDisabledServer(@Nullable final ICommandSender sender) {
        return error(sender, "feature_disabled_server", new Object[0]);
    }
    
    @Mod.EventHandler
    public void onPreInit(final FMLPreInitializationEvent event) {
        Locale.setDefault(Locale.US);
        FTBLibConfig.sync();
        FTBLib.PROXY.preInit(event);
    }
    
    @Mod.EventHandler
    public void onPostInit(final FMLPostInitializationEvent event) {
        FTBLib.PROXY.postInit();
    }
    
    @Mod.EventHandler
    public void onServerAboutToStart(final FMLServerAboutToStartEvent event) {
        Universe.onServerAboutToStart(event);
    }
    
    @Mod.EventHandler
    public void onServerStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CmdReload());
        event.registerServerCommand((ICommand)new CmdMySettings());
        event.registerServerCommand((ICommand)new CmdTeam());
        if (FTBLibConfig.debugging.special_commands) {
            event.registerServerCommand((ICommand)new CmdAddFakePlayer());
        }
    }
    
    @Mod.EventHandler
    public void onServerStarted(final FMLServerStartedEvent event) {
        Universe.onServerStarted(event);
    }
    
    @Mod.EventHandler
    public void onServerStopping(final FMLServerStoppingEvent event) {
        Universe.onServerStopping(event);
    }
    
    @NetworkCheckHandler
    public boolean checkModLists(final Map<String, String> map, final Side side) {
        SidedUtils.checkModLists(side, map);
        return true;
    }
    
    static {
        LOGGER = LogManager.getLogger("FTB Library");
        final ClassLoader classLoader = FTBLib.class.getClassLoader();
        if (classLoader instanceof LaunchClassLoader) {
            ((LaunchClassLoader)classLoader).addClassLoaderExclusion("javafx.");
        }
    }
}
