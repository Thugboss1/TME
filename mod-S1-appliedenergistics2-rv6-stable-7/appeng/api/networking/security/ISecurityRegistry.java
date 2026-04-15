// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.security;

import javax.annotation.Nonnull;
import appeng.api.config.SecurityPermissions;
import java.util.EnumSet;

public interface ISecurityRegistry
{
    void addPlayer(final int p0, @Nonnull final EnumSet<SecurityPermissions> p1);
}
