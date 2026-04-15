// 
// Decompiled by Procyon v0.6.0
// 

package appeng.core.features;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import com.google.common.base.Preconditions;
import net.minecraft.item.ItemStack;
import java.util.function.Function;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.block.Block;
import java.util.Optional;
import appeng.api.definitions.IBlockDefinition;

public class BlockDefinition extends ItemDefinition implements IBlockDefinition
{
    private final Optional<Block> block;
    
    public BlockDefinition(final String registryName, final Block block, final ItemBlock item) {
        super(registryName, (Item)item);
        this.block = Optional.ofNullable(block);
    }
    
    @Override
    public final Optional<Block> maybeBlock() {
        return this.block;
    }
    
    @Override
    public final Optional<ItemBlock> maybeItemBlock() {
        return this.block.map((Function<? super Block, ? extends ItemBlock>)ItemBlock::new);
    }
    
    @Override
    public final Optional<ItemStack> maybeStack(final int stackSize) {
        Preconditions.checkArgument(stackSize > 0);
        return this.block.map(b -> new ItemStack(b, stackSize));
    }
    
    @Override
    public final boolean isSameAs(final IBlockAccess world, final BlockPos pos) {
        return this.block.isPresent() && world.func_180495_p(pos).func_177230_c() == this.block.get();
    }
}
