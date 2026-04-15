// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.food;

import net.minecraft.util.NonNullList;
import net.minecraft.item.ItemStack;

public interface IInfuserManager
{
    void addMixture(final int p0, final ItemStack p1, final IBeverageEffect p2);
    
    void addMixture(final int p0, final NonNullList<ItemStack> p1, final IBeverageEffect p2);
    
    ItemStack getSeasoned(final ItemStack p0, final NonNullList<ItemStack> p1);
    
    boolean hasMixtures(final NonNullList<ItemStack> p0);
    
    boolean isIngredient(final ItemStack p0);
    
    NonNullList<ItemStack> getRequired(final NonNullList<ItemStack> p0);
}
