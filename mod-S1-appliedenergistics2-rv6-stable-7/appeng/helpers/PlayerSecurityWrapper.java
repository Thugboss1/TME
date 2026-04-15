// 
// Decompiled by Procyon v0.6.0
// 

package appeng.helpers;

import appeng.api.config.SecurityPermissions;
import java.util.EnumSet;
import java.util.Map;
import appeng.api.networking.security.ISecurityRegistry;

public class PlayerSecurityWrapper implements ISecurityRegistry
{
    private final Map<Integer, EnumSet<SecurityPermissions>> target;
    
    public PlayerSecurityWrapper(final Map<Integer, EnumSet<SecurityPermissions>> playerPerms) {
        this.target = playerPerms;
    }
    
    @Override
    public void addPlayer(final int playerID, final EnumSet<SecurityPermissions> permissions) {
        this.target.put(playerID, permissions);
    }
}
