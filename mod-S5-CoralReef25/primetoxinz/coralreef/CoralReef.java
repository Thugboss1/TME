// 
// Decompiled by Procyon v0.6.0
// 

package primetoxinz.coralreef;

import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.client.renderer.block.statemap.IStateMapper;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.block.BlockLiquid;
import net.minecraft.block.properties.IProperty;
import net.minecraft.client.renderer.block.statemap.StateMap;
import net.minecraftforge.common.config.ConfigManager;
import net.minecraftforge.common.config.Config;
import net.minecraftforge.fml.client.event.ConfigChangedEvent;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fml.common.IWorldGenerator;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "coralreef")
@Mod(modid = "coralreef", name = "CoralReef", version = "2.0", acceptedMinecraftVersions = "[1.12, 1.13)")
public class CoralReef
{
    public static final String MODID = "coralreef";
    public static final String NAME = "CoralReef";
    public static final String VERSION = "2.0";
    public static BlockCoral CORAL;
    public static BlockReef REEF;
    @SidedProxy(clientSide = "primetoxinz.coralreef.CoralReef$ClientProxy", serverSide = "primetoxinz.coralreef.CoralReef$CommonProxy")
    public static CommonProxy proxy;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent e) {
        GameRegistry.registerWorldGenerator((IWorldGenerator)new GeneratorReef(), 1);
    }
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> e) {
        e.getRegistry().registerAll((IForgeRegistryEntry[])new Block[] { CoralReef.CORAL, CoralReef.REEF });
    }
    
    @SubscribeEvent
    public static void registerItem(final RegistryEvent.Register<Item> e) {
        e.getRegistry().registerAll((IForgeRegistryEntry[])new Item[] { (Item)new ItemBlockMeta(CoralReef.CORAL).setRegistryName(CoralReef.CORAL.getRegistryName()), (Item)new ItemBlockMeta(CoralReef.REEF).setRegistryName(CoralReef.REEF.getRegistryName()) });
        CoralReef.proxy.registerItems();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent e) {
        OreDictionary.registerOre("dyeOrange", new ItemStack((Block)CoralReef.CORAL, 1, 0));
        OreDictionary.registerOre("dyeMagenta", new ItemStack((Block)CoralReef.CORAL, 1, 1));
        OreDictionary.registerOre("dyePink", new ItemStack((Block)CoralReef.CORAL, 1, 2));
        OreDictionary.registerOre("dyeCyan", new ItemStack((Block)CoralReef.CORAL, 1, 3));
        OreDictionary.registerOre("dyeGreen", new ItemStack((Block)CoralReef.CORAL, 1, 4));
        OreDictionary.registerOre("dyeGray", new ItemStack((Block)CoralReef.CORAL, 1, 5));
    }
    
    @SubscribeEvent
    public static void onConfigChange(final ConfigChangedEvent event) {
        if (event.getModID().equals("coralreef")) {
            ConfigManager.sync("coralreef", Config.Type.INSTANCE);
        }
    }
    
    static {
        CoralReef.CORAL = (BlockCoral)((Block)new BlockCoral().setRegistryName("coral")).func_149663_c("coral");
        CoralReef.REEF = (BlockReef)((Block)new BlockReef().setRegistryName("reef")).func_149663_c("reef");
    }
    
    @Config(modid = "coralreef")
    public static class ConfigHandler
    {
        @Config.Comment({ "Array of dimension ids in which Coral Reefs will spawn. Empty will allow all dimensions" })
        public static int[] dimensions;
        @Config.Comment({ "Light level of coral" })
        @Config.RequiresMcRestart
        public static int coralLightLevel;
        @Config.Comment({ "Array of biomes which will allow coral reefs to spawn if there is water. Empty will allow all biomes" })
        public static String[] biomes;
        @Config.Comment({ "Bubble Particles from coral" })
        public static boolean bubbles;
        public static Reef reef;
        public static Rock rock;
        
        static {
            ConfigHandler.dimensions = new int[] { 0 };
            ConfigHandler.coralLightLevel = 15;
            ConfigHandler.biomes = new String[] { "ocean", "deep ocean", "beach" };
            ConfigHandler.bubbles = true;
            ConfigHandler.reef = new Reef();
            ConfigHandler.rock = new Rock();
        }
        
        public static class Reef
        {
            @Config.RangeDouble(min = 0.0, max = 1.0)
            @Config.Comment({ "Percentage of the sparsity of the coral on a reef" })
            public double coralSparsity;
            @Config.RangeDouble(min = 0.0, max = 1.0)
            @Config.Comment({ "Percentage of the sparsity of the reef blocks" })
            public double reefSparsity;
            
            public Reef() {
                this.coralSparsity = 0.9;
                this.reefSparsity = 0.9;
            }
        }
        
        public static class Rock
        {
            @Config.Comment({ "Chance for a Dry Reef to spawn" })
            public double chance;
            
            public Rock() {
                this.chance = 0.5;
            }
        }
    }
    
    public static class CommonProxy
    {
        public void registerItems() {
        }
    }
    
    public static class ClientProxy extends CommonProxy
    {
        @Override
        public void registerItems() {
            ModelLoader.setCustomStateMapper((Block)CoralReef.CORAL, (IStateMapper)new StateMap.Builder().func_178442_a(new IProperty[] { (IProperty)BlockLiquid.field_176367_b }).func_178441_a());
            for (int i = 0; i <= 5; ++i) {
                this.registerItemModel(Item.func_150898_a((Block)CoralReef.CORAL), i, "coralreef:coral" + i, "inventory");
            }
            for (int i = 0; i <= 1; ++i) {
                this.registerItemModel(Item.func_150898_a((Block)CoralReef.REEF), i, "coralreef:reef", "types=" + i);
            }
        }
        
        public void registerItemModel(final Item item, final int meta, final String name, final String type) {
            ModelLoader.setCustomModelResourceLocation(item, meta, new ModelResourceLocation(name, type));
        }
    }
}
