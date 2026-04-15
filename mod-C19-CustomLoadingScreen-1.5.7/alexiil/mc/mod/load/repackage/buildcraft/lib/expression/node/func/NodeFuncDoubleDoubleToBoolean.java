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

public class NodeFuncDoubleDoubleToBoolean extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncDoubleDoubleToBoolean function;
    private final StringFunctionTri stringFunction;
    
    public NodeFuncDoubleDoubleToBoolean(final String name, final IFuncDoubleDoubleToBoolean function) {
        this(function, (a, b) -> "[ double, double -> boolean ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncDoubleDoubleToBoolean(final IFuncDoubleDoubleToBoolean function, final StringFunctionTri stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncDoubleDoubleToBoolean setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a, b);
    }
    
    public FuncDoubleDoubleToBoolean create(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB) {
        return new FuncDoubleDoubleToBoolean(argA, argB);
    }
    
    public class FuncDoubleDoubleToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        public final IExpressionNode.INodeDouble argB;
        
        public FuncDoubleDoubleToBoolean(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncDoubleDoubleToBoolean.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncDoubleDoubleToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncDoubleDoubleToBoolean(a, b), (a, b) -> new FuncDoubleDoubleToBoolean(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, this.argB, (a, b) -> new FuncDoubleDoubleToBoolean(a, b), (a, b) -> NodeConstantBoolean.of(NodeFuncDoubleDoubleToBoolean.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleDoubleToBoolean.this.canInline) {
                if (NodeFuncDoubleDoubleToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleDoubleToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleDoubleToBoolean.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleDoubleToBoolean.this;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.argA, this.argB);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final FuncDoubleDoubleToBoolean other = (FuncDoubleDoubleToBoolean)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleDoubleToBoolean
    {
        boolean apply(final double p0, final double p1);
    }
}
