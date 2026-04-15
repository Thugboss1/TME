// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.registry;

import java.util.LinkedList;
import com.google.common.collect.Lists;
import hellfirepvp.modularmachinery.common.CommonProxy;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import hellfirepvp.modularmachinery.common.item.ItemBlockCustomName;
import hellfirepvp.modularmachinery.common.item.ItemBlockMachineComponent;
import hellfirepvp.modularmachinery.common.item.ItemBlockMachineComponentCustomName;
import hellfirepvp.modularmachinery.common.block.BlockCustomName;
import hellfirepvp.modularmachinery.common.block.BlockMachineComponent;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.Iterator;
import hellfirepvp.modularmachinery.ModularMachinery;
import hellfirepvp.modularmachinery.common.tiles.TileEnergyOutputHatch;
import hellfirepvp.modularmachinery.common.tiles.TileEnergyInputHatch;
import hellfirepvp.modularmachinery.common.tiles.TileItemInputBus;
import hellfirepvp.modularmachinery.common.tiles.TileItemOutputBus;
import hellfirepvp.modularmachinery.common.tiles.TileFluidOutputHatch;
import hellfirepvp.modularmachinery.common.tiles.TileFluidInputHatch;
import hellfirepvp.modularmachinery.common.tiles.TileMachineController;
import net.minecraft.tileentity.TileEntity;
import hellfirepvp.modularmachinery.common.tiles.base.TileColorableMachineComponent;
import hellfirepvp.modularmachinery.common.block.BlockEnergyOutputHatch;
import hellfirepvp.modularmachinery.common.block.BlockEnergyInputHatch;
import hellfirepvp.modularmachinery.common.block.BlockFluidOutputHatch;
import hellfirepvp.modularmachinery.common.block.BlockFluidInputHatch;
import hellfirepvp.modularmachinery.common.block.BlockOutputBus;
import hellfirepvp.modularmachinery.common.block.BlockInputBus;
import hellfirepvp.modularmachinery.common.block.BlockCasing;
import hellfirepvp.modularmachinery.common.lib.BlocksMM;
import hellfirepvp.modularmachinery.common.block.BlockController;
import hellfirepvp.modularmachinery.common.block.BlockDynamicColor;
import net.minecraft.block.Block;
import java.util.List;

public class RegistryBlocks
{
    private static List<Block> blockModelRegister;
    public static List<BlockDynamicColor> pendingIBlockColorBlocks;
    
    public static void initialize() {
        registerBlocks();
        registerTiles();
        registerBlockModels();
    }
    
    private static void registerBlocks() {
        prepareItemBlockRegister((Block)(BlocksMM.blockController = prepareRegister(new BlockController())));
        prepareItemBlockRegister((Block)(BlocksMM.blockCasing = prepareRegister(new BlockCasing())));
        prepareItemBlockRegister((Block)(BlocksMM.itemInputBus = prepareRegister(new BlockInputBus())));
        prepareItemBlockRegister((Block)(BlocksMM.itemOutputBus = prepareRegister(new BlockOutputBus())));
        prepareItemBlockRegister((Block)(BlocksMM.fluidInputHatch = prepareRegister(new BlockFluidInputHatch())));
        prepareItemBlockRegister((Block)(BlocksMM.fluidOutputHatch = prepareRegister(new BlockFluidOutputHatch())));
        prepareItemBlockRegister((Block)(BlocksMM.energyInputHatch = prepareRegister(new BlockEnergyInputHatch())));
        prepareItemBlockRegister((Block)(BlocksMM.energyOutputHatch = prepareRegister(new BlockEnergyOutputHatch())));
    }
    
    private static void registerTiles() {
        registerTile(TileColorableMachineComponent.class);
        registerTile(TileMachineController.class);
        registerTile(TileFluidInputHatch.class);
        registerTile(TileFluidOutputHatch.class);
        registerTile(TileItemOutputBus.class);
        registerTile(TileItemInputBus.class);
        registerTile(TileEnergyInputHatch.class);
        registerTile(TileEnergyOutputHatch.class);
    }
    
    private static void registerBlockModels() {
        for (final Block block : RegistryBlocks.blockModelRegister) {
            ModularMachinery.proxy.registerBlockModel(block);
        }
    }
    
    private static void registerTile(final Class<? extends TileEntity> tile, final String name) {
        GameRegistry.registerTileEntity((Class)tile, name);
    }
    
    private static void registerTile(final Class<? extends TileEntity> tile) {
        registerTile(tile, tile.getSimpleName().toLowerCase());
    }
    
    private static void prepareItemBlockRegister(final Block block) {
        if (block instanceof BlockMachineComponent) {
            if (block instanceof BlockCustomName) {
                prepareItemBlockRegister(new ItemBlockMachineComponentCustomName(block));
            }
            else {
                prepareItemBlockRegister(new ItemBlockMachineComponent(block));
            }
        }
        else if (block instanceof BlockCustomName) {
            prepareItemBlockRegister(new ItemBlockCustomName(block));
        }
        else {
            prepareItemBlockRegister(new ItemBlock(block));
        }
    }
    
    private static <T extends ItemBlock> T prepareItemBlockRegister(final T item) {
        final String name = item.func_179223_d().getClass().getSimpleName().toLowerCase();
        ((Item)item.setRegistryName(name)).func_77655_b("modularmachinery." + name);
        RegistryItems.itemBlocks.add((Item)item);
        return item;
    }
    
    private static <T extends Block> T prepareRegister(final T block) {
        final String name = block.getClass().getSimpleName().toLowerCase();
        ((Block)block.setRegistryName(name)).func_149663_c("modularmachinery." + name);
        RegistryBlocks.blockModelRegister.add(block);
        CommonProxy.registryPrimer.register(block);
        if (block instanceof BlockDynamicColor) {
            RegistryBlocks.pendingIBlockColorBlocks.add((BlockDynamicColor)block);
        }
        return block;
    }
    
    static {
        RegistryBlocks.blockModelRegister = Lists.newArrayList();
        RegistryBlocks.pendingIBlockColorBlocks = new LinkedList<BlockDynamicColor>();
    }
}
