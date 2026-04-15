// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.definitions;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import java.util.Optional;

public interface IBlockDefinition extends IItemDefinition
{
    Optional<Block> maybeBlock();
    
    Optional<ItemBlock> maybeItemBlock();
    
    boolean isSameAs(final IBlockAccess p0, final BlockPos p1);
}
