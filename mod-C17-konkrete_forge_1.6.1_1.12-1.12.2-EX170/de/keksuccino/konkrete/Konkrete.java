// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete;

import org.apache.logging.log4j.LogManager;
import de.keksuccino.konkrete.localization.Locals;
import net.minecraft.util.ResourceLocation;
import java.io.File;
import de.keksuccino.konkrete.input.MouseInput;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import de.keksuccino.konkrete.gui.content.AdvancedButtonHandler;
import de.keksuccino.konkrete.sound.SoundHandler;
import de.keksuccino.konkrete.input.KeyboardHandler;
import de.keksuccino.konkrete.gui.screens.popup.PopupHandler;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "konkrete", acceptedMinecraftVersions = "[1.12,1.12.2]")
public class Konkrete
{
    public static final String VERSION = "1.6.1";
    public static Logger LOGGER;
    public static boolean isOptifineLoaded;
    
    public Konkrete() {
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            PopupHandler.init();
            KeyboardHandler.init();
            SoundHandler.init();
            AdvancedButtonHandler.init();
            try {
                Class.forName("optifine.Installer");
                Konkrete.isOptifineLoaded = true;
                Konkrete.LOGGER.info("[KONKRETE] Optifine detected! ###############################");
            }
            catch (final ClassNotFoundException ex) {}
        }
        Konkrete.LOGGER.info("[KONKRETE] Successfully initialized!");
        Konkrete.LOGGER.info("[KONKRETE] Server-side libs ready to use!");
    }
    
    @Mod.EventHandler
    private void onClientSetup(final FMLPostInitializationEvent e) {
        if (FMLCommonHandler.instance().getSide() == Side.CLIENT) {
            MouseInput.init();
            initLocals();
            Konkrete.LOGGER.info("[KONKRETE] Client-side libs ready to use!");
            PostLoadingHandler.runPostLoadingEvents();
        }
    }
    
    private static void initLocals() {
        final File f = new File("config/konkrete/locals");
        if (!f.exists()) {
            f.mkdirs();
        }
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", "konkretelocals/en_us.local"), "en_us", f.getPath());
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", "konkretelocals/de_de.local"), "de_de", f.getPath());
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", "konkretelocals/pl_pl.local"), "pl_pl", f.getPath());
        Locals.copyLocalsFileToDir(new ResourceLocation("keksuccino", "konkretelocals/pt_br.local"), "pt_br", f.getPath());
        Locals.getLocalsFromDir(f.getPath());
    }
    
    public static void addPostLoadingEvent(final String modid, final Runnable event) {
        PostLoadingHandler.addEvent(modid, event);
    }
    
    static {
        Konkrete.LOGGER = LogManager.getLogger();
        Konkrete.isOptifineLoaded = false;
    }
}
