// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe.transfer;

import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import mezz.jei.api.gui.IRecipeLayout;
import net.minecraft.inventory.Container;

public interface IRecipeTransferHandler<C extends Container>
{
    Class<C> getContainerClass();
    
    @Nullable
    IRecipeTransferError transferRecipe(final C p0, final IRecipeLayout p1, final EntityPlayer p2, final boolean p3, final boolean p4);
}
