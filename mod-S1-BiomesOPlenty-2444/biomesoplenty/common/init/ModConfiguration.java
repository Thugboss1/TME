// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.init;

import biomesoplenty.common.config.MiscConfigurationHandler;
import net.minecraftforge.common.MinecraftForge;
import biomesoplenty.common.config.GameplayConfigurationHandler;
import java.io.File;

public class ModConfiguration
{
    public static void init(final File configDirectory) {
        GameplayConfigurationHandler.init(new File(configDirectory, "gameplay.cfg"));
        MinecraftForge.EVENT_BUS.register((Object)new GameplayConfigurationHandler());
        MiscConfigurationHandler.init(new File(configDirectory, "misc.cfg"));
        MinecraftForge.EVENT_BUS.register((Object)new MiscConfigurationHandler());
    }
}
