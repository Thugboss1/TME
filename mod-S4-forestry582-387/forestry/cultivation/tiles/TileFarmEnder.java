// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.tiles;

import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TileFarmEnder extends TilePlanter
{
    public TileFarmEnder() {
        super("farmEnder");
    }
    
    @Override
    public NonNullList<ItemStack> createGermlingStacks() {
        return this.createList(new ItemStack(Blocks.field_185766_cS), new ItemStack(Blocks.field_185766_cS), new ItemStack(Blocks.field_185766_cS), new ItemStack(Blocks.field_185766_cS));
    }
    
    @Override
    public NonNullList<ItemStack> createResourceStacks() {
        return this.createList(new ItemStack(Blocks.field_150377_bs), new ItemStack(Blocks.field_150377_bs), new ItemStack(Blocks.field_150377_bs), new ItemStack(Blocks.field_150377_bs));
    }
    
    @Override
    public NonNullList<ItemStack> createProductionStacks() {
        return this.createList(new ItemStack(Blocks.field_185766_cS), new ItemStack(Items.field_185161_cS), new ItemStack(Items.field_185161_cS), new ItemStack(Blocks.field_185766_cS));
    }
}
