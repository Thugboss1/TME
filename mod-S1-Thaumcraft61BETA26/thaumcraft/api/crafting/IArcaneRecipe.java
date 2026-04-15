// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.api.crafting;

import thaumcraft.api.aspects.AspectList;
import net.minecraft.item.crafting.IRecipe;

public interface IArcaneRecipe extends IRecipe
{
    int getVis();
    
    String getResearch();
    
    AspectList getCrystals();
}
