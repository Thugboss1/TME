// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.api.util;

import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;

public class BlockInfo
{
    public Block block;
    public int meta;
    
    public BlockInfo(final Block b, final int j) {
        this.block = b;
        this.meta = j;
    }
    
    public static BlockInfo get(final ItemStack stack) {
        return new BlockInfo(Block.func_149634_a(stack.func_77973_b()), stack.func_77952_i());
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof BlockInfo && ((BlockInfo)obj).block == this.block && ((BlockInfo)obj).meta == this.meta;
    }
    
    @Override
    public int hashCode() {
        int code = 1;
        code = 31 * code + this.block.func_149739_a().hashCode();
        code = 31 * code + this.meta;
        return code;
    }
}
