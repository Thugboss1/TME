// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;

public interface IFilterRule
{
    boolean isValid(final ItemStack p0, final IFilterData p1);
    
    @Nullable
    default String getRootUID() {
        return null;
    }
}
