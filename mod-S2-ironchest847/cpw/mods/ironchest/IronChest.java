// 
// Decompiled by Procyon v0.6.0
// 

package cpw.mods.ironchest;

import net.minecraftforge.common.util.CompoundDataFixer;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityObsidianShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityCopperShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntitySilverShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityCrystalShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityDiamondShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityGoldShulkerBox;
import cpw.mods.ironchest.common.tileentity.shulker.TileEntityIronShulkerBox;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityDirtChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityObsidianChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityCopperChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntitySilverChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityCrystalChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityDiamondChest;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityGoldChest;
import net.minecraft.util.datafix.DataFixer;
import cpw.mods.ironchest.common.tileentity.chest.TileEntityIronChest;
import net.minecraftforge.fml.common.FMLCommonHandler;
import cpw.mods.ironchest.common.lib.BlockLists;
import cpw.mods.ironchest.common.network.MessageCrystalShulkerSync;
import net.minecraftforge.fml.relauncher.Side;
import cpw.mods.ironchest.common.network.MessageCrystalChestSync;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.util.Properties;
import cpw.mods.ironchest.common.util.MissingMappingsHandler;
import cpw.mods.ironchest.common.util.OcelotsSitOnChestsHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import cpw.mods.ironchest.common.config.Config;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.network.simpleimpl.SimpleNetworkWrapper;
import net.minecraftforge.fml.common.SidedProxy;
import cpw.mods.ironchest.common.CommonProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "ironchest", name = "Iron Chests", dependencies = "required-after:forge@[14.21.0.2359,)", acceptedMinecraftVersions = "[1.12, 1.13)")
public class IronChest
{
    public static final String MOD_ID = "ironchest";
    @Mod.Instance("ironchest")
    public static IronChest instance;
    @SidedProxy(clientSide = "cpw.mods.ironchest.client.ClientProxy", serverSide = "cpw.mods.ironchest.common.CommonProxy")
    public static CommonProxy proxy;
    public static final SimpleNetworkWrapper packetHandler;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        final Properties properties = event.getVersionProperties();
        if (properties != null) {
            final String major = properties.getProperty("IronChest.build.major.number");
            final String minor = properties.getProperty("IronChest.build.minor.number");
            final String rev = properties.getProperty("IronChest.build.revision.number");
            final String build = properties.getProperty("IronChest.build.number");
            event.getModMetadata().version = String.format("%s.%s.%s build %s", major, minor, rev, build);
        }
        Config.load(event);
        IronChest.proxy.preInit();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)IronChest.instance, (IGuiHandler)IronChest.proxy);
        MinecraftForge.EVENT_BUS.register((Object)new OcelotsSitOnChestsHandler());
        MinecraftForge.EVENT_BUS.register((Object)new MissingMappingsHandler());
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        int messageId = 0;
        IronChest.packetHandler.registerMessage((Class)MessageCrystalChestSync.Handler.class, (Class)MessageCrystalChestSync.class, messageId++, Side.CLIENT);
        IronChest.packetHandler.registerMessage((Class)MessageCrystalShulkerSync.Handler.class, (Class)MessageCrystalShulkerSync.class, messageId++, Side.CLIENT);
        BlockLists.createShulkerItemList();
        this.registerDataFixes();
    }
    
    public void registerDataFixes() {
        final CompoundDataFixer dataFixer = FMLCommonHandler.instance().getDataFixer();
        TileEntityIronChest.registerFixesChest((DataFixer)dataFixer);
        TileEntityGoldChest.registerFixesChest((DataFixer)dataFixer);
        TileEntityDiamondChest.registerFixesChest((DataFixer)dataFixer);
        TileEntityCrystalChest.registerFixesChest((DataFixer)dataFixer);
        TileEntitySilverChest.registerFixesChest((DataFixer)dataFixer);
        TileEntityCopperChest.registerFixesChest((DataFixer)dataFixer);
        TileEntityObsidianChest.registerFixesChest((DataFixer)dataFixer);
        TileEntityDirtChest.registerFixesChest((DataFixer)dataFixer);
        TileEntityIronShulkerBox.registerFixesShulkerBox((DataFixer)dataFixer);
        TileEntityGoldShulkerBox.registerFixesShulkerBox((DataFixer)dataFixer);
        TileEntityDiamondShulkerBox.registerFixesShulkerBox((DataFixer)dataFixer);
        TileEntityCrystalShulkerBox.registerFixesShulkerBox((DataFixer)dataFixer);
        TileEntitySilverShulkerBox.registerFixesShulkerBox((DataFixer)dataFixer);
        TileEntityCopperShulkerBox.registerFixesShulkerBox((DataFixer)dataFixer);
        TileEntityObsidianShulkerBox.registerFixesShulkerBox((DataFixer)dataFixer);
    }
    
    static {
        packetHandler = NetworkRegistry.INSTANCE.newSimpleChannel("ironchest");
    }
}
