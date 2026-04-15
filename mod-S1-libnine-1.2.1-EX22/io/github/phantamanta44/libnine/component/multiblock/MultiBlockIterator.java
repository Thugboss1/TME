// 
// Decompiled by Procyon v0.6.0
// 

package io.github.phantamanta44.libnine.component.multiblock;

import net.minecraft.util.EnumFacing;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;

public class MultiBlockIterator<T extends IMultiBlockUnit<T>> implements Iterator<MultiBlockConnectable<T>>
{
    private final Deque<MultiBlockConnectable<T>> visitQueue;
    
    public MultiBlockIterator(final MultiBlockConnectable<T> initial) {
        (this.visitQueue = new ArrayDeque<MultiBlockConnectable<T>>()).offer(initial);
    }
    
    @Override
    public boolean hasNext() {
        return !this.visitQueue.isEmpty();
    }
    
    @Override
    public MultiBlockConnectable<T> next() {
        final MultiBlockConnectable<T> connectable = this.visitQueue.pop();
        for (final EnumFacing dir : connectable.getEmittingDirs()) {
            final MultiBlockConnectable<T> adjacent = connectable.getAdjacent(dir);
            if (adjacent != null) {
                this.visitQueue.offer(adjacent);
            }
        }
        return connectable;
    }
}
