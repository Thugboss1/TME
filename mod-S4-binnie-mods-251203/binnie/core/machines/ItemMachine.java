// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines;

import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraft.item.ItemBlock;

public class ItemMachine extends ItemBlock
{
    private final IBlockMachine associatedBlock;
    
    public ItemMachine(final Block block) {
        super(block);
        this.func_77656_e(0);
        this.func_77627_a(true);
        this.associatedBlock = (IBlockMachine)block;
        this.setRegistryName(block.getRegistryName());
    }
    
    public int func_77647_b(final int i) {
        return i;
    }
    
    public String func_77653_i(final ItemStack itemstack) {
        return this.associatedBlock.getMachineName(itemstack.func_77952_i());
    }
}
