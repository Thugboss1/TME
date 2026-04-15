// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe.transfer;

import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.client.Minecraft;

public interface IRecipeTransferError
{
    Type getType();
    
    void showError(final Minecraft p0, final int p1, final int p2, final IRecipeLayout p3, final int p4, final int p5);
    
    public enum Type
    {
        INTERNAL, 
        USER_FACING;
    }
}
