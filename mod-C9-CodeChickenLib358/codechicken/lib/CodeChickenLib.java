// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib;

import net.minecraftforge.fml.relauncher.FMLInjectionData;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Blocks;
import codechicken.lib.colour.EnumColour;
import net.minecraftforge.fml.common.event.FMLServerStartingEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import codechicken.lib.annotation.ProxyInjector;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import codechicken.lib.reflect.ObfMapping;
import net.minecraftforge.fml.common.SidedProxy;
import codechicken.lib.internal.proxy.Proxy;
import codechicken.lib.configuration.ConfigFile;
import java.io.File;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "codechickenlib", name = "CodeChicken Lib", dependencies = "required-after:forge@[14.23.4.2718,)", acceptedMinecraftVersions = "[1.12]", certificateFingerprint = "f1850c39b2516232a2108a7bd84d1cb5df93b261", updateJSON = "hhttp://chickenbones.net/Files/notification/version.php?query=forge&version=1.12&file=CodeChickenLib")
public class CodeChickenLib
{
    public static final String MOD_ID = "codechickenlib";
    public static final String MOD_NAME = "CodeChicken Lib";
    public static final String MOD_VERSION = "3.2.3";
    public static final String MOD_VERSION_DEP = "required-after:codechickenlib@[3.2.3,);";
    public static final String MC_VERSION = "1.12";
    public static final String MC_VERSION_DEP = "[1.12]";
    static final String UPDATE_URL = "hhttp://chickenbones.net/Files/notification/version.php?query=forge&version=1.12&file=CodeChickenLib";
    public static final File MINECRAFT_DIR;
    public static ConfigFile config;
    @SidedProxy(clientSide = "codechicken.lib.internal.proxy.ProxyClient", serverSide = "codechicken.lib.internal.proxy.Proxy")
    public static Proxy proxy;
    
    public CodeChickenLib() {
        ObfMapping.init();
    }
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        ProxyInjector.runInjector(event.getAsmData());
        CodeChickenLib.config = new ConfigFile(event.getSuggestedConfigurationFile());
        CodeChickenLib.proxy.loadConfig();
        CodeChickenLib.proxy.preInit();
        initOreDict();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        CodeChickenLib.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        CodeChickenLib.proxy.postInit();
    }
    
    @Mod.EventHandler
    public void onServerStartingEvent(final FMLServerStartingEvent event) {
        CodeChickenLib.proxy.serverStarting(event);
    }
    
    private static void initOreDict() {
        for (final EnumColour c : EnumColour.values()) {
            OreDictionary.registerOre(c.getWoolOreName(), new ItemStack(Blocks.field_150325_L, 1, c.getWoolMeta()));
        }
    }
    
    static {
        MINECRAFT_DIR = (File)FMLInjectionData.data()[6];
    }
}
