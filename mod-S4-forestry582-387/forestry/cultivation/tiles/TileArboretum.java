// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.tiles;

import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TileArboretum extends TilePlanter
{
    public TileArboretum() {
        super("farmArboreal");
    }
    
    @Override
    public NonNullList<ItemStack> createGermlingStacks() {
        return this.createList(new ItemStack(Blocks.field_150345_g), new ItemStack(Blocks.field_150345_g, 1, 2), new ItemStack(Blocks.field_150345_g, 1, 2), new ItemStack(Blocks.field_150345_g));
    }
    
    @Override
    public NonNullList<ItemStack> createResourceStacks() {
        return this.createList(new ItemStack(Blocks.field_150346_d), new ItemStack(Blocks.field_150346_d), new ItemStack(Blocks.field_150346_d), new ItemStack(Blocks.field_150346_d));
    }
    
    @Override
    public NonNullList<ItemStack> createProductionStacks() {
        return this.createList(new ItemStack(Blocks.field_150364_r), new ItemStack(Items.field_151034_e), new ItemStack(Items.field_151034_e), new ItemStack(Blocks.field_150364_r));
    }
}
