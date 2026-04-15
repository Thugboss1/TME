// 
// Decompiled by Procyon v0.6.0
// 

package appeng.bootstrap;

import appeng.api.definitions.IBlockDefinition;
import net.minecraft.item.ItemBlock;
import java.util.function.Function;
import appeng.bootstrap.definitions.TileEntityDefinition;
import appeng.core.features.AEFeature;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import java.util.function.BiFunction;

public interface IBlockBuilder
{
    IBlockBuilder bootstrap(final BiFunction<Block, Item, IBootstrapComponent> p0);
    
    IBlockBuilder features(final AEFeature... p0);
    
    IBlockBuilder addFeatures(final AEFeature... p0);
    
    IBlockBuilder rendering(final BlockRenderingCustomizer p0);
    
    IBlockBuilder tileEntity(final TileEntityDefinition p0);
    
    IBlockBuilder disableItem();
    
    IBlockBuilder useCustomItemModel();
    
    IBlockBuilder item(final Function<Block, ItemBlock> p0);
    
     <T extends IBlockDefinition> T build();
}
