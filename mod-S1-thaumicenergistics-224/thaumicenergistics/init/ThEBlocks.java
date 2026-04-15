// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.init;

import java.util.ArrayList;
import thaumicenergistics.tile.TileInfusionProvider;
import thaumicenergistics.block.BlockInfusionProvider;
import thaumicenergistics.definitions.ThETileDefinition;
import net.minecraft.tileentity.TileEntity;
import thaumicenergistics.definitions.ThEBlockDefinition;
import appeng.api.definitions.IBlockDefinition;
import thaumicenergistics.client.render.IThEModel;
import net.minecraftforge.client.event.ModelRegistryEvent;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.Item;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.registries.IForgeRegistryEntry;
import thaumicenergistics.ThaumicEnergistics;
import net.minecraft.block.Block;
import net.minecraftforge.event.RegistryEvent;
import appeng.api.definitions.ITileDefinition;
import thaumicenergistics.block.BlockBase;
import java.util.List;
import net.minecraftforge.fml.common.Mod;
import thaumicenergistics.api.IThEBlocks;

@Mod.EventBusSubscriber
public class ThEBlocks implements IThEBlocks
{
    public static List<BlockBase> BLOCKS;
    private ITileDefinition infusionProvider;
    
    @SubscribeEvent
    public static void registerBlocks(final RegistryEvent.Register<Block> event) {
        ThaumicEnergistics.LOGGER.info("Registering Blocks");
        event.getRegistry().registerAll((IForgeRegistryEntry[])ThEBlocks.BLOCKS.toArray((IForgeRegistryEntry[])new BlockBase[0]));
        ThEBlocks.BLOCKS.forEach(BlockBase::registerTileEntity);
    }
    
    @SubscribeEvent
    public static void registerItemBlocks(final RegistryEvent.Register<Item> event) {
        ThaumicEnergistics.LOGGER.info("Registering ItemBlocks");
        ThEBlocks.BLOCKS.forEach(block -> event.getRegistry().register(new ItemBlock((Block)block).setRegistryName(block.getRegistryName())));
    }
    
    @SubscribeEvent
    public static void registerModels(final ModelRegistryEvent event) {
        ThEBlocks.BLOCKS.forEach(block -> {
            if (block instanceof IThEModel) {
                ((IThEModel)block).initModel();
            }
        });
    }
    
    private static IBlockDefinition createBlock(final BlockBase block) {
        ThEBlocks.BLOCKS.add(block);
        return (IBlockDefinition)new ThEBlockDefinition(block, (Item)new ItemBlock((Block)block));
    }
    
    private static ITileDefinition createTile(final BlockBase block, final Class<? extends TileEntity> tile) {
        ThEBlocks.BLOCKS.add(block);
        return (ITileDefinition)new ThETileDefinition(tile, block, (Item)new ItemBlock((Block)block));
    }
    
    public ThEBlocks() {
        this.infusionProvider = createTile(new BlockInfusionProvider("infusion_provider"), TileInfusionProvider.class);
    }
    
    @Override
    public ITileDefinition infusionProvider() {
        return this.infusionProvider;
    }
    
    static {
        ThEBlocks.BLOCKS = new ArrayList<BlockBase>();
    }
}
