// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packagedauto.api;

import net.minecraft.item.ItemStack;
import java.util.List;

public interface IPackagePattern
{
    IRecipeInfo getRecipeInfo();
    
    int getIndex();
    
    List<ItemStack> getInputs();
    
    ItemStack getOutput();
}
