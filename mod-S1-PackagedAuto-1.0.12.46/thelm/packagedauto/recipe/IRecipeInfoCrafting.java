// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.recipe;

import java.util.Collections;
import java.util.List;
import net.minecraft.inventory.InventoryCrafting;
import net.minecraft.item.crafting.IRecipe;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.api.IRecipeInfo;

public interface IRecipeInfoCrafting extends IRecipeInfo
{
    ItemStack getOutput();
    
    IRecipe getRecipe();
    
    InventoryCrafting getMatrix();
    
    List<ItemStack> getRemainingItems();
    
    default List<ItemStack> getOutputs() {
        return Collections.singletonList(this.getOutput());
    }
}
