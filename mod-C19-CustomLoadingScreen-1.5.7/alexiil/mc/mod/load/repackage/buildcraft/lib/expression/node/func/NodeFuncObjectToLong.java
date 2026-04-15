// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import java.util.Objects;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncObjectToLong<A> extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncObjectToLong<A> function;
    private final StringFunctionBi stringFunction;
    private final Class<A> argTypeA;
    
    public NodeFuncObjectToLong(final String name, final Class<A> argTypeA, final IFuncObjectToLong<A> function) {
        this(argTypeA, function, a -> "[ " + NodeTypes.getName(argTypeA) + " -> long ] " + name + "(" + a + ")");
    }
    
    public NodeFuncObjectToLong(final Class<A> argTypeA, final IFuncObjectToLong<A> function, final StringFunctionBi stringFunction) {
        this.argTypeA = argTypeA;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncObjectToLong<A> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a);
    }
    
    public FuncObjectToLong create(final IExpressionNode.INodeObject<A> argA) {
        return new FuncObjectToLong(argA);
    }
    
    public class FuncObjectToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        
        public FuncObjectToLong(final IExpressionNode.INodeObject<A> argA) {
            this.argA = argA;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncObjectToLong.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncObjectToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncObjectToLong(a), a -> new FuncObjectToLong(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, a -> new FuncObjectToLong(a), a -> NodeConstantLong.of(NodeFuncObjectToLong.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectToLong.this.canInline) {
                if (NodeFuncObjectToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectToLong.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectToLong.this;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.argA);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final FuncObjectToLong other = (FuncObjectToLong)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectToLong<A>
    {
        long apply(final A p0);
    }
}
