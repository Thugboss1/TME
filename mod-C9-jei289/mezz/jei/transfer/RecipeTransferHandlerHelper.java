// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.transfer;

import java.util.Collection;
import mezz.jei.util.ErrorUtil;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;

public class RecipeTransferHandlerHelper implements IRecipeTransferHandlerHelper
{
    @Override
    public IRecipeTransferError createInternalError() {
        return RecipeTransferErrorInternal.INSTANCE;
    }
    
    @Override
    public IRecipeTransferError createUserErrorWithTooltip(final String tooltipMessage) {
        ErrorUtil.checkNotNull(tooltipMessage, "tooltipMessage");
        return new RecipeTransferErrorTooltip(tooltipMessage);
    }
    
    @Override
    public IRecipeTransferError createUserErrorForSlots(final String tooltipMessage, final Collection<Integer> missingItemSlots) {
        ErrorUtil.checkNotNull(tooltipMessage, "tooltipMessage");
        ErrorUtil.checkNotEmpty(missingItemSlots, "missingItemSlots");
        return new RecipeTransferErrorSlots(tooltipMessage, missingItemSlots);
    }
}
