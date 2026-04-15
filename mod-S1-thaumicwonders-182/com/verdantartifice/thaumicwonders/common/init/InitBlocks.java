// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.common.init;

import java.util.HashSet;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileCoalescenceMatrix;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileAlkahestVat;
import com.verdantartifice.thaumicwonders.common.tiles.misc.TilePrimordialAccretionChamberPlaceholder;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePrimordialAccretionChamber;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePrimordialAccelerator;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileFluxDistiller;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileVoidBeacon;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileMeatyOrb;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileOreDiviner;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileMeteorb;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileCatalyzationChamber;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePortalGenerator;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TilePortalAnchor;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileMadnessEngine;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileInspirationEngine;
import com.verdantartifice.thaumicwonders.common.tiles.essentia.TileCreativeEssentiaJar;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileDimensionalRipper;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraft.util.ResourceLocation;
import com.verdantartifice.thaumicwonders.common.tiles.devices.TileEverburningUrn;
import java.util.Iterator;
import net.minecraft.item.Item;
import com.verdantartifice.thaumicwonders.ThaumicWonders;
import net.minecraftforge.registries.IForgeRegistryEntry;
import com.verdantartifice.thaumicwonders.common.blocks.fluids.BlockFluidQuicksilver;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidRegistry;
import com.verdantartifice.thaumicwonders.common.fluids.FluidQuicksilver;
import com.verdantartifice.thaumicwonders.common.blocks.misc.BlockPrimordialAccretionChamberPlaceholder;
import com.verdantartifice.thaumicwonders.common.blocks.misc.BlockTWPlaceholder;
import com.verdantartifice.thaumicwonders.common.blocks.base.BlockTW;
import net.minecraft.block.material.Material;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockCoalescenceMatrix;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockAlkahestVat;
import com.verdantartifice.thaumicwonders.common.blocks.plants.BlockVishroomCrop;
import com.verdantartifice.thaumicwonders.common.blocks.plants.BlockCinderpearlCrop;
import com.verdantartifice.thaumicwonders.common.blocks.plants.BlockShimmerleafCrop;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockPrimordialAccretionChamber;
import com.verdantartifice.thaumicwonders.common.blocks.misc.BlockPrimordialAcceleratorTerminus;
import com.verdantartifice.thaumicwonders.common.blocks.misc.BlockPrimordialAcceleratorTunnel;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockPrimordialAccelerator;
import com.verdantartifice.thaumicwonders.common.blocks.devices.ItemBlockFluxDistiller;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockFluxDistiller;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockVoidBeacon;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockMeatyOrb;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockOreDiviner;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockMeteorb;
import com.verdantartifice.thaumicwonders.common.blocks.devices.ItemBlockFluxCapacitor;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockFluxCapacitor;
import com.verdantartifice.thaumicwonders.common.blocks.misc.BlockHexamite;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockCatalyzationChamber;
import com.verdantartifice.thaumicwonders.common.blocks.devices.ItemBlockPortalGenerator;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockPortalGenerator;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockPortalAnchor;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockMadnessEngine;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockInspirationEngine;
import com.verdantartifice.thaumicwonders.common.blocks.essentia.ItemBlockCreativeEssentiaJar;
import com.verdantartifice.thaumicwonders.common.blocks.essentia.BlockCreativeEssentiaJar;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockDimensionalRipper;
import com.verdantartifice.thaumicwonders.common.blocks.devices.BlockEverburningUrn;
import net.minecraft.block.Block;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.item.ItemBlock;
import java.util.Set;

public class InitBlocks
{
    public static final Set<ItemBlock> ITEM_BLOCKS;
    
    public static void initBlocks(final IForgeRegistry<Block> forgeRegistry) {
        registerBlock(forgeRegistry, new BlockEverburningUrn());
        registerBlock(forgeRegistry, new BlockDimensionalRipper());
        registerBlock(forgeRegistry, new BlockCreativeEssentiaJar(), ItemBlockCreativeEssentiaJar.class);
        registerBlock(forgeRegistry, new BlockInspirationEngine());
        registerBlock(forgeRegistry, new BlockMadnessEngine());
        registerBlock(forgeRegistry, new BlockPortalAnchor());
        registerBlock(forgeRegistry, new BlockPortalGenerator(), ItemBlockPortalGenerator.class);
        registerBlock(forgeRegistry, new BlockCatalyzationChamber());
        registerBlock(forgeRegistry, (Block)new BlockHexamite());
        registerBlock(forgeRegistry, new BlockFluxCapacitor(), ItemBlockFluxCapacitor.class);
        registerBlock(forgeRegistry, new BlockMeteorb());
        registerBlock(forgeRegistry, new BlockOreDiviner());
        registerBlock(forgeRegistry, new BlockMeatyOrb());
        registerBlock(forgeRegistry, new BlockVoidBeacon());
        registerBlock(forgeRegistry, new BlockFluxDistiller(), ItemBlockFluxDistiller.class);
        registerBlock(forgeRegistry, new BlockPrimordialAccelerator());
        registerBlock(forgeRegistry, new BlockPrimordialAcceleratorTunnel());
        registerBlock(forgeRegistry, new BlockPrimordialAcceleratorTerminus());
        registerBlock(forgeRegistry, new BlockPrimordialAccretionChamber());
        registerBlock(forgeRegistry, (Block)new BlockShimmerleafCrop());
        registerBlock(forgeRegistry, (Block)new BlockCinderpearlCrop());
        registerBlock(forgeRegistry, (Block)new BlockVishroomCrop());
        registerBlock(forgeRegistry, new BlockAlkahestVat());
        registerBlock(forgeRegistry, new BlockCoalescenceMatrix());
        registerBlock(forgeRegistry, new BlockTW(Material.field_151573_f, "coalescence_matrix_precursor"));
        registerBlock(forgeRegistry, new BlockTWPlaceholder("placeholder_arcane_stone"));
        registerBlock(forgeRegistry, new BlockTWPlaceholder("placeholder_obsidian"));
        registerBlock(forgeRegistry, new BlockPrimordialAccretionChamberPlaceholder("placeholder_thaumium_block"));
        registerBlock(forgeRegistry, new BlockPrimordialAccretionChamberPlaceholder("placeholder_void_metal_block"));
        registerBlock(forgeRegistry, new BlockPrimordialAccretionChamberPlaceholder("placeholder_adv_alch_construct"));
        FluidRegistry.registerFluid((Fluid)FluidQuicksilver.INSTANCE);
        FluidRegistry.addBucketForFluid((Fluid)FluidQuicksilver.INSTANCE);
        forgeRegistry.register((IForgeRegistryEntry)new BlockFluidQuicksilver());
    }
    
    private static void registerBlock(final IForgeRegistry<Block> forgeRegistry, final Block block) {
        forgeRegistry.register((IForgeRegistryEntry)block);
        InitBlocks.ITEM_BLOCKS.add(new ItemBlock(block));
    }
    
    private static <T extends ItemBlock> void registerBlock(final IForgeRegistry<Block> forgeRegistry, final Block block, final Class<T> clazz) {
        forgeRegistry.register((IForgeRegistryEntry)block);
        try {
            final ItemBlock itemBlock = (ItemBlock)clazz.getConstructors()[0].newInstance(block);
            InitBlocks.ITEM_BLOCKS.add(itemBlock);
        }
        catch (final Exception e) {
            ThaumicWonders.LOGGER.catching((Throwable)e);
        }
    }
    
    public static void initItemBlocks(final IForgeRegistry<Item> forgeRegistry) {
        for (final ItemBlock itemBlock : InitBlocks.ITEM_BLOCKS) {
            final Block block = itemBlock.func_179223_d();
            itemBlock.setRegistryName(block.getRegistryName());
            forgeRegistry.register((IForgeRegistryEntry)itemBlock);
        }
    }
    
    public static void initTileEntities() {
        GameRegistry.registerTileEntity((Class)TileEverburningUrn.class, new ResourceLocation("thaumicwonders", "TileEverburningUrn"));
        GameRegistry.registerTileEntity((Class)TileDimensionalRipper.class, new ResourceLocation("thaumicwonders", "TileDimensionalRipper"));
        GameRegistry.registerTileEntity((Class)TileCreativeEssentiaJar.class, new ResourceLocation("thaumicwonders", "TileCreativeEssentiaJar"));
        GameRegistry.registerTileEntity((Class)TileInspirationEngine.class, new ResourceLocation("thaumicwonders", "TileInspirationEngine"));
        GameRegistry.registerTileEntity((Class)TileMadnessEngine.class, new ResourceLocation("thaumicwonders", "TileMadnessEngine"));
        GameRegistry.registerTileEntity((Class)TilePortalAnchor.class, new ResourceLocation("thaumicwonders", "TilePortalAnchor"));
        GameRegistry.registerTileEntity((Class)TilePortalGenerator.class, new ResourceLocation("thaumicwonders", "TilePortalGenerator"));
        GameRegistry.registerTileEntity((Class)TileCatalyzationChamber.class, new ResourceLocation("thaumicwonders", "TileCatalyzationChamber"));
        GameRegistry.registerTileEntity((Class)TileMeteorb.class, new ResourceLocation("thaumicwonders", "TileMeteorb"));
        GameRegistry.registerTileEntity((Class)TileOreDiviner.class, new ResourceLocation("thaumicwonders", "TileOreDiviner"));
        GameRegistry.registerTileEntity((Class)TileMeatyOrb.class, new ResourceLocation("thaumicwonders", "TileMeatyOrb"));
        GameRegistry.registerTileEntity((Class)TileVoidBeacon.class, new ResourceLocation("thaumicwonders", "TileVoidBeacon"));
        GameRegistry.registerTileEntity((Class)TileFluxDistiller.class, new ResourceLocation("thaumicwonders", "TileFluxDistiller"));
        GameRegistry.registerTileEntity((Class)TilePrimordialAccelerator.class, new ResourceLocation("thaumicwonders", "TilePrimordialAccelerator"));
        GameRegistry.registerTileEntity((Class)TilePrimordialAccretionChamber.class, new ResourceLocation("thaumicwonders", "TilePrimordialAccretionChamber"));
        GameRegistry.registerTileEntity((Class)TilePrimordialAccretionChamberPlaceholder.class, new ResourceLocation("thaumicwonders", "TilePrimordialAccretionChamberPlaceholder"));
        GameRegistry.registerTileEntity((Class)TileAlkahestVat.class, new ResourceLocation("thaumicwonders", "TileAlkahestVat"));
        GameRegistry.registerTileEntity((Class)TileCoalescenceMatrix.class, new ResourceLocation("thaumicwonders", "TileCoalescenceMatrix"));
    }
    
    static {
        ITEM_BLOCKS = new HashSet<ItemBlock>();
    }
}
