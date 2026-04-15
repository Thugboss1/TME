// 
// Decompiled by Procyon v0.6.0
// 

package appeng.util;

import net.minecraft.block.BlockAir;
import net.minecraft.block.Block;
import java.util.ArrayList;
import net.minecraft.item.ItemStack;
import java.util.List;
import net.minecraft.block.state.IBlockState;

public class InWorldToolOperationResult
{
    private final IBlockState blockState;
    private final List<ItemStack> drops;
    
    public InWorldToolOperationResult() {
        this.blockState = null;
        this.drops = null;
    }
    
    public InWorldToolOperationResult(final IBlockState block, final List<ItemStack> drops) {
        this.blockState = block;
        this.drops = drops;
    }
    
    public InWorldToolOperationResult(final IBlockState block) {
        this.blockState = block;
        this.drops = null;
    }
    
    public static InWorldToolOperationResult getBlockOperationResult(final ItemStack[] items) {
        final List<ItemStack> temp = new ArrayList<ItemStack>();
        IBlockState b = null;
        for (final ItemStack l : items) {
            Label_0077: {
                if (b == null) {
                    final Block bl = Block.func_149634_a(l.func_77973_b());
                    if (bl != null && !(bl instanceof BlockAir)) {
                        b = bl.func_176223_P();
                        break Label_0077;
                    }
                }
                temp.add(l);
            }
        }
        return new InWorldToolOperationResult(b, temp);
    }
    
    public IBlockState getBlockState() {
        return this.blockState;
    }
    
    public List<ItemStack> getDrops() {
        return this.drops;
    }
}
