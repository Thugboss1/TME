// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common;

import mekanism.common.block.BlockSalt;
import mekanism.common.block.BlockPlasticFence;
import mekanism.common.block.BlockPlastic;
import mekanism.common.block.states.BlockStatePlastic;
import mekanism.common.block.BlockGlowPanel;
import mekanism.common.block.BlockCardboardBox;
import mekanism.common.block.BlockGasTank;
import mekanism.common.block.BlockBounding;
import mekanism.common.block.BlockTransmitter;
import mekanism.common.block.BlockEnergyCube;
import net.minecraft.creativetab.CreativeTabs;
import mekanism.common.block.BlockObsidianTNT;
import mekanism.common.block.BlockOre;
import mekanism.common.block.BlockMachine;
import mekanism.common.block.states.BlockStateMachine;
import mekanism.common.block.states.BlockStateBasic;
import net.minecraft.util.ResourceLocation;
import mekanism.common.item.ItemBlockPlastic;
import mekanism.common.item.ItemBlockGlowPanel;
import mekanism.common.item.ItemBlockCardboardBox;
import mekanism.common.item.ItemBlockGasTank;
import net.minecraft.item.ItemBlock;
import mekanism.common.item.ItemBlockTransmitter;
import mekanism.common.item.ItemBlockEnergyCube;
import mekanism.common.item.ItemBlockOre;
import mekanism.common.item.ItemBlockMachine;
import mekanism.common.item.ItemBlockBasic;
import net.minecraft.item.Item;
import mekanism.common.block.BlockBasic;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("mekanism")
public class MekanismBlocks
{
    public static Block BasicBlock;
    public static Block BasicBlock2;
    public static Block MachineBlock;
    public static Block MachineBlock2;
    public static Block MachineBlock3;
    public static Block OreBlock;
    public static Block ObsidianTNT;
    public static Block EnergyCube;
    public static Block Transmitter;
    public static Block BoundingBlock;
    public static Block GasTank;
    public static Block CardboardBox;
    public static Block GlowPanel;
    public static Block PlasticBlock;
    public static Block SlickPlasticBlock;
    public static Block GlowPlasticBlock;
    public static Block ReinforcedPlasticBlock;
    public static Block RoadPlasticBlock;
    public static Block PlasticFence;
    public static Block SaltBlock;
    
    public static void registerBlocks(final IForgeRegistry<Block> registry) {
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.BasicBlock, "BasicBlock"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.BasicBlock2, "BasicBlock2"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.MachineBlock, "MachineBlock"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.MachineBlock2, "MachineBlock2"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.MachineBlock3, "MachineBlock3"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.OreBlock, "OreBlock"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.EnergyCube, "EnergyCube"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.Transmitter, "Transmitter"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.ObsidianTNT, "ObsidianTNT"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.BoundingBlock, "BoundingBlock"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.GasTank, "GasTank"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.CardboardBox, "CardboardBox"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.GlowPanel, "GlowPanel"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.PlasticBlock, "PlasticBlock"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.SlickPlasticBlock, "SlickPlasticBlock"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.GlowPlasticBlock, "GlowPlasticBlock"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.ReinforcedPlasticBlock, "ReinforcedPlasticBlock"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.RoadPlasticBlock, "RoadPlasticBlock"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.PlasticFence, "PlasticFence"));
        registry.register((IForgeRegistryEntry)init(MekanismBlocks.SaltBlock, "SaltBlock"));
        registry.register((IForgeRegistryEntry)BlockBasic.BlockPortalOverride.instance);
    }
    
    public static void registerItemBlocks(final IForgeRegistry<Item> registry) {
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockBasic(MekanismBlocks.BasicBlock), "BasicBlock"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockBasic(MekanismBlocks.BasicBlock2), "BasicBlock2"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockMachine(MekanismBlocks.MachineBlock), "MachineBlock"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockMachine(MekanismBlocks.MachineBlock2), "MachineBlock2"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockMachine(MekanismBlocks.MachineBlock3), "MachineBlock3"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockOre(MekanismBlocks.OreBlock), "OreBlock"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockEnergyCube(MekanismBlocks.EnergyCube), "EnergyCube"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockTransmitter(MekanismBlocks.Transmitter), "Transmitter"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlock(MekanismBlocks.ObsidianTNT), "ObsidianTNT"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlock(MekanismBlocks.BoundingBlock), "BoundingBlock"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockGasTank(MekanismBlocks.GasTank), "GasTank"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockCardboardBox(MekanismBlocks.CardboardBox), "CardboardBox"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockGlowPanel(MekanismBlocks.GlowPanel), "GlowPanel"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockPlastic(MekanismBlocks.PlasticBlock), "PlasticBlock"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockPlastic(MekanismBlocks.SlickPlasticBlock), "SlickPlasticBlock"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockPlastic(MekanismBlocks.GlowPlasticBlock), "GlowPlasticBlock"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockPlastic(MekanismBlocks.ReinforcedPlasticBlock), "ReinforcedPlasticBlock"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockPlastic(MekanismBlocks.RoadPlasticBlock), "RoadPlasticBlock"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlockPlastic(MekanismBlocks.PlasticFence), "PlasticFence"));
        registry.register((IForgeRegistryEntry)MekanismItems.init((Item)new ItemBlock(MekanismBlocks.SaltBlock), "SaltBlock"));
    }
    
    public static Block init(final Block block, final String name) {
        return (Block)block.func_149663_c(name).setRegistryName(new ResourceLocation("mekanism", name));
    }
    
    static {
        MekanismBlocks.BasicBlock = BlockBasic.getBlockBasic(BlockStateBasic.BasicBlock.BASIC_BLOCK_1);
        MekanismBlocks.BasicBlock2 = BlockBasic.getBlockBasic(BlockStateBasic.BasicBlock.BASIC_BLOCK_2);
        MekanismBlocks.MachineBlock = (Block)BlockMachine.getBlockMachine(BlockStateMachine.MachineBlock.MACHINE_BLOCK_1);
        MekanismBlocks.MachineBlock2 = (Block)BlockMachine.getBlockMachine(BlockStateMachine.MachineBlock.MACHINE_BLOCK_2);
        MekanismBlocks.MachineBlock3 = (Block)BlockMachine.getBlockMachine(BlockStateMachine.MachineBlock.MACHINE_BLOCK_3);
        MekanismBlocks.OreBlock = new BlockOre();
        MekanismBlocks.ObsidianTNT = new BlockObsidianTNT().func_149647_a((CreativeTabs)Mekanism.tabMekanism);
        MekanismBlocks.EnergyCube = (Block)new BlockEnergyCube();
        MekanismBlocks.Transmitter = new BlockTransmitter();
        MekanismBlocks.BoundingBlock = new BlockBounding();
        MekanismBlocks.GasTank = (Block)new BlockGasTank();
        MekanismBlocks.CardboardBox = (Block)new BlockCardboardBox();
        MekanismBlocks.GlowPanel = new BlockGlowPanel();
        MekanismBlocks.PlasticBlock = new BlockPlastic(BlockStatePlastic.PlasticBlockType.PLASTIC);
        MekanismBlocks.SlickPlasticBlock = new BlockPlastic(BlockStatePlastic.PlasticBlockType.SLICK);
        MekanismBlocks.GlowPlasticBlock = new BlockPlastic(BlockStatePlastic.PlasticBlockType.GLOW);
        MekanismBlocks.ReinforcedPlasticBlock = new BlockPlastic(BlockStatePlastic.PlasticBlockType.REINFORCED);
        MekanismBlocks.RoadPlasticBlock = new BlockPlastic(BlockStatePlastic.PlasticBlockType.ROAD);
        MekanismBlocks.PlasticFence = (Block)new BlockPlasticFence();
        MekanismBlocks.SaltBlock = new BlockSalt();
    }
}
