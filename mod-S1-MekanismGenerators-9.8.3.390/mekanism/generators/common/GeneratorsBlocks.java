// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.generators.common;

import mekanism.generators.common.block.BlockReactor;
import mekanism.generators.common.block.states.BlockStateReactor;
import mekanism.generators.common.block.BlockGenerator;
import mekanism.generators.common.block.states.BlockStateGenerator;
import net.minecraft.util.ResourceLocation;
import mekanism.generators.common.item.ItemBlockReactor;
import mekanism.generators.common.item.ItemBlockGenerator;
import net.minecraft.item.Item;
import net.minecraftforge.registries.IForgeRegistryEntry;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraft.block.Block;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("mekanismgenerators")
public class GeneratorsBlocks
{
    public static final Block Generator;
    public static final Block Reactor;
    public static final Block ReactorGlass;
    
    public static void registerBlocks(final IForgeRegistry<Block> registry) {
        registry.register((IForgeRegistryEntry)init(GeneratorsBlocks.Generator, "Generator"));
        registry.register((IForgeRegistryEntry)init(GeneratorsBlocks.Reactor, "Reactor"));
        registry.register((IForgeRegistryEntry)init(GeneratorsBlocks.ReactorGlass, "ReactorGlass"));
    }
    
    public static void registerItemBlocks(final IForgeRegistry<Item> registry) {
        registry.register((IForgeRegistryEntry)GeneratorsItems.init((Item)new ItemBlockGenerator(GeneratorsBlocks.Generator), "Generator"));
        registry.register((IForgeRegistryEntry)GeneratorsItems.init((Item)new ItemBlockReactor(GeneratorsBlocks.Reactor), "Reactor"));
        registry.register((IForgeRegistryEntry)GeneratorsItems.init((Item)new ItemBlockReactor(GeneratorsBlocks.ReactorGlass), "ReactorGlass"));
    }
    
    public static Block init(final Block block, final String name) {
        return (Block)block.func_149663_c(name).setRegistryName(new ResourceLocation("mekanismgenerators", name));
    }
    
    static {
        Generator = (Block)BlockGenerator.getGeneratorBlock(BlockStateGenerator.GeneratorBlock.GENERATOR_BLOCK_1);
        Reactor = BlockReactor.getReactorBlock(BlockStateReactor.ReactorBlock.REACTOR_BLOCK);
        ReactorGlass = BlockReactor.getReactorBlock(BlockStateReactor.ReactorBlock.REACTOR_GLASS);
    }
}
