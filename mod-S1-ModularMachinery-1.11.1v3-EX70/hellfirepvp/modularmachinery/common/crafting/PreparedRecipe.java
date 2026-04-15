// 
// Decompiled by Procyon v0.6.0
// 

package hellfirepvp.modularmachinery.common.crafting;

import hellfirepvp.modularmachinery.common.crafting.helper.ComponentRequirement;
import java.util.List;
import net.minecraft.util.ResourceLocation;

public interface PreparedRecipe
{
    String getFilePath();
    
    ResourceLocation getRecipeRegistryName();
    
    ResourceLocation getAssociatedMachineName();
    
    int getTotalProcessingTickTime();
    
    int getPriority();
    
    default boolean voidPerTickFailure() {
        return false;
    }
    
    List<ComponentRequirement> getComponents();
}
