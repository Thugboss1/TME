// 
// Decompiled by Procyon v0.6.0
// 

package com.github.mrnerdy42.keywizard;

import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import org.apache.logging.log4j.Level;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.github.mrnerdy42.keywizard.handlers.ClientEventHandler;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "keywizard", name = "Keyboard Wizard", version = "1.12.2-1.7.3", useMetadata = true, acceptedMinecraftVersions = "1.12 1.12.1 1.12.2", clientSideOnly = true)
public class KeyWizard
{
    public static final String MODID = "keywizard";
    public static final String MODNAME = "Keyboard Wizard";
    public static final String VERSION = "1.12.2-1.7.3";
    public static final Logger LOGGER;
    private static String[] conflictingMods;
    @Mod.Instance
    public static KeyWizard instance;
    private ClientEventHandler clientEventHandler;
    
    public KeyWizard() {
        this.clientEventHandler = new ClientEventHandler();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent e) {
        KeyWizard.LOGGER.log(Level.INFO, "Let's do some keyboard magic!");
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent e) {
        ClientEventHandler.register();
        MinecraftForge.EVENT_BUS.register((Object)this.clientEventHandler);
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent e) {
        boolean flag = false;
        if (KeyWizardConfig.openFromControlsGui) {
            KeyWizard.LOGGER.log(Level.WARN, "Controls gui override enabled, this may cause problems with other mods");
            for (final String id : KeyWizard.conflictingMods) {
                if (Loader.isModLoaded(id)) {
                    flag = true;
                    break;
                }
            }
            if (flag) {
                KeyWizard.LOGGER.log(Level.WARN, "Conflicting mod detected, controls gui override may not work");
            }
        }
    }
    
    static {
        LOGGER = LogManager.getLogger("keywizard");
        KeyWizard.conflictingMods = new String[] { "controlling" };
        KeyWizard.instance = new KeyWizard();
    }
}
