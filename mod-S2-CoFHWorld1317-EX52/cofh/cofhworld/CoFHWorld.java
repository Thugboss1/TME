// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld;

import org.apache.logging.log4j.LogManager;
import net.minecraft.command.ICommand;
import cofh.cofhworld.command.CommandCoFHWorld;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLLoadCompleteEvent;
import java.io.File;
import cofh.cofhworld.init.WorldProps;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import cofh.cofhworld.init.WorldHandler;
import net.minecraftforge.common.config.Configuration;
import org.apache.logging.log4j.Logger;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "cofhworld", name = "CoFH World", version = "1.3.1", dependencies = "required-after:forge@[14.23.3.2655,15.0.0.0);", updateJSON = "https://raw.github.com/cofh/version/master/cofhworld_update.json", acceptableRemoteVersions = "*", guiFactory = "", certificateFingerprint = "8a6abf2cb9e141b866580d369ba6548732eff25f", acceptedMinecraftVersions = "[1.12.2]")
public class CoFHWorld
{
    public static final String MOD_ID = "cofhworld";
    public static final String MOD_NAME = "CoFH World";
    public static final String VERSION = "1.3.1";
    public static final String VERSION_MAX = "2.0.0";
    public static final String VERSION_GROUP = "required-after:cofhworld@[1.3.1,2.0.0);";
    public static final String UPDATE_URL = "https://raw.github.com/cofh/version/master/cofhworld_update.json";
    public static final String DEPENDENCIES = "required-after:forge@[14.23.3.2655,15.0.0.0);";
    @Mod.Instance("cofhworld")
    public static CoFHWorld instance;
    public static Logger log;
    public static Configuration config;
    
    public CoFHWorld() {
        WorldHandler.register();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        WorldProps.configDir = event.getModConfigurationDirectory();
        (CoFHWorld.config = new Configuration(new File(WorldProps.configDir, "/cofh/world/config.cfg"), "1.3.1", true)).load();
        WorldProps.preInit();
        WorldHandler.initialize();
    }
    
    @Mod.EventHandler
    public void loadComplete(final FMLLoadCompleteEvent event) {
        WorldHandler.reloadConfig(false);
        CoFHWorld.config.save();
        CoFHWorld.log.info("CoFH World: Load Complete.");
    }
    
    @Mod.EventHandler
    public void onServerStarting(final FMLServerStartingEvent event) {
        event.registerServerCommand((ICommand)new CommandCoFHWorld());
    }
    
    static {
        CoFHWorld.log = LogManager.getLogger("CoFH World");
    }
}
