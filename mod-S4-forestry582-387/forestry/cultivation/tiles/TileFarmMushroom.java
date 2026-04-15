// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.tiles;

import net.minecraft.block.Block;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TileFarmMushroom extends TilePlanter
{
    public TileFarmMushroom() {
        super("farmShroom");
    }
    
    @Override
    public NonNullList<ItemStack> createGermlingStacks() {
        return this.createList(new ItemStack((Block)Blocks.field_150337_Q), new ItemStack((Block)Blocks.field_150338_P), new ItemStack((Block)Blocks.field_150338_P), new ItemStack((Block)Blocks.field_150337_Q));
    }
    
    @Override
    public NonNullList<ItemStack> createResourceStacks() {
        return this.createList(new ItemStack((Block)Blocks.field_150391_bh), new ItemStack(Blocks.field_150346_d, 1, 2), new ItemStack(Blocks.field_150346_d, 1, 2), new ItemStack((Block)Blocks.field_150391_bh));
    }
    
    @Override
    public NonNullList<ItemStack> createProductionStacks() {
        return this.createList(new ItemStack((Block)Blocks.field_150337_Q), new ItemStack((Block)Blocks.field_150338_P), new ItemStack((Block)Blocks.field_150338_P), new ItemStack((Block)Blocks.field_150337_Q));
    }
}
