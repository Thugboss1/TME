// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.lib;

import net.minecraft.command.ICommand;
import com.bloodnbonesgaming.lib.command.BNBCommand;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import com.bloodnbonesgaming.lib.util.SaveHelper;
import java.io.File;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.event.FMLServerAboutToStartEvent;
import com.bloodnbonesgaming.lib.util.StringHelper;
import com.bloodnbonesgaming.lib.util.ModManager;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import com.bloodnbonesgaming.lib.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "bnbgaminglib", name = "BNBGamingLib", version = "2.17.6", acceptableRemoteVersions = "*", dependencies = "after:bnbgamingcore", acceptedMinecraftVersions = "[1.12.2]")
public class BNBGamingLib extends BNBGamingMod
{
    @Mod.Instance("bnbgaminglib")
    public static BNBGamingLib libInstance;
    @SidedProxy(clientSide = "com.bloodnbonesgaming.lib.proxy.ClientProxy", serverSide = "com.bloodnbonesgaming.lib.proxy.ServerProxy")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void onPreInit(final FMLPreInitializationEvent e) {
        BNBGamingLib.proxy.registerEventHandlers();
    }
    
    @Mod.EventHandler
    public void onLoadComplete(final FMLLoadCompleteEvent e) {
        this.log.info(StringHelper.build("FML mod loading complete. There appear to be ", ModManager.getRegisteredMods().size(), " BNBGaming mods present."));
    }
    
    @Mod.EventHandler
    public void serverAboutToStart(final FMLServerAboutToStartEvent event) {
        SaveHelper.setServerSaveFolder(new File(FMLCommonHandler.instance().getSavesDirectory(), event.getServer().func_71270_I()));
    }
    
    @Mod.EventHandler
    public void serverStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new BNBCommand());
        BNBGamingLib.proxy.registerCommands(event);
    }
}
