// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.lib.network;

import net.bdew.lib.recipes.gencfg.ConfigSection$;
import net.bdew.lib.recipes.gencfg.ConfigSection;

public final class NetworkSecurity$ extends ConfigSection
{
    public static final NetworkSecurity$ MODULE$;
    
    static {
        new NetworkSecurity$();
    }
    
    private Object readResolve() {
        return NetworkSecurity$.MODULE$;
    }
    
    private NetworkSecurity$() {
        super(ConfigSection$.MODULE$.$lessinit$greater$default$1());
        MODULE$ = this;
    }
}
