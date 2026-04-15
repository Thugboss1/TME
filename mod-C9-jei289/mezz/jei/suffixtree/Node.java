// 
// Decompiled by Procyon v0.6.0
// 

package mezz.jei.suffixtree;

import it.unimi.dsi.fastutil.objects.ObjectIterator;
import it.unimi.dsi.fastutil.ints.IntCollection;
import it.unimi.dsi.fastutil.ints.IntSet;
import it.unimi.dsi.fastutil.ints.IntArrayList;
import it.unimi.dsi.fastutil.chars.Char2ObjectOpenHashMap;
import javax.annotation.Nullable;
import it.unimi.dsi.fastutil.chars.Char2ObjectMap;
import it.unimi.dsi.fastutil.ints.IntList;

class Node
{
    private final IntList data;
    private final Char2ObjectMap<Edge> edges;
    @Nullable
    private Node suffix;
    
    Node() {
        this.edges = (Char2ObjectMap<Edge>)new Char2ObjectOpenHashMap();
        this.suffix = null;
        this.data = (IntList)new IntArrayList(0);
    }
    
    void getData(final IntSet ret) {
        ret.addAll((IntCollection)this.data);
        for (final Edge e : this.edges.values()) {
            e.getDest().getData(ret);
        }
    }
    
    boolean addRef(final int index) {
        if (this.contains(index)) {
            return false;
        }
        this.addIndex(index);
        for (Node iter = this.suffix; iter != null && !iter.contains(index); iter = iter.suffix) {
            iter.addIndex(index);
        }
        return true;
    }
    
    private boolean contains(final int index) {
        return this.data.contains(index);
    }
    
    void addEdge(final char ch, final Edge e) {
        this.edges.put(ch, (Object)e);
    }
    
    @Nullable
    Edge getEdge(final char ch) {
        return (Edge)this.edges.get(ch);
    }
    
    @Nullable
    Node getSuffix() {
        return this.suffix;
    }
    
    void setSuffix(final Node suffix) {
        this.suffix = suffix;
    }
    
    private void addIndex(final int index) {
        this.data.add(index);
    }
    
    @Override
    public String toString() {
        return "Node: size:" + this.data.size() + " Edges: " + this.edges.toString();
    }
}
