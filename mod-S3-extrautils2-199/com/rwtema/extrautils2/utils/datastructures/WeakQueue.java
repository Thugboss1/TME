// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.utils.datastructures;

import java.util.Collection;
import java.util.ArrayList;
import java.lang.ref.WeakReference;
import javax.annotation.Nonnull;
import java.util.Iterator;
import gnu.trove.list.TLinkable;
import gnu.trove.list.linked.TLinkedList;
import java.lang.ref.ReferenceQueue;
import java.util.AbstractQueue;

public class WeakQueue<T> extends AbstractQueue<T>
{
    final ReferenceQueue<T> q;
    TLinkedList<Node> list;
    
    public WeakQueue() {
        this.q = new ReferenceQueue<T>();
        this.list = (TLinkedList<Node>)new TLinkedList();
    }
    
    @Override
    public int size() {
        this.expungeStaleEntries();
        return this.list.size();
    }
    
    @Override
    public boolean offer(final T t) {
        this.expungeStaleEntries();
        return this.list.add((TLinkable)new Node(t));
    }
    
    @Override
    public T poll() {
        this.expungeStaleEntries();
        return this.list.isEmpty() ? null : ((Node)this.list.remove(0)).get();
    }
    
    @Override
    public T peek() {
        this.expungeStaleEntries();
        return this.list.isEmpty() ? null : ((Node)this.list.get(0)).get();
    }
    
    @Override
    public void clear() {
        this.list.clear();
    }
    
    private void expungeStaleEntries() {
        Object x;
        while ((x = this.q.poll()) != null) {
            synchronized (this.q) {
                final Node e = (Node)x;
                this.list.remove((Object)e);
            }
        }
    }
    
    @Nonnull
    @Override
    public Iterator<T> iterator() {
        this.expungeStaleEntries();
        return new NodeIterator();
    }
    
    private final class Node extends WeakReference<T> implements TLinkable<Node>
    {
        private volatile Node next;
        private volatile Node prev;
        
        public Node(final T referent) {
            super(referent, WeakQueue.this.q);
        }
        
        public Node getNext() {
            return this.next;
        }
        
        public void setNext(final Node linkable) {
            this.next = linkable;
        }
        
        public Node getPrevious() {
            return this.prev;
        }
        
        public void setPrevious(final Node linkable) {
            this.prev = linkable;
        }
    }
    
    private class NodeIterator implements Iterator<T>
    {
        Iterator<Node> iterator;
        Node curNode;
        T next;
        
        public NodeIterator() {
            this.iterator = new ArrayList<Node>((Collection<? extends Node>)WeakQueue.this.list).iterator();
        }
        
        @Override
        public void remove() {
            WeakQueue.this.list.remove((Object)this.curNode);
        }
        
        @Override
        public T next() {
            return this.next;
        }
        
        @Override
        public boolean hasNext() {
            while (this.iterator.hasNext()) {
                this.curNode = this.iterator.next();
                this.next = this.curNode.get();
                if (this.next != null) {
                    return true;
                }
            }
            this.next = null;
            return false;
        }
    }
}
