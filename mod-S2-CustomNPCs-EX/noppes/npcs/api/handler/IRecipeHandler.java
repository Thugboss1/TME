// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.handler;

import net.minecraft.item.ItemStack;
import noppes.npcs.api.handler.data.IRecipe;
import java.util.List;

public interface IRecipeHandler
{
    List<IRecipe> getGlobalList();
    
    List<IRecipe> getCarpentryList();
    
    IRecipe addRecipe(final String p0, final boolean p1, final ItemStack p2, final Object... p3);
    
    IRecipe addRecipe(final String p0, final boolean p1, final ItemStack p2, final int p3, final int p4, final ItemStack... p5);
    
    IRecipe delete(final int p0);
}
