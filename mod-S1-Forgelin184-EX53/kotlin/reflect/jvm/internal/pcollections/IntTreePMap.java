// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.pcollections;

final class IntTreePMap<V>
{
    private static final IntTreePMap<Object> EMPTY;
    private final IntTree<V> root;
    
    public static <V> IntTreePMap<V> empty() {
        return (IntTreePMap<V>)IntTreePMap.EMPTY;
    }
    
    private IntTreePMap(final IntTree<V> root) {
        this.root = root;
    }
    
    private IntTreePMap<V> withRoot(final IntTree<V> root) {
        if (root == this.root) {
            return this;
        }
        return new IntTreePMap<V>(root);
    }
    
    public V get(final int key) {
        return this.root.get(key);
    }
    
    public IntTreePMap<V> plus(final int key, final V value) {
        return this.withRoot(this.root.plus(key, value));
    }
    
    public IntTreePMap<V> minus(final int key) {
        return this.withRoot(this.root.minus(key));
    }
    
    static {
        EMPTY = new IntTreePMap<Object>(IntTree.EMPTYNODE);
    }
}
