// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.info;

import java.util.Iterator;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;

public abstract class DependencyVisitorRouting implements IDependancyVisitor
{
    private boolean openForVisiting;
    
    public DependencyVisitorRouting() {
        this.openForVisiting = true;
    }
    
    protected void reopen() {
        this.openForVisiting = true;
    }
    
    protected void close() {
        this.openForVisiting = false;
    }
    
    public boolean isOpenForVisiting() {
        return this.openForVisiting;
    }
    
    protected abstract boolean visit(final IExpressionNode p0);
    
    private boolean visitPotentialDependantNode(final IExpressionNode node) {
        if (node instanceof IDependantNode) {
            this.dependOn((IDependantNode)node);
            return this.isOpenForVisiting();
        }
        return this.visit(node);
    }
    
    @Override
    public void dependOnExplictly(final IExpressionNode node) {
        this.visit(node);
    }
    
    @Override
    public void dependOn(final IExpressionNode node) {
        if (!this.isOpenForVisiting()) {
            return;
        }
        this.visitPotentialDependantNode(node);
    }
    
    @Override
    public void dependOn(final IExpressionNode... nodes) {
        if (this.isOpenForVisiting()) {
            for (final IExpressionNode node : nodes) {
                if (!this.visitPotentialDependantNode(node)) {
                    this.close();
                    return;
                }
            }
        }
    }
    
    @Override
    public void dependOnNodes(final Iterable<? extends IExpressionNode> nodes) {
        if (this.isOpenForVisiting()) {
            for (final IExpressionNode node : nodes) {
                if (!this.visitPotentialDependantNode(node)) {
                    this.close();
                }
            }
        }
    }
    
    private boolean visit(final IDependantNode child) {
        child.visitDependants(this);
        return this.isOpenForVisiting();
    }
    
    @Override
    public void dependOn(final IDependantNode child) {
        this.visit(child);
    }
    
    @Override
    public void dependOn(final IDependantNode... children) {
        if (this.isOpenForVisiting()) {
            for (final IDependantNode child : children) {
                if (!this.visit(child)) {
                    return;
                }
            }
        }
    }
    
    @Override
    public void dependOnChildren(final Iterable<? extends IDependantNode> children) {
        if (this.isOpenForVisiting()) {
            for (final IDependantNode child : children) {
                if (!this.visit(child)) {
                    return;
                }
            }
        }
    }
}
