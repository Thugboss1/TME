// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.block;

import vazkii.botania.common.block.decor.panes.BlockBifrostPane;
import vazkii.botania.common.block.decor.panes.BlockAlfglassPane;
import vazkii.botania.common.block.decor.panes.BlockManaglassPane;
import vazkii.botania.common.block.decor.stairs.living.BlockShimmerwoodPlankStairs;
import vazkii.botania.common.block.decor.slabs.living.BlockShimmerwoodPlankSlab;
import vazkii.botania.common.block.decor.stairs.living.BlockShimmerrockStairs;
import vazkii.botania.common.block.decor.slabs.living.BlockShimmerrockSlab;
import vazkii.botania.common.block.decor.walls.BlockBiomeStoneWall;
import vazkii.botania.common.block.decor.BlockPavement;
import vazkii.botania.common.block.decor.biomestone.BlockBiomeStoneB;
import vazkii.botania.common.block.decor.biomestone.BlockBiomeStoneA;
import vazkii.botania.common.block.decor.quartz.BlockSpecialQuartzStairs;
import vazkii.botania.common.block.decor.quartz.BlockSpecialQuartzSlab;
import vazkii.botania.common.block.decor.quartz.BlockSpecialQuartz;
import vazkii.botania.common.block.decor.slabs.living.BlockDreamwoodPlankSlab;
import vazkii.botania.common.block.decor.stairs.living.BlockDreamwoodPlankStairs;
import vazkii.botania.common.block.decor.walls.living.BlockDreamwoodWall;
import vazkii.botania.common.block.decor.slabs.living.BlockDreamwoodSlab;
import vazkii.botania.common.block.decor.stairs.living.BlockDreamwoodStairs;
import vazkii.botania.common.block.decor.slabs.living.BlockLivingrockBrickSlab;
import vazkii.botania.common.block.decor.stairs.living.BlockLivingrockBrickStairs;
import vazkii.botania.common.block.decor.walls.living.BlockLivingrockWall;
import vazkii.botania.common.block.decor.slabs.living.BlockLivingrockSlab;
import vazkii.botania.common.block.decor.stairs.living.BlockLivingrockStairs;
import vazkii.botania.common.block.decor.slabs.living.BlockLivingwoodPlankSlab;
import vazkii.botania.common.block.decor.stairs.living.BlockLivingwoodPlankStairs;
import vazkii.botania.common.block.decor.walls.living.BlockLivingwoodWall;
import vazkii.botania.common.block.decor.slabs.living.BlockLivingwoodSlab;
import vazkii.botania.common.block.decor.stairs.living.BlockLivingwoodStairs;
import java.util.ArrayList;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.lib.LibOreDict;
import vazkii.botania.api.state.enums.QuartzVariant;
import vazkii.botania.common.item.block.ItemBlockWithMetadataAndName;
import vazkii.botania.common.item.block.ItemBlockSpecialQuartz;
import vazkii.botania.common.item.block.ItemBlockModSlab;
import vazkii.botania.common.item.block.ItemBlockMod;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.google.common.collect.UnmodifiableIterator;
import net.minecraftforge.registries.IForgeRegistry;
import vazkii.botania.common.block.decor.slabs.BlockPavementSlab;
import vazkii.botania.common.block.decor.stairs.BlockPavementStairs;
import com.google.common.collect.ImmutableList;
import net.minecraft.item.EnumDyeColor;
import java.util.Locale;
import vazkii.botania.api.state.enums.BiomeBrickVariant;
import vazkii.botania.common.block.decor.slabs.BlockBiomeStoneSlab;
import vazkii.botania.common.block.decor.stairs.BlockBiomeStoneStairs;
import net.minecraft.block.properties.IProperty;
import vazkii.botania.api.state.BotaniaStateProps;
import vazkii.botania.api.state.enums.BiomeStoneVariant;
import vazkii.botania.common.core.handler.ConfigHandler;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.event.RegistryEvent;
import net.minecraft.block.Block;
import java.util.List;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "botania")
public final class ModFluffBlocks
{
    public static List<Block> slabsToRegister;
    public static final Block livingwoodStairs;
    public static final Block livingwoodSlab;
    public static final Block livingwoodSlabFull;
    public static final Block livingwoodWall;
    public static final Block livingwoodPlankStairs;
    public static final Block livingwoodPlankSlab;
    public static final Block livingwoodPlankSlabFull;
    public static final Block livingrockStairs;
    public static final Block livingrockSlab;
    public static final Block livingrockSlabFull;
    public static final Block livingrockWall;
    public static final Block livingrockBrickStairs;
    public static final Block livingrockBrickSlab;
    public static final Block livingrockBrickSlabFull;
    public static final Block dreamwoodStairs;
    public static final Block dreamwoodSlab;
    public static final Block dreamwoodSlabFull;
    public static final Block dreamwoodWall;
    public static final Block dreamwoodPlankStairs;
    public static final Block dreamwoodPlankSlab;
    public static final Block dreamwoodPlankSlabFull;
    public static final Block darkQuartz;
    public static final Block darkQuartzSlab;
    public static final Block darkQuartzSlabFull;
    public static final Block darkQuartzStairs;
    public static final Block manaQuartz;
    public static final Block manaQuartzSlab;
    public static final Block manaQuartzSlabFull;
    public static final Block manaQuartzStairs;
    public static final Block blazeQuartz;
    public static final Block blazeQuartzSlab;
    public static final Block blazeQuartzSlabFull;
    public static final Block blazeQuartzStairs;
    public static final Block lavenderQuartz;
    public static final Block lavenderQuartzSlab;
    public static final Block lavenderQuartzSlabFull;
    public static final Block lavenderQuartzStairs;
    public static final Block redQuartz;
    public static final Block redQuartzSlab;
    public static final Block redQuartzSlabFull;
    public static final Block redQuartzStairs;
    public static final Block elfQuartz;
    public static final Block elfQuartzSlab;
    public static final Block elfQuartzSlabFull;
    public static final Block elfQuartzStairs;
    public static final Block sunnyQuartz;
    public static final Block sunnyQuartzSlab;
    public static final Block sunnyQuartzSlabFull;
    public static final Block sunnyQuartzStairs;
    public static final Block biomeStoneA;
    public static final Block biomeStoneB;
    public static final Block pavement;
    public static final Block[] biomeStoneStairs;
    public static final Block[] biomeStoneSlabs;
    public static final Block[] biomeStoneFullSlabs;
    public static final Block biomeStoneWall;
    public static final Block[] pavementStairs;
    public static final Block[] pavementSlabs;
    public static final Block[] pavementFullSlabs;
    public static final Block shimmerrockSlab;
    public static final Block shimmerrockSlabFull;
    public static final Block shimmerrockStairs;
    public static final Block shimmerwoodPlankSlab;
    public static final Block shimmerwoodPlankSlabFull;
    public static final Block shimmerwoodPlankStairs;
    public static final Block managlassPane;
    public static final Block alfglassPane;
    public static final Block bifrostPane;
    
    @SubscribeEvent
    public static void register(final RegistryEvent.Register<Block> evt) {
        final IForgeRegistry<Block> r = (IForgeRegistry<Block>)evt.getRegistry();
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingwoodStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingwoodSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingwoodSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingwoodWall);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingwoodPlankStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingwoodPlankSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingwoodPlankSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingrockStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingrockSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingrockSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingrockWall);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingrockBrickStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingrockBrickSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.livingrockBrickSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.dreamwoodStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.dreamwoodSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.dreamwoodSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.dreamwoodWall);
        r.register((IForgeRegistryEntry)ModFluffBlocks.dreamwoodPlankStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.dreamwoodPlankSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.dreamwoodPlankSlabFull);
        if (ConfigHandler.darkQuartzEnabled) {
            r.register((IForgeRegistryEntry)ModFluffBlocks.darkQuartz);
            r.register((IForgeRegistryEntry)ModFluffBlocks.darkQuartzSlab);
            r.register((IForgeRegistryEntry)ModFluffBlocks.darkQuartzSlabFull);
            r.register((IForgeRegistryEntry)ModFluffBlocks.darkQuartzStairs);
        }
        r.register((IForgeRegistryEntry)ModFluffBlocks.manaQuartz);
        r.register((IForgeRegistryEntry)ModFluffBlocks.manaQuartzSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.manaQuartzSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.manaQuartzStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.blazeQuartz);
        r.register((IForgeRegistryEntry)ModFluffBlocks.blazeQuartzSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.blazeQuartzSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.blazeQuartzStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.lavenderQuartz);
        r.register((IForgeRegistryEntry)ModFluffBlocks.lavenderQuartzSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.lavenderQuartzSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.lavenderQuartzStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.redQuartz);
        r.register((IForgeRegistryEntry)ModFluffBlocks.redQuartzSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.redQuartzSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.redQuartzStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.elfQuartz);
        r.register((IForgeRegistryEntry)ModFluffBlocks.elfQuartzSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.elfQuartzSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.elfQuartzStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.sunnyQuartz);
        r.register((IForgeRegistryEntry)ModFluffBlocks.sunnyQuartzSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.sunnyQuartzSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.sunnyQuartzStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.biomeStoneA);
        r.register((IForgeRegistryEntry)ModFluffBlocks.biomeStoneB);
        r.register((IForgeRegistryEntry)ModFluffBlocks.pavement);
        int count = 0;
        for (final BiomeStoneVariant variant : BiomeStoneVariant.values()) {
            ModFluffBlocks.biomeStoneStairs[count] = (Block)new BlockBiomeStoneStairs(ModFluffBlocks.biomeStoneA.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMESTONE_VARIANT, (Comparable)variant));
            ModFluffBlocks.biomeStoneSlabs[count] = (Block)new BlockBiomeStoneSlab(false, ModFluffBlocks.biomeStoneA.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMESTONE_VARIANT, (Comparable)variant), count);
            ModFluffBlocks.biomeStoneFullSlabs[count] = (Block)new BlockBiomeStoneSlab(true, ModFluffBlocks.biomeStoneA.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMESTONE_VARIANT, (Comparable)variant), count);
            r.register((IForgeRegistryEntry)ModFluffBlocks.biomeStoneStairs[count]);
            r.register((IForgeRegistryEntry)ModFluffBlocks.biomeStoneSlabs[count]);
            r.register((IForgeRegistryEntry)ModFluffBlocks.biomeStoneFullSlabs[count]);
            ++count;
        }
        for (final BiomeBrickVariant variant2 : BiomeBrickVariant.values()) {
            if (!variant2.func_176610_l().toLowerCase(Locale.ROOT).contains("chiseled")) {
                ModFluffBlocks.biomeStoneStairs[count] = (Block)new BlockBiomeStoneStairs(ModFluffBlocks.biomeStoneB.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMEBRICK_VARIANT, (Comparable)variant2));
                ModFluffBlocks.biomeStoneSlabs[count] = (Block)new BlockBiomeStoneSlab(false, ModFluffBlocks.biomeStoneB.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMEBRICK_VARIANT, (Comparable)variant2), count);
                ModFluffBlocks.biomeStoneFullSlabs[count] = (Block)new BlockBiomeStoneSlab(true, ModFluffBlocks.biomeStoneB.func_176223_P().func_177226_a((IProperty)BotaniaStateProps.BIOMEBRICK_VARIANT, (Comparable)variant2), count);
                r.register((IForgeRegistryEntry)ModFluffBlocks.biomeStoneStairs[count]);
                r.register((IForgeRegistryEntry)ModFluffBlocks.biomeStoneSlabs[count]);
                r.register((IForgeRegistryEntry)ModFluffBlocks.biomeStoneFullSlabs[count]);
                ++count;
            }
        }
        r.register((IForgeRegistryEntry)ModFluffBlocks.biomeStoneWall);
        count = 0;
        for (final EnumDyeColor color : ImmutableList.of((Object)EnumDyeColor.WHITE, (Object)EnumDyeColor.BLACK, (Object)EnumDyeColor.BLUE, (Object)EnumDyeColor.RED, (Object)EnumDyeColor.YELLOW, (Object)EnumDyeColor.GREEN)) {
            ModFluffBlocks.pavementStairs[count] = (Block)new BlockPavementStairs(color);
            ModFluffBlocks.pavementSlabs[count] = (Block)new BlockPavementSlab(false, color, count);
            ModFluffBlocks.pavementFullSlabs[count] = (Block)new BlockPavementSlab(true, color, count);
            r.register((IForgeRegistryEntry)ModFluffBlocks.pavementStairs[count]);
            r.register((IForgeRegistryEntry)ModFluffBlocks.pavementSlabs[count]);
            r.register((IForgeRegistryEntry)ModFluffBlocks.pavementFullSlabs[count]);
            ++count;
        }
        r.register((IForgeRegistryEntry)ModFluffBlocks.shimmerrockSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.shimmerrockSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.shimmerrockStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.shimmerwoodPlankSlab);
        r.register((IForgeRegistryEntry)ModFluffBlocks.shimmerwoodPlankSlabFull);
        r.register((IForgeRegistryEntry)ModFluffBlocks.shimmerwoodPlankStairs);
        r.register((IForgeRegistryEntry)ModFluffBlocks.managlassPane);
        r.register((IForgeRegistryEntry)ModFluffBlocks.alfglassPane);
        r.register((IForgeRegistryEntry)ModFluffBlocks.bifrostPane);
    }
    
    @SubscribeEvent
    public static void registerItemBlocks(final RegistryEvent.Register<Item> evt) {
        final IForgeRegistry<Item> r = (IForgeRegistry<Item>)evt.getRegistry();
        r.register(new ItemBlockMod(ModFluffBlocks.livingwoodStairs).setRegistryName(ModFluffBlocks.livingwoodStairs.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.livingwoodSlab).setRegistryName(ModFluffBlocks.livingwoodSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.livingwoodWall).setRegistryName(ModFluffBlocks.livingwoodWall.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.livingwoodPlankStairs).setRegistryName(ModFluffBlocks.livingwoodPlankStairs.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.livingwoodPlankSlab).setRegistryName(ModFluffBlocks.livingwoodPlankSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.livingrockStairs).setRegistryName(ModFluffBlocks.livingrockStairs.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.livingrockSlab).setRegistryName(ModFluffBlocks.livingrockSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.livingrockWall).setRegistryName(ModFluffBlocks.livingrockWall.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.livingrockBrickStairs).setRegistryName(ModFluffBlocks.livingrockBrickStairs.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.livingrockBrickSlab).setRegistryName(ModFluffBlocks.livingrockBrickSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.dreamwoodStairs).setRegistryName(ModFluffBlocks.dreamwoodStairs.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.dreamwoodSlab).setRegistryName(ModFluffBlocks.dreamwoodSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.dreamwoodWall).setRegistryName(ModFluffBlocks.dreamwoodWall.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.dreamwoodPlankStairs).setRegistryName(ModFluffBlocks.dreamwoodPlankStairs.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.dreamwoodPlankSlab).setRegistryName(ModFluffBlocks.dreamwoodPlankSlab.getRegistryName()));
        if (ConfigHandler.darkQuartzEnabled) {
            r.register(new ItemBlockSpecialQuartz(ModFluffBlocks.darkQuartz).setRegistryName(ModFluffBlocks.darkQuartz.getRegistryName()));
            r.register(new ItemBlockModSlab(ModFluffBlocks.darkQuartzSlab).setRegistryName(ModFluffBlocks.darkQuartzSlab.getRegistryName()));
            r.register(new ItemBlockMod(ModFluffBlocks.darkQuartzStairs).setRegistryName(ModFluffBlocks.darkQuartzStairs.getRegistryName()));
        }
        r.register(new ItemBlockSpecialQuartz(ModFluffBlocks.manaQuartz).setRegistryName(ModFluffBlocks.manaQuartz.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.manaQuartzSlab).setRegistryName(ModFluffBlocks.manaQuartzSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.manaQuartzStairs).setRegistryName(ModFluffBlocks.manaQuartzStairs.getRegistryName()));
        r.register(new ItemBlockSpecialQuartz(ModFluffBlocks.blazeQuartz).setRegistryName(ModFluffBlocks.blazeQuartz.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.blazeQuartzSlab).setRegistryName(ModFluffBlocks.blazeQuartzSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.blazeQuartzStairs).setRegistryName(ModFluffBlocks.blazeQuartzStairs.getRegistryName()));
        r.register(new ItemBlockSpecialQuartz(ModFluffBlocks.lavenderQuartz).setRegistryName(ModFluffBlocks.lavenderQuartz.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.lavenderQuartzSlab).setRegistryName(ModFluffBlocks.lavenderQuartzSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.lavenderQuartzStairs).setRegistryName(ModFluffBlocks.lavenderQuartzStairs.getRegistryName()));
        r.register(new ItemBlockSpecialQuartz(ModFluffBlocks.redQuartz).setRegistryName(ModFluffBlocks.redQuartz.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.redQuartzSlab).setRegistryName(ModFluffBlocks.redQuartzSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.redQuartzStairs).setRegistryName(ModFluffBlocks.redQuartzStairs.getRegistryName()));
        r.register(new ItemBlockSpecialQuartz(ModFluffBlocks.elfQuartz).setRegistryName(ModFluffBlocks.elfQuartz.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.elfQuartzSlab).setRegistryName(ModFluffBlocks.elfQuartzSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.elfQuartzStairs).setRegistryName(ModFluffBlocks.elfQuartzStairs.getRegistryName()));
        r.register(new ItemBlockSpecialQuartz(ModFluffBlocks.sunnyQuartz).setRegistryName(ModFluffBlocks.sunnyQuartz.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.sunnyQuartzSlab).setRegistryName(ModFluffBlocks.sunnyQuartzSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.sunnyQuartzStairs).setRegistryName(ModFluffBlocks.sunnyQuartzStairs.getRegistryName()));
        r.register(new ItemBlockWithMetadataAndName(ModFluffBlocks.biomeStoneA).setRegistryName(ModFluffBlocks.biomeStoneA.getRegistryName()));
        r.register(new ItemBlockWithMetadataAndName(ModFluffBlocks.biomeStoneB).setRegistryName(ModFluffBlocks.biomeStoneB.getRegistryName()));
        r.register(new ItemBlockWithMetadataAndName(ModFluffBlocks.pavement).setRegistryName(ModFluffBlocks.pavement.getRegistryName()));
        for (int i = 0; i < 24; ++i) {
            r.register(new ItemBlockMod(ModFluffBlocks.biomeStoneStairs[i]).setRegistryName(ModFluffBlocks.biomeStoneStairs[i].getRegistryName()));
            r.register(new ItemBlockModSlab(ModFluffBlocks.biomeStoneSlabs[i]).setRegistryName(ModFluffBlocks.biomeStoneSlabs[i].getRegistryName()));
        }
        r.register(new ItemBlockWithMetadataAndName(ModFluffBlocks.biomeStoneWall).setRegistryName(ModFluffBlocks.biomeStoneWall.getRegistryName()));
        for (int i = 0; i < 6; ++i) {
            r.register(new ItemBlockMod(ModFluffBlocks.pavementStairs[i]).setRegistryName(ModFluffBlocks.pavementStairs[i].getRegistryName()));
            r.register(new ItemBlockModSlab(ModFluffBlocks.pavementSlabs[i]).setRegistryName(ModFluffBlocks.pavementSlabs[i].getRegistryName()));
        }
        r.register(new ItemBlockModSlab(ModFluffBlocks.shimmerrockSlab).setRegistryName(ModFluffBlocks.shimmerrockSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.shimmerrockStairs).setRegistryName(ModFluffBlocks.shimmerrockStairs.getRegistryName()));
        r.register(new ItemBlockModSlab(ModFluffBlocks.shimmerwoodPlankSlab).setRegistryName(ModFluffBlocks.shimmerwoodPlankSlab.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.shimmerwoodPlankStairs).setRegistryName(ModFluffBlocks.shimmerwoodPlankStairs.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.managlassPane).setRegistryName(ModFluffBlocks.managlassPane.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.alfglassPane).setRegistryName(ModFluffBlocks.alfglassPane.getRegistryName()));
        r.register(new ItemBlockMod(ModFluffBlocks.bifrostPane).setRegistryName(ModFluffBlocks.bifrostPane.getRegistryName()));
        registerOreDictionary();
    }
    
    private static void registerOreDictionary() {
        final Block[] quartzBlocks = { ModFluffBlocks.darkQuartz, ModFluffBlocks.manaQuartz, ModFluffBlocks.blazeQuartz, ModFluffBlocks.lavenderQuartz, ModFluffBlocks.redQuartz, ModFluffBlocks.elfQuartz, ModFluffBlocks.sunnyQuartz };
        for (int i = 0; i < 7; ++i) {
            for (int j = 0; j < QuartzVariant.values().length; ++j) {
                OreDictionary.registerOre(LibOreDict.QUARTZ_BLOCKS[i], new ItemStack(quartzBlocks[i], 1, j));
            }
        }
        final Block[] quartzSlabs = { ModFluffBlocks.darkQuartzSlab, ModFluffBlocks.manaQuartzSlab, ModFluffBlocks.blazeQuartzSlab, ModFluffBlocks.lavenderQuartzSlab, ModFluffBlocks.redQuartzSlab, ModFluffBlocks.elfQuartzSlab, ModFluffBlocks.sunnyQuartzSlab };
        for (int k = 0; k < 7; ++k) {
            OreDictionary.registerOre(LibOreDict.QUARTZ_SLABS[k], quartzSlabs[k]);
        }
        final Block[] quartzStairs = { ModFluffBlocks.darkQuartzStairs, ModFluffBlocks.manaQuartzStairs, ModFluffBlocks.blazeQuartzStairs, ModFluffBlocks.lavenderQuartzStairs, ModFluffBlocks.redQuartzStairs, ModFluffBlocks.elfQuartzStairs, ModFluffBlocks.sunnyQuartzStairs };
        for (int l = 0; l < 7; ++l) {
            OreDictionary.registerOre(LibOreDict.QUARTZ_STAIRS[l], quartzStairs[l]);
        }
    }
    
    static {
        ModFluffBlocks.slabsToRegister = new ArrayList<Block>();
        livingwoodStairs = (Block)new BlockLivingwoodStairs();
        livingwoodSlab = (Block)new BlockLivingwoodSlab(false);
        livingwoodSlabFull = (Block)new BlockLivingwoodSlab(true);
        livingwoodWall = (Block)new BlockLivingwoodWall();
        livingwoodPlankStairs = (Block)new BlockLivingwoodPlankStairs();
        livingwoodPlankSlab = (Block)new BlockLivingwoodPlankSlab(false);
        livingwoodPlankSlabFull = (Block)new BlockLivingwoodPlankSlab(true);
        livingrockStairs = (Block)new BlockLivingrockStairs();
        livingrockSlab = (Block)new BlockLivingrockSlab(false);
        livingrockSlabFull = (Block)new BlockLivingrockSlab(true);
        livingrockWall = (Block)new BlockLivingrockWall();
        livingrockBrickStairs = (Block)new BlockLivingrockBrickStairs();
        livingrockBrickSlab = (Block)new BlockLivingrockBrickSlab(false);
        livingrockBrickSlabFull = (Block)new BlockLivingrockBrickSlab(true);
        dreamwoodStairs = (Block)new BlockDreamwoodStairs();
        dreamwoodSlab = (Block)new BlockDreamwoodSlab(false);
        dreamwoodSlabFull = (Block)new BlockDreamwoodSlab(true);
        dreamwoodWall = (Block)new BlockDreamwoodWall();
        dreamwoodPlankStairs = (Block)new BlockDreamwoodPlankStairs();
        dreamwoodPlankSlab = (Block)new BlockDreamwoodPlankSlab(false);
        dreamwoodPlankSlabFull = (Block)new BlockDreamwoodPlankSlab(true);
        darkQuartz = new BlockSpecialQuartz("Dark");
        darkQuartzSlab = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.darkQuartz, false);
        darkQuartzSlabFull = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.darkQuartz, true);
        darkQuartzStairs = (Block)new BlockSpecialQuartzStairs(ModFluffBlocks.darkQuartz);
        manaQuartz = new BlockSpecialQuartz("Mana");
        manaQuartzSlab = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.manaQuartz, false);
        manaQuartzSlabFull = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.manaQuartz, true);
        manaQuartzStairs = (Block)new BlockSpecialQuartzStairs(ModFluffBlocks.manaQuartz);
        blazeQuartz = new BlockSpecialQuartz("Blaze");
        blazeQuartzSlab = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.blazeQuartz, false);
        blazeQuartzSlabFull = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.blazeQuartz, true);
        blazeQuartzStairs = (Block)new BlockSpecialQuartzStairs(ModFluffBlocks.blazeQuartz);
        lavenderQuartz = new BlockSpecialQuartz("Lavender");
        lavenderQuartzSlab = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.lavenderQuartz, false);
        lavenderQuartzSlabFull = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.lavenderQuartz, true);
        lavenderQuartzStairs = (Block)new BlockSpecialQuartzStairs(ModFluffBlocks.lavenderQuartz);
        redQuartz = new BlockSpecialQuartz("Red");
        redQuartzSlab = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.redQuartz, false);
        redQuartzSlabFull = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.redQuartz, true);
        redQuartzStairs = (Block)new BlockSpecialQuartzStairs(ModFluffBlocks.redQuartz);
        elfQuartz = new BlockSpecialQuartz("Elf");
        elfQuartzSlab = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.elfQuartz, false);
        elfQuartzSlabFull = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.elfQuartz, true);
        elfQuartzStairs = (Block)new BlockSpecialQuartzStairs(ModFluffBlocks.elfQuartz);
        sunnyQuartz = new BlockSpecialQuartz("Sunny");
        sunnyQuartzSlab = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.sunnyQuartz, false);
        sunnyQuartzSlabFull = (Block)new BlockSpecialQuartzSlab(ModFluffBlocks.sunnyQuartz, true);
        sunnyQuartzStairs = (Block)new BlockSpecialQuartzStairs(ModFluffBlocks.sunnyQuartz);
        biomeStoneA = new BlockBiomeStoneA();
        biomeStoneB = new BlockBiomeStoneB();
        pavement = new BlockPavement();
        biomeStoneStairs = new Block[24];
        biomeStoneSlabs = new Block[24];
        biomeStoneFullSlabs = new Block[24];
        biomeStoneWall = (Block)new BlockBiomeStoneWall();
        pavementStairs = new Block[6];
        pavementSlabs = new Block[6];
        pavementFullSlabs = new Block[6];
        shimmerrockSlab = (Block)new BlockShimmerrockSlab(false);
        shimmerrockSlabFull = (Block)new BlockShimmerrockSlab(true);
        shimmerrockStairs = (Block)new BlockShimmerrockStairs();
        shimmerwoodPlankSlab = (Block)new BlockShimmerwoodPlankSlab(false);
        shimmerwoodPlankSlabFull = (Block)new BlockShimmerwoodPlankSlab(true);
        shimmerwoodPlankStairs = (Block)new BlockShimmerwoodPlankStairs();
        managlassPane = (Block)new BlockManaglassPane();
        alfglassPane = (Block)new BlockAlfglassPane();
        bifrostPane = (Block)new BlockBifrostPane();
    }
}
