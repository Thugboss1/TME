// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.info;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IConstantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import java.util.HashSet;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import java.util.Set;

public class DependencyVisitorCollector extends DependencyVisitorRouting
{
    private boolean allConstant;
    private boolean needsUnkown;
    private final Set<IExpressionNode> mutableNodes;
    
    private DependencyVisitorCollector(final Set<IExpressionNode> mutableNodes) {
        this.allConstant = true;
        this.needsUnkown = false;
        this.mutableNodes = mutableNodes;
    }
    
    public static DependencyVisitorCollector createConstantSearch() {
        return new DependencyVisitorCollector(null);
    }
    
    public static DependencyVisitorCollector createFullSearch() {
        return new DependencyVisitorCollector(new HashSet<IExpressionNode>());
    }
    
    public static boolean testIsConstant(final IDependantNode... node) {
        final DependencyVisitorCollector search = createConstantSearch();
        search.dependOn(node);
        return search.areAllConstant();
    }
    
    public static Set<IExpressionNode> searchMutableNodes(final IDependantNode... nodes) {
        final DependencyVisitorCollector search = createFullSearch();
        search.dependOn(nodes);
        return search.getMutableNodes();
    }
    
    @Override
    protected boolean visit(final IExpressionNode node) {
        if (node instanceof IConstantNode) {
            return true;
        }
        this.allConstant = false;
        if (this.mutableNodes == null) {
            return false;
        }
        this.mutableNodes.add(node);
        return true;
    }
    
    @Override
    public void dependOnUnknown() {
        this.needsUnkown = true;
    }
    
    public boolean areAllConstant() {
        return this.allConstant;
    }
    
    public boolean needsUnkown() {
        return this.needsUnkown;
    }
    
    public Set<IExpressionNode> getMutableNodes() {
        if (this.mutableNodes == null) {
            throw new IllegalStateException("Attempted to get a list of all mutable nodes when this object was constructed from #createConstantSearch()!");
        }
        return this.mutableNodes;
    }
}
