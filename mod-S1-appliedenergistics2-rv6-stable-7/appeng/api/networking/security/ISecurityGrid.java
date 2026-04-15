// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.security;

import javax.annotation.Nonnegative;
import appeng.api.config.SecurityPermissions;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import appeng.api.networking.IGridCache;

public interface ISecurityGrid extends IGridCache
{
    boolean isAvailable();
    
    boolean hasPermission(@Nonnull final EntityPlayer p0, @Nonnull final SecurityPermissions p1);
    
    boolean hasPermission(@Nonnegative final int p0, @Nonnull final SecurityPermissions p1);
    
    int getOwner();
}
