// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.api.recipe.transfer;

import net.minecraft.inventory.Slot;
import java.util.List;
import net.minecraft.inventory.Container;

public interface IRecipeTransferInfo<C extends Container>
{
    Class<C> getContainerClass();
    
    String getRecipeCategoryUid();
    
    boolean canHandle(final C p0);
    
    List<Slot> getRecipeSlots(final C p0);
    
    List<Slot> getInventorySlots(final C p0);
    
    default boolean requireCompleteSets() {
        return true;
    }
}
