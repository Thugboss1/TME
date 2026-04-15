// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.features;

import net.minecraftforge.common.capabilities.Capability;
import javax.annotation.Nullable;
import appeng.api.config.TunnelType;
import javax.annotation.Nonnull;
import net.minecraft.item.ItemStack;

public interface IP2PTunnelRegistry
{
    void addNewAttunement(@Nonnull final ItemStack p0, @Nullable final TunnelType p1);
    
    void addNewAttunement(@Nonnull final String p0, @Nullable final TunnelType p1);
    
    void addNewAttunement(@Nonnull final Capability<?> p0, @Nullable final TunnelType p1);
    
    @Nonnull
    TunnelType getTunnelTypeByItem(final ItemStack p0);
}
