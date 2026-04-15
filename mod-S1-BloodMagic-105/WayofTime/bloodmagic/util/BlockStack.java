// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.util;

import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;

@Deprecated
public class BlockStack
{
    private final Block block;
    private final int meta;
    private final IBlockState state;
    
    public BlockStack(final Block block, final int meta) {
        this.block = block;
        this.meta = meta;
        this.state = block.func_176203_a(meta);
    }
    
    public BlockStack(final Block block) {
        this(block, 0);
    }
    
    public ItemStack getItemStack() {
        return new ItemStack(this.block, 1, this.meta);
    }
    
    public Block getBlock() {
        return this.block;
    }
    
    public int getMeta() {
        return this.meta;
    }
    
    public IBlockState getState() {
        return this.state;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof BlockStack)) {
            return false;
        }
        final BlockStack that = (BlockStack)o;
        return this.meta == that.meta && ((this.block != null) ? this.block.equals(that.block) : (that.block == null));
    }
    
    @Override
    public int hashCode() {
        int result = (this.block != null) ? this.block.hashCode() : 0;
        result = 31 * result + this.meta;
        return result;
    }
    
    @Override
    public String toString() {
        return this.getBlock().getRegistryName() + ":" + this.getMeta();
    }
    
    public static BlockStack getStackFromPos(final World world, final BlockPos pos) {
        final IBlockState state = world.func_180495_p(pos);
        return new BlockStack(state.func_177230_c(), state.func_177230_c().func_176201_c(state));
    }
}
