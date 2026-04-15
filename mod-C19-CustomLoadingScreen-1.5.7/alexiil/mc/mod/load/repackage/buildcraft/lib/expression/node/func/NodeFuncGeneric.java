// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IConstantNode;
import java.util.Set;
import java.util.Collection;
import java.util.HashSet;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.info.DependencyVisitorCollector;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IVariableNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public abstract class NodeFuncGeneric implements INodeFunc
{
    private final IExpressionNode node;
    protected final Class<?>[] types;
    protected final IVariableNode[] variables;
    
    public NodeFuncGeneric(final IExpressionNode node, final Class<?>[] types, final IVariableNode[] nodes) {
        this.node = node;
        this.types = types;
        this.variables = nodes;
        if (types.length != nodes.length) {
            throw new IllegalArgumentException("Lengths did not match! (" + types.length + " vs " + nodes.length + ")");
        }
        for (int i = 0; i < types.length; ++i) {
            final Class<?> givenType = types[i];
            if (NodeTypes.getType(nodes[i]) != givenType) {
                throw new IllegalArgumentException("Types did not match! (given " + givenType + ", node is " + nodes[i].getClass() + ")");
            }
        }
    }
    
    protected IExpressionNode[] popArgs(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode[] nodes = new IExpressionNode[this.types.length];
        for (int i = this.types.length; i > 0; --i) {
            nodes[i - 1] = stack.pop(this.types[i - 1]);
        }
        return nodes;
    }
    
    @Override
    public String toString() {
        return "somefunc(" + this.node.toString() + ")";
    }
    
    protected abstract class Func implements IExpressionNode, IDependantNode
    {
        protected final IExpressionNode[] realArgs;
        
        public Func(final IExpressionNode[] argsIn) {
            this.realArgs = argsIn;
        }
        
        protected void setupEvaluate(final IExpressionNode[] nodes) {
            for (int i = 0; i < nodes.length; ++i) {
                NodeFuncGeneric.this.variables[i].set(nodes[i]);
            }
        }
        
        protected InlineType setupInline(final IExpressionNode[] nodes) {
            InlineType type = InlineType.FULL;
            if (NodeFuncGeneric.this.node instanceof IDependantNode) {
                final DependencyVisitorCollector c = DependencyVisitorCollector.createFullSearch();
                ((IDependantNode)NodeFuncGeneric.this.node).visitDependants(c);
                if (c.needsUnkown()) {
                    type = InlineType.PARTIAL;
                }
                else {
                    final Set<IExpressionNode> set = new HashSet<IExpressionNode>(c.getMutableNodes());
                    for (final IExpressionNode n : this.realArgs) {
                        set.remove(n);
                    }
                    if (!set.isEmpty()) {
                        type = InlineType.PARTIAL;
                    }
                }
            }
            for (int i = 0; i < this.realArgs.length; ++i) {
                final IExpressionNode bef = this.realArgs[i];
                final IExpressionNode aft = bef.inline();
                nodes[i] = aft;
                type = type.and(bef, aft);
            }
            return type;
        }
        
        protected String getArgsToString() {
            final StringBuilder total = new StringBuilder("[");
            for (int i = 0; i < this.realArgs.length; ++i) {
                if (i > 0) {
                    total.append(", (");
                }
                else {
                    total.append(" (");
                }
                total.append(this.realArgs[i].toString()).append(") ");
            }
            return (Object)total + "]";
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            visitor.dependOn(this.realArgs);
        }
        
        @Override
        public String toString() {
            return "[" + this.getArgsToString() + " -> generic]";
        }
    }
    
    public enum InlineType
    {
        NONE, 
        PARTIAL, 
        FULL;
        
        public InlineType and(final IExpressionNode before, final IExpressionNode after) {
            if (this == InlineType.PARTIAL) {
                return InlineType.PARTIAL;
            }
            if (this == InlineType.NONE) {
                return (before == after) ? InlineType.NONE : InlineType.PARTIAL;
            }
            return (after instanceof IConstantNode) ? InlineType.FULL : InlineType.PARTIAL;
        }
    }
}
