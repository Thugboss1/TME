// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.item;

import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import io.github.phantamanta44.libnine.block.state.VirtualState;
import io.github.phantamanta44.libnine.block.L9Block;
import io.github.phantamanta44.libnine.block.L9BlockStated;

public class L9ItemBlockStated extends L9ItemBlock
{
    private final L9BlockStated block;
    
    public L9ItemBlockStated(final L9BlockStated block) {
        super(block);
        this.block = block;
        this.func_77627_a(true);
    }
    
    public String getModelName(final VirtualState state) {
        return this.getBlock().getInternalName();
    }
    
    public L9BlockStated getBlock() {
        return this.block;
    }
    
    public int func_77647_b(final int damage) {
        return damage;
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + stack.func_77960_j();
    }
}
