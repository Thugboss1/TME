// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import net.minecraft.item.ItemStack;

public interface ISimpleFarmLogic
{
    ItemStack getIconItemStack();
    
    @Deprecated
    Iterable<IFarmable> getSeeds();
    
    String getName();
}
