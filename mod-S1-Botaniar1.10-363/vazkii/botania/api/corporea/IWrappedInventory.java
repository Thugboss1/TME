// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.corporea;

import net.minecraft.item.ItemStack;
import java.util.List;

public interface IWrappedInventory
{
    InvWithLocation getWrappedObject();
    
    List<ItemStack> countItems(final CorporeaRequest p0);
    
    ICorporeaSpark getSpark();
    
    List<ItemStack> extractItems(final CorporeaRequest p0);
}
