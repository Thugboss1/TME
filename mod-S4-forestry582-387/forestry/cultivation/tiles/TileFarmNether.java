// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.tiles;

import net.minecraft.init.Blocks;
import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TileFarmNether extends TilePlanter
{
    public TileFarmNether() {
        super("farmInfernal");
    }
    
    @Override
    public NonNullList<ItemStack> createGermlingStacks() {
        return this.createList(new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151075_bm));
    }
    
    @Override
    public NonNullList<ItemStack> createResourceStacks() {
        return this.createList(new ItemStack(Blocks.field_150425_aM), new ItemStack(Blocks.field_150425_aM), new ItemStack(Blocks.field_150425_aM), new ItemStack(Blocks.field_150425_aM));
    }
    
    @Override
    public NonNullList<ItemStack> createProductionStacks() {
        return this.createList(new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151075_bm), new ItemStack(Items.field_151075_bm));
    }
}
