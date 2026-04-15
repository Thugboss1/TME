// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.dump;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class TreeNode<T> implements Iterable<TreeNode<T>>
{
    public T data;
    public TreeNode<T> parent;
    public List<TreeNode<T>> children;
    private List<TreeNode<T>> elementsIndex;
    
    public boolean isRoot() {
        return this.parent == null;
    }
    
    public boolean isLeaf() {
        return this.children.size() == 0;
    }
    
    public TreeNode(final T data) {
        this.data = data;
        this.children = new LinkedList<TreeNode<T>>();
        (this.elementsIndex = new LinkedList<TreeNode<T>>()).add(this);
    }
    
    public TreeNode<T> addChild(final T child) {
        final TreeNode<T> childNode = new TreeNode<T>(child);
        childNode.parent = this;
        this.children.add(childNode);
        this.registerChildForSearch(childNode);
        return childNode;
    }
    
    public int getLevel() {
        if (this.isRoot()) {
            return 0;
        }
        return this.parent.getLevel() + 1;
    }
    
    private void registerChildForSearch(final TreeNode<T> node) {
        this.elementsIndex.add(node);
        if (this.parent != null) {
            this.parent.registerChildForSearch(node);
        }
    }
    
    public TreeNode<T> findTreeNode(final Comparable<T> cmp) {
        for (final TreeNode<T> element : this.elementsIndex) {
            final T elData = element.data;
            if (cmp.compareTo(elData) == 0) {
                return element;
            }
        }
        return null;
    }
    
    @Override
    public String toString() {
        return (this.data != null) ? this.data.toString() : "[data null]";
    }
    
    @Override
    public Iterator<TreeNode<T>> iterator() {
        return new TreeNodeIter<T>(this);
    }
}
