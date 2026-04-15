// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import java.util.Objects;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncObjectToDouble<A> extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncObjectToDouble<A> function;
    private final StringFunctionBi stringFunction;
    private final Class<A> argTypeA;
    
    public NodeFuncObjectToDouble(final String name, final Class<A> argTypeA, final IFuncObjectToDouble<A> function) {
        this(argTypeA, function, a -> "[ " + NodeTypes.getName(argTypeA) + " -> double ] " + name + "(" + a + ")");
    }
    
    public NodeFuncObjectToDouble(final Class<A> argTypeA, final IFuncObjectToDouble<A> function, final StringFunctionBi stringFunction) {
        this.argTypeA = argTypeA;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncObjectToDouble<A> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a);
    }
    
    public FuncObjectToDouble create(final IExpressionNode.INodeObject<A> argA) {
        return new FuncObjectToDouble(argA);
    }
    
    public class FuncObjectToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        
        public FuncObjectToDouble(final IExpressionNode.INodeObject<A> argA) {
            this.argA = argA;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncObjectToDouble.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncObjectToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncObjectToDouble(a), a -> new FuncObjectToDouble(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, a -> new FuncObjectToDouble(a), a -> NodeConstantDouble.of(NodeFuncObjectToDouble.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectToDouble.this.canInline) {
                if (NodeFuncObjectToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectToDouble.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectToDouble.this;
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
            final FuncObjectToDouble other = (FuncObjectToDouble)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectToDouble<A>
    {
        double apply(final A p0);
    }
}
