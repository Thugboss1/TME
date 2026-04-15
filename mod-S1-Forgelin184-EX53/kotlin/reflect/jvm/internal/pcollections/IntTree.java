// 
// Decompiled by Procyon v0.6.0
// 

package kotlin.reflect.jvm.internal.pcollections;

final class IntTree<V>
{
    static final IntTree<Object> EMPTYNODE;
    private final long key;
    private final V value;
    private final IntTree<V> left;
    private final IntTree<V> right;
    private final int size;
    
    private IntTree() {
        this.size = 0;
        this.key = 0L;
        this.value = null;
        this.left = null;
        this.right = null;
    }
    
    private IntTree(final long key, final V value, final IntTree<V> left, final IntTree<V> right) {
        this.key = key;
        this.value = value;
        this.left = left;
        this.right = right;
        this.size = 1 + left.size + right.size;
    }
    
    private IntTree<V> withKey(final long newKey) {
        if (this.size == 0 || newKey == this.key) {
            return this;
        }
        return new IntTree<V>(newKey, this.value, this.left, this.right);
    }
    
    V get(final long key) {
        if (this.size == 0) {
            return null;
        }
        if (key < this.key) {
            return this.left.get(key - this.key);
        }
        if (key > this.key) {
            return this.right.get(key - this.key);
        }
        return this.value;
    }
    
    IntTree<V> plus(final long key, final V value) {
        if (this.size == 0) {
            return new IntTree<V>(key, value, this, this);
        }
        if (key < this.key) {
            return this.rebalanced(this.left.plus(key - this.key, value), this.right);
        }
        if (key > this.key) {
            return this.rebalanced(this.left, this.right.plus(key - this.key, value));
        }
        if (value == this.value) {
            return this;
        }
        return new IntTree<V>(key, value, this.left, this.right);
    }
    
    IntTree<V> minus(final long key) {
        if (this.size == 0) {
            return this;
        }
        if (key < this.key) {
            return this.rebalanced(this.left.minus(key - this.key), this.right);
        }
        if (key > this.key) {
            return this.rebalanced(this.left, this.right.minus(key - this.key));
        }
        if (this.left.size == 0) {
            return this.right.withKey(this.right.key + this.key);
        }
        if (this.right.size == 0) {
            return this.left.withKey(this.left.key + this.key);
        }
        final long newKey = this.right.minKey() + this.key;
        final V newValue = this.right.get(newKey - this.key);
        IntTree<V> newRight = this.right.minus(newKey - this.key);
        newRight = newRight.withKey(newRight.key + this.key - newKey);
        final IntTree<V> newLeft = this.left.withKey(this.left.key + this.key - newKey);
        return rebalanced(newKey, newValue, newLeft, newRight);
    }
    
    private long minKey() {
        if (this.left.size == 0) {
            return this.key;
        }
        return this.left.minKey() + this.key;
    }
    
    private IntTree<V> rebalanced(final IntTree<V> newLeft, final IntTree<V> newRight) {
        if (newLeft == this.left && newRight == this.right) {
            return this;
        }
        return rebalanced(this.key, this.value, newLeft, newRight);
    }
    
    private static <V> IntTree<V> rebalanced(final long key, final V value, final IntTree<V> left, final IntTree<V> right) {
        if (left.size + right.size > 1) {
            if (left.size >= 5 * right.size) {
                final IntTree<V> ll = left.left;
                final IntTree<V> lr = left.right;
                if (lr.size < 2 * ll.size) {
                    return new IntTree<V>(left.key + key, left.value, ll, new IntTree<V>(-left.key, value, lr.withKey(lr.key + left.key), right));
                }
                final IntTree<V> lrl = lr.left;
                final IntTree<V> lrr = lr.right;
                return new IntTree<V>(lr.key + left.key + key, lr.value, new IntTree<V>(-lr.key, left.value, ll, lrl.withKey(lrl.key + lr.key)), new IntTree<V>(-left.key - lr.key, value, lrr.withKey(lrr.key + lr.key + left.key), right));
            }
            else if (right.size >= 5 * left.size) {
                final IntTree<V> rl = right.left;
                final IntTree<V> rr = right.right;
                if (rl.size < 2 * rr.size) {
                    return new IntTree<V>(right.key + key, right.value, new IntTree<V>(-right.key, value, left, rl.withKey(rl.key + right.key)), rr);
                }
                final IntTree<V> rll = rl.left;
                final IntTree<V> rlr = rl.right;
                return new IntTree<V>(rl.key + right.key + key, rl.value, new IntTree<V>(-right.key - rl.key, value, left, rll.withKey(rll.key + rl.key + right.key)), new IntTree<V>(-rl.key, right.value, rlr.withKey(rlr.key + rl.key), rr));
            }
        }
        return new IntTree<V>(key, value, left, right);
    }
    
    static {
        EMPTYNODE = new IntTree<Object>();
    }
}
