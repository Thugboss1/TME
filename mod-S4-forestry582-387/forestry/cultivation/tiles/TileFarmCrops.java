// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.tiles;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TileFarmCrops extends TilePlanter
{
    public TileFarmCrops() {
        super("farmCrops");
    }
    
    @Override
    public NonNullList<ItemStack> createGermlingStacks() {
        return this.createList(new ItemStack(Items.field_151014_N), new ItemStack(Items.field_151174_bG), new ItemStack(Items.field_151172_bF), new ItemStack(Items.field_185163_cU));
    }
    
    @Override
    public NonNullList<ItemStack> createResourceStacks() {
        return this.createList(new ItemStack(Blocks.field_150346_d), new ItemStack(Blocks.field_150346_d), new ItemStack(Blocks.field_150346_d), new ItemStack(Blocks.field_150346_d));
    }
    
    @Override
    public NonNullList<ItemStack> createProductionStacks() {
        return this.createList(new ItemStack(Items.field_151015_O), new ItemStack(Items.field_151174_bG), new ItemStack(Items.field_151172_bF), new ItemStack(Items.field_185164_cV));
    }
}
