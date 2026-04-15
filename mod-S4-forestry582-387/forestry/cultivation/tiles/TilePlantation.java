// 
// Decompiled by Procyon v0.6.0
// 

package forestry.cultivation.tiles;

import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public class TilePlantation extends TilePlanter
{
    public TilePlantation() {
        super("farmRubber");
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
        return (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
}
