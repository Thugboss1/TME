// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;

public interface IFruitBearer
{
    boolean hasFruit();
    
    IFruitFamily getFruitFamily();
    
    NonNullList<ItemStack> pickFruit(final ItemStack p0);
    
    float getRipeness();
    
    void addRipeness(final float p0);
}
