// 
// Decompiled by Procyon v0.6.0
// 

package cofh.cofhworld.util;

import java.util.Collection;

public class IdentityLinkedHashList<E> extends LinkedHashList<E>
{
    private static final long serialVersionUID = 4893829808146776641L;
    
    public IdentityLinkedHashList() {
    }
    
    public IdentityLinkedHashList(final int size) {
        super(size);
    }
    
    public IdentityLinkedHashList(final Collection<E> col) {
        super(col);
    }
    
    @Override
    protected int hash(final Object o) {
        return System.identityHashCode(o);
    }
    
    @Override
    protected Entry seek(final Object obj, final int hash) {
        for (Entry entry = this.hashTable[hash & this.mask]; entry != null; entry = entry.nextInBucket) {
            if (obj == entry.key) {
                return entry;
            }
        }
        return null;
    }
    
    @Override
    public IdentityLinkedHashList<E> clone() {
        return new IdentityLinkedHashList<E>(this);
    }
}
