// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.config;

public class EntityClassLocator implements IObjectLocator
{
    @Override
    public Object getObject(final nf loc) {
        final Class cls = vi.a(loc.toString());
        return cls;
    }
}
