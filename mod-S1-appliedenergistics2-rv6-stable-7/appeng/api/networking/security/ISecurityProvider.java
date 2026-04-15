// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.networking.security;

import appeng.api.config.SecurityPermissions;
import java.util.EnumSet;
import java.util.Map;

public interface ISecurityProvider
{
    long getSecurityKey();
    
    void readPermissions(final Map<Integer, EnumSet<SecurityPermissions>> p0);
    
    boolean isSecurityEnabled();
    
    int getOwner();
}
