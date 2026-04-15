// 
// Decompiled by Procyon v0.6.0
// 

package workbench.botanianeedsit;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.fml.common.Mod;

@net.minecraftforge.common.config.Config(modid = "botanianeedsit")
@Mod.EventBusSubscriber
public class Config
{
    @net.minecraftforge.common.config.Config.RequiresMcRestart
    @net.minecraftforge.common.config.Config.LangKey("config.allowCapacitors.name")
    @net.minecraftforge.common.config.Config.Comment({ "Allow you to craft Manacapacitors" })
    public static boolean allowCapacitors;
    @net.minecraftforge.common.config.Config.RequiresMcRestart
    @net.minecraftforge.common.config.Config.LangKey("config.manasteelManaCapacitorVolume.name")
    @net.minecraftforge.common.config.Config.RangeInt(min = 0, max = 1000000)
    public static int manasteelManaCapacitorVolume;
    @net.minecraftforge.common.config.Config.RequiresMcRestart
    @net.minecraftforge.common.config.Config.LangKey("config.elementiumManaCapacitorVolume.name")
    @net.minecraftforge.common.config.Config.RangeInt(min = 0, max = 1000000)
    public static int elementiumManaCapacitorVolume;
    @net.minecraftforge.common.config.Config.RequiresMcRestart
    @net.minecraftforge.common.config.Config.LangKey("config.terrasteelManacapacitorVolume.name")
    @net.minecraftforge.common.config.Config.RangeInt(min = 0, max = 1000000)
    public static int terrasteelManacapacitorVolume;
    
    @SubscribeEvent
    public static void onConfigChanged(final ConfigChangedEvent event) {
        ConfigManager.sync("botanianeedsit", net.minecraftforge.common.config.Config.Type.INSTANCE);
    }
    
    static {
        Config.allowCapacitors = true;
        Config.manasteelManaCapacitorVolume = 1000;
        Config.elementiumManaCapacitorVolume = 10000;
        Config.terrasteelManacapacitorVolume = 100000;
    }
}
