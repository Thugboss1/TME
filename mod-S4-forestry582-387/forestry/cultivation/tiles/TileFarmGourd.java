// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.tiles;

import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TileFarmGourd extends TilePlanter
{
    public TileFarmGourd() {
        super("farmGourd");
    }
    
    @Override
    public NonNullList<ItemStack> createGermlingStacks() {
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public NonNullList<ItemStack> createResourceStacks() {
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public NonNullList<ItemStack> createProductionStacks() {
        return this.createList(new ItemStack(Blocks.field_150440_ba), new ItemStack(Blocks.field_150423_aK), new ItemStack(Blocks.field_150423_aK), new ItemStack(Blocks.field_150440_ba));
    }
}
