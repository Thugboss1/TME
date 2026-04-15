// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.render.connected;

import net.minecraft.util.math.Vec3i;
import scala.collection.immutable.Map;
import net.bdew.lib.property.SimpleUnlistedProperty;

public final class ConnectionsProperty$ extends SimpleUnlistedProperty<Map<Vec3i, Object>>
{
    public static final ConnectionsProperty$ MODULE$;
    
    static {
        new ConnectionsProperty$();
    }
    
    private ConnectionsProperty$() {
        super("connections", Map.class);
        MODULE$ = this;
    }
}
