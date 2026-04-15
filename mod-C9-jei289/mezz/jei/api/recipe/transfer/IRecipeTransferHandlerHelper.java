// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe.transfer;

import java.util.Collection;

public interface IRecipeTransferHandlerHelper
{
    IRecipeTransferError createInternalError();
    
    IRecipeTransferError createUserErrorWithTooltip(final String p0);
    
    IRecipeTransferError createUserErrorForSlots(final String p0, final Collection<Integer> p1);
}
