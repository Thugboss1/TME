// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util;

public class FinalIDObject implements IWithID
{
    private final String id;
    
    public FinalIDObject(final String _id, final int flags) {
        this.id = StringUtils.getID(_id, flags);
    }
    
    public FinalIDObject(final String id) {
        this(id, 14);
    }
    
    @Override
    public final String getId() {
        return this.id;
    }
    
    @Override
    public String toString() {
        return this.id;
    }
    
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof IWithID && this.id.equals(((IWithID)o).getId()));
    }
}
