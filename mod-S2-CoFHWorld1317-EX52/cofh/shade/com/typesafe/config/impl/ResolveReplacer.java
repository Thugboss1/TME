// 
// Decompiled by Procyon v0.6.0
// 

package cofh.shade.com.typesafe.config.impl;

abstract class ResolveReplacer
{
    private volatile AbstractConfigValue replacement;
    static final ResolveReplacer cycleResolveReplacer;
    
    ResolveReplacer() {
        this.replacement = null;
    }
    
    final AbstractConfigValue replace(final ResolveContext context) throws AbstractConfigValue.NotPossibleToResolve {
        if (this.replacement == null) {
            this.replacement = this.makeReplacement(context);
        }
        return this.replacement;
    }
    
    protected abstract AbstractConfigValue makeReplacement(final ResolveContext p0) throws AbstractConfigValue.NotPossibleToResolve;
    
    static {
        cycleResolveReplacer = new ResolveReplacer() {
            @Override
            protected AbstractConfigValue makeReplacement(final ResolveContext context) throws AbstractConfigValue.NotPossibleToResolve {
                throw new AbstractConfigValue.NotPossibleToResolve(context);
            }
        };
    }
}
