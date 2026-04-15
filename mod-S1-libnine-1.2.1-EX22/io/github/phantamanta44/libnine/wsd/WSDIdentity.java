// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.wsd;

public class WSDIdentity<T extends L9WSD> implements IWSDIdentity<T>
{
    private final String id;
    private final Class<T> type;
    
    public WSDIdentity(final String id, final Class<T> type) {
        this.id = id;
        this.type = type;
    }
    
    @Override
    public String getIdentifier() {
        return this.id;
    }
    
    @Override
    public Class<T> getType() {
        return this.type;
    }
    
    @Override
    public String getPrefix() {
        return "wsd";
    }
    
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o instanceof WSDIdentity && ((WSDIdentity)o).id.equals(this.id);
    }
}
