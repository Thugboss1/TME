// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.apiculture;

import net.minecraft.item.ItemStack;

public interface IHiveFrame
{
    ItemStack frameUsed(final IBeeHousing p0, final ItemStack p1, final IBee p2, final int p3);
    
    default IBeeModifier getBeeModifier(final ItemStack frame) {
        return this.getBeeModifier();
    }
    
    @Deprecated
    IBeeModifier getBeeModifier();
}
