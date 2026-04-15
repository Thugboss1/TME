// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import javax.annotation.Nonnegative;
import javax.annotation.Nonnull;
import net.minecraft.item.Item;

public interface IChargerRegistry
{
    @Nonnegative
    double getChargeRate(@Nonnull final Item p0);
    
    void addChargeRate(@Nonnull final Item p0, @Nonnegative final double p1);
    
    void removeChargeRate(@Nonnull final Item p0);
}
