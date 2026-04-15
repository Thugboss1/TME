// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import java.util.Objects;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantBoolean;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncDoubleToBoolean extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncDoubleToBoolean function;
    private final StringFunctionBi stringFunction;
    
    public NodeFuncDoubleToBoolean(final String name, final IFuncDoubleToBoolean function) {
        this(function, a -> "[ double -> boolean ] " + name + "(" + a + ")");
    }
    
    public NodeFuncDoubleToBoolean(final IFuncDoubleToBoolean function, final StringFunctionBi stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncDoubleToBoolean setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a);
    }
    
    public FuncDoubleToBoolean create(final IExpressionNode.INodeDouble argA) {
        return new FuncDoubleToBoolean(argA);
    }
    
    public class FuncDoubleToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        
        public FuncDoubleToBoolean(final IExpressionNode.INodeDouble argA) {
            this.argA = argA;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncDoubleToBoolean.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncDoubleToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncDoubleToBoolean(a), a -> new FuncDoubleToBoolean(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, a -> new FuncDoubleToBoolean(a), a -> NodeConstantBoolean.of(NodeFuncDoubleToBoolean.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleToBoolean.this.canInline) {
                if (NodeFuncDoubleToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleToBoolean.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleToBoolean.this;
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
            final FuncDoubleToBoolean other = (FuncDoubleToBoolean)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleToBoolean
    {
        boolean apply(final double p0);
    }
}
