// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.dump;

import java.util.Iterator;

public class TreeNodeIter<T> implements Iterator<TreeNode<T>>
{
    private TreeNode<T> treeNode;
    private ProcessStages doNext;
    private TreeNode<T> next;
    private Iterator<TreeNode<T>> childrenCurNodeIter;
    private Iterator<TreeNode<T>> childrenSubNodeIter;
    
    public TreeNodeIter(final TreeNode<T> treeNode) {
        this.treeNode = treeNode;
        this.doNext = ProcessStages.ProcessParent;
        this.childrenCurNodeIter = treeNode.children.iterator();
    }
    
    @Override
    public boolean hasNext() {
        if (this.doNext == ProcessStages.ProcessParent) {
            this.next = this.treeNode;
            this.doNext = ProcessStages.ProcessChildCurNode;
            return true;
        }
        if (this.doNext == ProcessStages.ProcessChildCurNode) {
            if (this.childrenCurNodeIter.hasNext()) {
                final TreeNode<T> childDirect = this.childrenCurNodeIter.next();
                this.childrenSubNodeIter = childDirect.iterator();
                this.doNext = ProcessStages.ProcessChildSubNode;
                return this.hasNext();
            }
            this.doNext = null;
            return false;
        }
        else {
            if (this.doNext != ProcessStages.ProcessChildSubNode) {
                return false;
            }
            if (this.childrenSubNodeIter.hasNext()) {
                this.next = this.childrenSubNodeIter.next();
                return true;
            }
            this.next = null;
            this.doNext = ProcessStages.ProcessChildCurNode;
            return this.hasNext();
        }
    }
    
    @Override
    public TreeNode<T> next() {
        return this.next;
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
    
    enum ProcessStages
    {
        ProcessParent, 
        ProcessChildCurNode, 
        ProcessChildSubNode;
    }
}
