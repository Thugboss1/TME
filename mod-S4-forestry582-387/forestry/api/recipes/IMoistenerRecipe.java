// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import net.minecraft.item.ItemStack;

public interface IMoistenerRecipe extends IForestryRecipe
{
    int getTimePerItem();
    
    ItemStack getResource();
    
    ItemStack getProduct();
}
