// 
// Decompiled by Procyon v0.6.0
// 

package thelm.packageddraconic.recipe;

import java.util.Collections;
import com.brandon3055.draconicevolution.api.fusioncrafting.IFusionRecipe;
import java.util.List;
import net.minecraft.item.ItemStack;
import thelm.packagedauto.api.IRecipeInfo;

public interface IRecipeInfoFusion extends IRecipeInfo
{
    ItemStack getCoreInput();
    
    List<ItemStack> getInjectorInputs();
    
    ItemStack getOutput();
    
    int getTierRequired();
    
    long getEnergyRequired();
    
    IFusionRecipe getRecipe();
    
    default List<ItemStack> getOutputs() {
        return Collections.singletonList(this.getOutput());
    }
}
