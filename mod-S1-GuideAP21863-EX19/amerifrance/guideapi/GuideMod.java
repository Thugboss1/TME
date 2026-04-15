// 
// Decompiled by Procyon v0.6.0
// 

package amerifrance.guideapi;

import net.minecraft.launchwrapper.Launch;
import java.util.Iterator;
import amerifrance.guideapi.api.impl.Book;
import amerifrance.guideapi.api.IGuideBook;
import org.apache.commons.lang3.tuple.Pair;
import amerifrance.guideapi.util.AnnotationHandler;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import amerifrance.guideapi.network.PacketHandler;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import amerifrance.guideapi.api.GuideAPI;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.io.File;
import net.minecraftforge.fml.common.SidedProxy;
import amerifrance.guideapi.proxy.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "guideapi", name = "Guide-API", version = "1.12-2.1.8-63", acceptedMinecraftVersions = "[1.12]")
public class GuideMod
{
    public static final String NAME = "Guide-API";
    public static final String ID = "guideapi";
    public static final String CHANNEL = "GuideAPI";
    public static final String VERSION = "1.12-2.1.8-63";
    public static final boolean IS_DEV;
    @Mod.Instance("guideapi")
    public static GuideMod INSTANCE;
    @SidedProxy(clientSide = "amerifrance.guideapi.proxy.ClientProxy", serverSide = "amerifrance.guideapi.proxy.CommonProxy")
    public static CommonProxy PROXY;
    public static File configDir;
    public static ASMDataTable dataTable;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        (GuideMod.configDir = new File(event.getModConfigurationDirectory(), "Guide-API")).mkdirs();
        ConfigHandler.init(new File(GuideMod.configDir, "Guide-API.cfg"));
        GuideAPI.initialize();
        GuideMod.dataTable = event.getAsmData();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)this, (IGuiHandler)GuideMod.PROXY);
        PacketHandler.registerPackets();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        GuideMod.PROXY.initColors();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        ConfigHandler.handleBookConfigs();
        for (final Pair<Book, IGuideBook> guide : AnnotationHandler.BOOK_CLASSES) {
            ((IGuideBook)guide.getRight()).handlePost(GuideAPI.getStackFromBook((Book)guide.getLeft()));
        }
    }
    
    static {
        IS_DEV = Launch.blackboard.get("fml.deobfuscatedEnvironment");
    }
}
