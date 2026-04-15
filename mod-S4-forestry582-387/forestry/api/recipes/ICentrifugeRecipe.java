// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.recipes;

import java.util.Map;
import net.minecraft.util.NonNullList;
import java.util.Random;
import net.minecraft.item.ItemStack;

public interface ICentrifugeRecipe extends IForestryRecipe
{
    ItemStack getInput();
    
    int getProcessingTime();
    
    NonNullList<ItemStack> getProducts(final Random p0);
    
    Map<ItemStack, Float> getAllProducts();
}
