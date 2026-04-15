// 
// Decompiled by Procyon v0.6.0
// 

package knightminer.ceramics;

import knightminer.ceramics.items.ItemBlockChannel;
import net.minecraft.item.ItemCloth;
import knightminer.ceramics.items.ItemBlockBarrel;
import knightminer.ceramics.blocks.BlockEnumSlabBase;
import knightminer.ceramics.items.ItemBlockEnumSlab;
import knightminer.ceramics.items.ItemBlockEnum;
import knightminer.ceramics.items.ItemArmorClayRaw;
import knightminer.ceramics.items.ItemArmorClay;
import net.minecraft.inventory.EntityEquipmentSlot;
import knightminer.ceramics.items.ItemClayShears;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import knightminer.ceramics.tileentity.TileChannel;
import knightminer.ceramics.blocks.BlockChannel;
import knightminer.ceramics.tileentity.TileFaucet;
import knightminer.ceramics.blocks.BlockFaucet;
import knightminer.ceramics.tileentity.TileBarrelExtension;
import knightminer.ceramics.tileentity.TileBarrel;
import knightminer.ceramics.blocks.BlockClayBucket;
import knightminer.ceramics.blocks.BlockBarrelPorcelain;
import knightminer.ceramics.blocks.BlockBarrelStained;
import knightminer.ceramics.blocks.BlockBarrel;
import knightminer.ceramics.blocks.BlockBarrelUnfired;
import net.minecraftforge.event.RegistryEvent;
import net.minecraftforge.fluids.FluidRegistry;
import org.apache.logging.log4j.LogManager;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.item.ItemBlock;
import knightminer.ceramics.blocks.BlockStairsEnum;
import net.minecraft.util.IStringSerializable;
import knightminer.ceramics.blocks.BlockEnumBase;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import knightminer.ceramics.plugin.tconstruct.TConstructPlugin;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import java.util.Iterator;
import knightminer.ceramics.plugin.bwm.BetterWithModsPlugin;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.block.BlockStoneSlab;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.init.Blocks;
import knightminer.ceramics.items.ItemClayUnfired;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.common.util.ModFixs;
import net.minecraft.util.datafix.IFixableData;
import net.minecraft.util.datafix.IFixType;
import knightminer.ceramics.legacy.TileEntityRenamer;
import net.minecraft.util.datafix.FixTypes;
import net.minecraftforge.fml.common.FMLCommonHandler;
import knightminer.ceramics.network.CeramicsNetwork;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraftforge.common.util.EnumHelper;
import net.minecraft.init.SoundEvents;
import knightminer.ceramics.library.Util;
import knightminer.ceramics.library.Config;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraft.item.ItemArmor;
import knightminer.ceramics.items.ItemClayBucket;
import net.minecraft.item.Item;
import knightminer.ceramics.blocks.BlockClayRainbow;
import knightminer.ceramics.blocks.BlockStained;
import knightminer.ceramics.blocks.BlockClayWall;
import knightminer.ceramics.blocks.BlockClaySlab;
import knightminer.ceramics.blocks.BlockClayHard;
import knightminer.ceramics.blocks.BlockClaySoft;
import net.minecraft.block.Block;
import org.apache.logging.log4j.Logger;
import knightminer.ceramics.library.CreativeTab;
import net.minecraftforge.fml.common.SidedProxy;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "ceramics", version = "1.12-1.3.7", name = "Ceramics", dependencies = "required-after:forge@[14.21.1.2394,);after:tconstruct", acceptedMinecraftVersions = "[1.12]")
public class Ceramics
{
    public static final String name = "Ceramics";
    public static final String modID = "ceramics";
    public static final String version = "1.12-1.3.7";
    @SidedProxy(clientSide = "knightminer.ceramics.ClientProxy", serverSide = "knightminer.ceramics.CommonProxy")
    public static CommonProxy proxy;
    public static CreativeTab tab;
    public static final Logger log;
    public static Block clayBarrel;
    public static Block porcelainBarrel;
    public static Block porcelainBarrelExtension;
    public static Block clayBarrelStained;
    public static Block clayBarrelStainedExtension;
    public static Block faucet;
    public static Block channel;
    public static Block clayBarrelUnfired;
    public static BlockClaySoft claySoft;
    public static Block clayBucketBlock;
    public static BlockClayHard clayHard;
    public static BlockClaySlab claySlab;
    public static BlockClayWall clayWall;
    public static BlockStained porcelain;
    public static BlockClayRainbow rainbowClay;
    public static Block stairsPorcelainBricks;
    public static Block stairsDarkBricks;
    public static Block stairsGoldenBricks;
    public static Block stairsMarineBricks;
    public static Block stairsDragonBricks;
    public static Block stairsLavaBricks;
    public static Block stairsRainbowBricks;
    public static Block stairsMonochromeBricks;
    public static Item clayUnfired;
    public static ItemClayBucket clayBucket;
    public static Item clayShears;
    public static ItemArmor.ArmorMaterial clayArmor;
    public static Item clayHelmet;
    public static Item clayChestplate;
    public static Item clayLeggings;
    public static Item clayBoots;
    public static ItemArmor.ArmorMaterial clayArmorRaw;
    public static Item clayHelmetRaw;
    public static Item clayChestplateRaw;
    public static Item clayLeggingsRaw;
    public static Item clayBootsRaw;
    
    @Mod.EventHandler
    public void preInit(final FMLPreInitializationEvent event) {
        Config.load(event);
        Ceramics.clayArmor = EnumHelper.addArmorMaterial(Util.prefix("clay"), "cermamics:clay", 4, new int[] { 1, 2, 3, 1 }, 7, SoundEvents.field_187719_p, 0.0f);
        Ceramics.clayArmor.repairMaterial = new ItemStack(Items.field_151118_aC);
        Ceramics.clayArmorRaw = EnumHelper.addArmorMaterial(Util.prefix("clay_raw"), "cermamics:clay_raw", 1, new int[] { 1, 1, 1, 1 }, 0, SoundEvents.field_187587_bZ, 0.0f);
        Ceramics.clayArmor.repairMaterial = new ItemStack(Items.field_151119_aD);
        CeramicsNetwork.registerPackets();
        Ceramics.proxy.preInit();
        final ModFixs fixer = FMLCommonHandler.instance().getDataFixer().init("ceramics", 1);
        fixer.registerFix((IFixType)FixTypes.BLOCK_ENTITY, (IFixableData)new TileEntityRenamer());
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        oredict(Ceramics.clayUnfired, ItemClayUnfired.UnfiredType.CLAY_PLATE_RAW.getMeta(), "plateClayRaw");
        oredict(Ceramics.clayUnfired, ItemClayUnfired.UnfiredType.CLAY_PLATE.getMeta(), "plateClay", "plateBrick");
        if (Config.fancyBricksEnabled) {
            GameRegistry.addSmelting(Blocks.field_150336_V, new ItemStack((Block)Ceramics.clayHard, 1, BlockClayHard.ClayTypeHard.DARK_BRICKS.getMeta()), 0.1f);
            GameRegistry.addSmelting(new ItemStack((Block)Blocks.field_150333_U, 1, BlockStoneSlab.EnumType.BRICK.func_176624_a()), new ItemStack((Block)Ceramics.claySlab, 1, BlockClayHard.ClayTypeHard.DARK_BRICKS.getMeta()), 0.1f);
            GameRegistry.addSmelting(new ItemStack((Block)Ceramics.clayWall, 1, BlockClayWall.ClayWallType.BRICKS.getMeta()), new ItemStack((Block)Ceramics.clayWall, 1, BlockClayWall.ClayWallType.DARK_BRICKS.getMeta()), 0.1f);
            GameRegistry.addSmelting(Blocks.field_150389_bf, new ItemStack(Ceramics.stairsDarkBricks), 0.1f);
        }
        if (Config.porcelainEnabled) {
            oredict(Ceramics.clayUnfired, ItemClayUnfired.UnfiredType.PORCELAIN.getMeta(), "clayPorcelain");
            GameRegistry.addSmelting(new ItemStack((Block)Ceramics.claySoft, 1, BlockClaySoft.ClayTypeSoft.PORCELAIN.getMeta()), new ItemStack((Block)Ceramics.porcelain, 1, EnumDyeColor.WHITE.func_176765_a()), 0.1f);
            if (Config.porcelainOredictSmelting) {
                for (final ItemStack porcelain : OreDictionary.getOres("clayPorcelain")) {
                    GameRegistry.addSmelting(porcelain, new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.PORCELAIN_BRICK.getMeta()), 0.1f);
                }
                MinecraftForge.EVENT_BUS.register((Object)FurnaceOredictRecipeHandler.class);
            }
            else {
                GameRegistry.addSmelting(new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.PORCELAIN.getMeta()), new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.PORCELAIN_BRICK.getMeta()), 0.1f);
            }
        }
        if (Config.bucketEnabled) {
            final ItemStack unfiredBucket = Config.placeClayBucket ? new ItemStack(Ceramics.clayBucketBlock) : new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.BUCKET.getMeta());
            GameRegistry.addSmelting(unfiredBucket, new ItemStack((Item)Ceramics.clayBucket), 0.5f);
        }
        if (Config.shearsEnabled) {
            GameRegistry.addSmelting(new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.SHEARS.getMeta()), new ItemStack(Ceramics.clayShears), 0.5f);
        }
        if (Config.armorEnabled) {
            GameRegistry.addSmelting(new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.CLAY_PLATE_RAW.getMeta()), new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.CLAY_PLATE.getMeta()), 0.5f);
        }
        if (Config.barrelEnabled) {
            GameRegistry.addSmelting(new ItemStack(Ceramics.clayBarrelUnfired, 1, 0), new ItemStack(Ceramics.clayBarrel, 1, 0), 0.5f);
            GameRegistry.addSmelting(new ItemStack(Ceramics.clayBarrelUnfired, 1, 1), new ItemStack(Ceramics.clayBarrel, 1, 1), 0.5f);
            if (Config.porcelainEnabled) {
                GameRegistry.addSmelting(new ItemStack(Ceramics.clayBarrelUnfired, 1, 2), new ItemStack(Ceramics.porcelainBarrel, 1, 0), 0.5f);
                GameRegistry.addSmelting(new ItemStack(Ceramics.clayBarrelUnfired, 1, 3), new ItemStack(Ceramics.porcelainBarrelExtension, 1, 0), 0.5f);
            }
        }
        if (Config.faucetEnabled) {
            GameRegistry.addSmelting(new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.FAUCET.getMeta()), new ItemStack(Ceramics.faucet, 1), 0.5f);
            GameRegistry.addSmelting(new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.CHANNEL.getMeta()), new ItemStack(Ceramics.channel, 1), 0.5f);
        }
        if (Loader.isModLoaded("betterwithmods")) {
            BetterWithModsPlugin.init();
        }
        Ceramics.proxy.init();
    }
    
    @Mod.EventHandler
    public void postInit(final FMLPostInitializationEvent event) {
        if (Config.bucketEnabled) {
            MinecraftForge.EVENT_BUS.register((Object)Ceramics.clayBucket);
        }
        if (Config.shearsEnabled) {
            MinecraftForge.EVENT_BUS.register((Object)Ceramics.clayShears);
        }
        if (Loader.isModLoaded("tconstruct")) {
            TConstructPlugin.postInit();
        }
    }
    
    public static <T extends Block> T registerBlock(final IForgeRegistry<Block> registry, final T block, final String name) {
        block.func_149663_c(Util.prefix(name));
        block.setRegistryName(Util.getResource(name));
        registry.register((IForgeRegistryEntry)block);
        return block;
    }
    
    protected static <E extends Enum<E> & BlockEnumBase.IEnumMeta & IStringSerializable> BlockStairsEnum<E> registerStairsFrom(final IForgeRegistry<Block> registry, final BlockEnumBase<E> block, final E value, final String name) {
        return registerBlock(registry, new BlockStairsEnum<E>((B)block, value), name);
    }
    
    public static ItemBlock registerItemBlock(final IForgeRegistry<Item> registry, final Block block) {
        return registerItemBlock(registry, new ItemBlock(block));
    }
    
    public static <T extends ItemBlock> T registerItemBlock(final IForgeRegistry<Item> registry, final T item) {
        final Block block = item.func_179223_d();
        item.func_77655_b(block.func_149739_a());
        item.setRegistryName(block.getRegistryName());
        registry.register((IForgeRegistryEntry)item);
        return item;
    }
    
    public static <T extends Item> T registerItem(final IForgeRegistry<Item> registry, final T block, final String name) {
        block.func_77655_b(Util.prefix(name));
        block.setRegistryName(Util.getResource(name));
        registry.register((IForgeRegistryEntry)block);
        return block;
    }
    
    protected static void registerTE(final Class<? extends TileEntity> teClazz, final String name) {
        GameRegistry.registerTileEntity((Class)teClazz, Util.resource(name));
    }
    
    public static void oredict(final Item item, final String... name) {
        oredict(item, 32767, name);
    }
    
    public static void oredict(final Block block, final String... name) {
        oredict(block, 32767, name);
    }
    
    public static void oredict(final Item item, final int meta, final String... name) {
        oredict(new ItemStack(item, 1, meta), name);
    }
    
    public static void oredict(final Block block, final int meta, final String... name) {
        oredict(new ItemStack(block, 1, meta), name);
    }
    
    public static void oredict(final ItemStack stack, final String... names) {
        if (stack != null && stack.func_77973_b() != null) {
            for (final String name : names) {
                OreDictionary.registerOre(name, stack);
            }
        }
    }
    
    static {
        Ceramics.tab = new CreativeTab("ceramics", new ItemStack(Items.field_151118_aC));
        log = LogManager.getLogger("ceramics");
        FluidRegistry.enableUniversalBucket();
    }
    
    @Mod.EventBusSubscriber(modid = "ceramics")
    public static class Registration
    {
        @SubscribeEvent
        public static void registerBlocks(final RegistryEvent.Register<Block> event) {
            final IForgeRegistry<Block> r = (IForgeRegistry<Block>)event.getRegistry();
            Ceramics.clayHard = Ceramics.registerBlock(r, new BlockClayHard(), "clay_hard");
            Ceramics.claySoft = Ceramics.registerBlock(r, new BlockClaySoft(), "clay_soft");
            Ceramics.claySlab = Ceramics.registerBlock(r, new BlockClaySlab(), "clay_slab");
            Ceramics.clayWall = Ceramics.registerBlock(r, new BlockClayWall(), "clay_wall");
            Ceramics.porcelain = Ceramics.registerBlock(r, new BlockStained(), "porcelain");
            Ceramics.stairsPorcelainBricks = (Block)Ceramics.registerStairsFrom(r, Ceramics.clayHard, BlockClayHard.ClayTypeHard.PORCELAIN_BRICKS, "porcelain_bricks_stairs");
            Ceramics.rainbowClay = Ceramics.registerBlock(r, new BlockClayRainbow(), "rainbow_clay");
            Ceramics.stairsRainbowBricks = (Block)Ceramics.registerStairsFrom(r, Ceramics.clayHard, BlockClayHard.ClayTypeHard.RAINBOW_BRICKS, "rainbow_bricks_stairs");
            Ceramics.stairsDarkBricks = (Block)Ceramics.registerStairsFrom(r, Ceramics.clayHard, BlockClayHard.ClayTypeHard.DARK_BRICKS, "dark_bricks_stairs");
            Ceramics.stairsGoldenBricks = (Block)Ceramics.registerStairsFrom(r, Ceramics.clayHard, BlockClayHard.ClayTypeHard.GOLDEN_BRICKS, "golden_bricks_stairs");
            Ceramics.stairsMarineBricks = (Block)Ceramics.registerStairsFrom(r, Ceramics.clayHard, BlockClayHard.ClayTypeHard.MARINE_BRICKS, "marine_bricks_stairs");
            Ceramics.stairsDragonBricks = (Block)Ceramics.registerStairsFrom(r, Ceramics.clayHard, BlockClayHard.ClayTypeHard.DRAGON_BRICKS, "dragon_bricks_stairs");
            Ceramics.stairsLavaBricks = (Block)Ceramics.registerStairsFrom(r, Ceramics.clayHard, BlockClayHard.ClayTypeHard.LAVA_BRICKS, "lava_bricks_stairs");
            Ceramics.stairsMonochromeBricks = (Block)Ceramics.registerStairsFrom(r, Ceramics.clayHard, BlockClayHard.ClayTypeHard.MONOCHROME_BRICKS, "monochrome_bricks_stairs");
            Ceramics.clayBarrelUnfired = Ceramics.registerBlock(r, new BlockBarrelUnfired(), "clay_barrel_unfired");
            Ceramics.clayBarrel = Ceramics.registerBlock(r, new BlockBarrel(), "clay_barrel");
            Ceramics.clayBarrelStained = Ceramics.registerBlock(r, new BlockBarrelStained(false), "clay_barrel_stained");
            Ceramics.clayBarrelStainedExtension = Ceramics.registerBlock(r, new BlockBarrelStained(true), "clay_barrel_stained_extension");
            Ceramics.porcelainBarrel = Ceramics.registerBlock(r, new BlockBarrelPorcelain(false), "porcelain_barrel");
            Ceramics.porcelainBarrelExtension = Ceramics.registerBlock(r, new BlockBarrelPorcelain(true), "porcelain_barrel_extension");
            Ceramics.clayBucketBlock = Ceramics.registerBlock(r, new BlockClayBucket(), "clay_bucket_block");
            Ceramics.registerTE(TileBarrel.class, "barrel");
            Ceramics.registerTE(TileBarrelExtension.class, "barrel_extension");
            Ceramics.faucet = Ceramics.registerBlock(r, (Block)new BlockFaucet(), "faucet");
            Ceramics.registerTE(TileFaucet.class, "faucet");
            Ceramics.channel = Ceramics.registerBlock(r, (Block)new BlockChannel(), "channel");
            Ceramics.registerTE(TileChannel.class, "channel");
            if (!Config.porcelainEnabled) {
                Ceramics.channel.func_149663_c(Util.prefix("channel_clay"));
                Ceramics.faucet.func_149663_c(Util.prefix("faucet_clay"));
            }
        }
        
        @SubscribeEvent
        public static void registerItems(final RegistryEvent.Register<Item> event) {
            final IForgeRegistry<Item> r = (IForgeRegistry<Item>)event.getRegistry();
            Ceramics.clayUnfired = Ceramics.registerItem(r, new ItemClayUnfired(), "unfired_clay");
            Ceramics.clayBucket = Ceramics.registerItem(r, new ItemClayBucket(), "clay_bucket");
            Ceramics.tab.setIcon(new ItemStack((Item)Ceramics.clayBucket));
            Ceramics.clayShears = Ceramics.registerItem(r, (Item)new ItemClayShears(), "clay_shears");
            Ceramics.clayHelmet = Ceramics.registerItem(r, (Item)new ItemArmorClay(EntityEquipmentSlot.HEAD), "clay_helmet");
            Ceramics.clayChestplate = Ceramics.registerItem(r, (Item)new ItemArmorClay(EntityEquipmentSlot.CHEST), "clay_chestplate");
            Ceramics.clayLeggings = Ceramics.registerItem(r, (Item)new ItemArmorClay(EntityEquipmentSlot.LEGS), "clay_leggings");
            Ceramics.clayBoots = Ceramics.registerItem(r, (Item)new ItemArmorClay(EntityEquipmentSlot.FEET), "clay_boots");
            Ceramics.clayHelmetRaw = Ceramics.registerItem(r, (Item)new ItemArmorClayRaw(EntityEquipmentSlot.HEAD), "clay_helmet_raw");
            Ceramics.clayChestplateRaw = Ceramics.registerItem(r, (Item)new ItemArmorClayRaw(EntityEquipmentSlot.CHEST), "clay_chestplate_raw");
            Ceramics.clayLeggingsRaw = Ceramics.registerItem(r, (Item)new ItemArmorClayRaw(EntityEquipmentSlot.LEGS), "clay_leggings_raw");
            Ceramics.clayBootsRaw = Ceramics.registerItem(r, (Item)new ItemArmorClayRaw(EntityEquipmentSlot.FEET), "clay_boots_raw");
            final ItemBlock clayBucket = new ItemBlock(Ceramics.clayBucketBlock);
            clayBucket.func_77625_d(16);
            Ceramics.registerItemBlock(r, clayBucket);
            Ceramics.registerItemBlock(r, new ItemBlockEnum((T)Ceramics.clayHard));
            Ceramics.registerItemBlock(r, new ItemBlockEnum((T)Ceramics.claySoft));
            Ceramics.registerItemBlock(r, new ItemBlockEnum((T)Ceramics.clayWall));
            Ceramics.registerItemBlock(r, new ItemBlockEnumSlab(Ceramics.claySlab));
            Ceramics.registerItemBlock(r, new ItemBlockEnum((T)Ceramics.porcelain));
            Ceramics.registerItemBlock(r, Ceramics.stairsPorcelainBricks);
            Ceramics.registerItemBlock(r, new ItemBlockEnum((T)Ceramics.rainbowClay));
            Ceramics.registerItemBlock(r, Ceramics.stairsRainbowBricks);
            Ceramics.registerItemBlock(r, Ceramics.stairsDarkBricks);
            Ceramics.registerItemBlock(r, Ceramics.stairsGoldenBricks);
            Ceramics.registerItemBlock(r, Ceramics.stairsMarineBricks);
            Ceramics.registerItemBlock(r, Ceramics.stairsDragonBricks);
            Ceramics.registerItemBlock(r, Ceramics.stairsLavaBricks);
            Ceramics.registerItemBlock(r, Ceramics.stairsMonochromeBricks);
            Ceramics.registerItemBlock(r, new ItemBlockBarrel(Ceramics.clayBarrelUnfired, new String[] { "clay", "clay_extension", "porcelain", "porcelain_extension" }));
            Ceramics.registerItemBlock(r, new ItemBlockBarrel(Ceramics.clayBarrel, new String[] { "barrel", "barrel_extension" }));
            Ceramics.registerItemBlock(r, new ItemCloth(Ceramics.clayBarrelStained));
            Ceramics.registerItemBlock(r, new ItemCloth(Ceramics.clayBarrelStainedExtension));
            Ceramics.registerItemBlock(r, new ItemCloth(Ceramics.porcelainBarrel));
            Ceramics.registerItemBlock(r, new ItemCloth(Ceramics.porcelainBarrelExtension));
            Ceramics.registerItemBlock(r, Ceramics.faucet);
            Ceramics.registerItemBlock(r, new ItemBlockChannel(Ceramics.channel));
        }
    }
    
    public static class FurnaceOredictRecipeHandler
    {
        @SubscribeEvent
        public static void onOredictRegister(final OreDictionary.OreRegisterEvent event) {
            if ("clayPorcelain".equals(event.getName())) {
                GameRegistry.addSmelting(event.getOre(), new ItemStack(Ceramics.clayUnfired, 1, ItemClayUnfired.UnfiredType.PORCELAIN_BRICK.getMeta()), 0.1f);
            }
        }
    }
}
