// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import org.apache.commons.lang3.tuple.Pair;
import javax.annotation.Nullable;
import java.lang.ref.WeakReference;

public class WeakPair<L, R>
{
    private WeakReference<L> left;
    private WeakReference<R> right;
    
    public WeakPair(final L left, final R right) {
        this.left = new WeakReference<L>(left);
        this.right = new WeakReference<R>(right);
    }
    
    @Nullable
    public L getLeft() {
        final WeakReference<L> curLeft = this.left;
        if (curLeft == null) {
            return null;
        }
        final L l = curLeft.get();
        final WeakReference<R> right;
        if (l == null || (right = this.right) == null || right.get() == null) {
            this.left = null;
            this.right = null;
            return null;
        }
        return l;
    }
    
    @Nullable
    public R getRight() {
        final WeakReference<R> curRight = this.right;
        if (curRight == null) {
            return null;
        }
        final R r = curRight.get();
        final WeakReference<L> curLeft;
        if (r == null || (curLeft = this.left) == null || curLeft.get() == null) {
            this.left = null;
            this.right = null;
            return null;
        }
        return r;
    }
    
    public Pair<L, R> getPair() {
        final WeakReference<L> curLeft = this.left;
        final WeakReference<R> curRight = this.right;
        if (curLeft == null || curRight == null) {
            return null;
        }
        final L l = curLeft.get();
        final R r = curRight.get();
        if (l == null || r == null) {
            this.left = null;
            this.right = null;
            return null;
        }
        return (Pair<L, R>)Pair.of((Object)l, (Object)r);
    }
}
