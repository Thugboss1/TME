// 
// Decompiled by Procyon v0.6.0
// 

package thaumicenergistics.definitions;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import java.util.function.Function;
import net.minecraft.item.ItemBlock;
import java.util.Optional;
import net.minecraft.item.Item;
import net.minecraft.block.Block;
import appeng.api.definitions.IBlockDefinition;

public class ThEBlockDefinition extends ThEItemDefinition implements IBlockDefinition
{
    private Block block;
    
    public ThEBlockDefinition(final Block block, final Item item) {
        super(item);
        this.block = block;
    }
    
    public Optional<Block> maybeBlock() {
        return Optional.of(this.block);
    }
    
    public Optional<ItemBlock> maybeItemBlock() {
        return this.maybeBlock().map((Function<? super Block, ? extends ItemBlock>)ItemBlock::new);
    }
    
    @Override
    public Optional<ItemStack> maybeStack(final int i) {
        return this.maybeBlock().map(block -> new ItemStack(block, i));
    }
    
    public boolean isSameAs(final IBlockAccess world, final BlockPos pos) {
        return this.maybeBlock().isPresent() && world.func_180495_p(pos).func_177230_c() == this.maybeBlock().get();
    }
}
