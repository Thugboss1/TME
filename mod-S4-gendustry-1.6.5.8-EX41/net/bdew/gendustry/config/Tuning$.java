// 
// Decompiled by Procyon v0.6.0
// 

package net.bdew.gendustry.config;

import net.bdew.lib.recipes.gencfg.ConfigSection$;
import net.bdew.lib.recipes.gencfg.ConfigSection;

public final class Tuning$ extends ConfigSection
{
    public static final Tuning$ MODULE$;
    
    static {
        new Tuning$();
    }
    
    private Object readResolve() {
        return Tuning$.MODULE$;
    }
    
    private Tuning$() {
        super(ConfigSection$.MODULE$.$lessinit$greater$default$1());
        MODULE$ = this;
    }
}
