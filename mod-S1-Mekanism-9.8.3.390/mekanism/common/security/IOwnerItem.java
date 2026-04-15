// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.security;

import java.util.UUID;
import net.minecraft.item.ItemStack;

public interface IOwnerItem
{
    UUID getOwnerUUID(final ItemStack p0);
    
    void setOwnerUUID(final ItemStack p0, final UUID p1);
    
    boolean hasOwner(final ItemStack p0);
}
