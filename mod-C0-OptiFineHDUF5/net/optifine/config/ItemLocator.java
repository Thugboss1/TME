// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.config;

public class ItemLocator implements IObjectLocator
{
    @Override
    public Object getObject(final nf loc) {
        final ain item = ain.b(loc.toString());
        return item;
    }
}
