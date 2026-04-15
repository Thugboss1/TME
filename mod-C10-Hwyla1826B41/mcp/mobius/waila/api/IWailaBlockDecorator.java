// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.api;

import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IWailaBlockDecorator
{
    void decorateBlock(@Nonnull final ItemStack p0, @Nonnull final IWailaDataAccessor p1, @Nonnull final IWailaConfigHandler p2);
}
