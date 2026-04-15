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

public class NodeFuncDoubleDoubleDoubleToBoolean extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncDoubleDoubleDoubleToBoolean function;
    private final StringFunctionQuad stringFunction;
    
    public NodeFuncDoubleDoubleDoubleToBoolean(final String name, final IFuncDoubleDoubleDoubleToBoolean function) {
        this(function, (a, b, c) -> "[ double, double, double -> boolean ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncDoubleDoubleDoubleToBoolean(final IFuncDoubleDoubleDoubleToBoolean function, final StringFunctionQuad stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncDoubleDoubleDoubleToBoolean setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble c = stack.popDouble();
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a, b, c);
    }
    
    public FuncDoubleDoubleDoubleToBoolean create(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
        return new FuncDoubleDoubleDoubleToBoolean(argA, argB, argC);
    }
    
    public class FuncDoubleDoubleDoubleToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        public final IExpressionNode.INodeDouble argB;
        public final IExpressionNode.INodeDouble argC;
        
        public FuncDoubleDoubleDoubleToBoolean(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncDoubleDoubleDoubleToBoolean.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncDoubleDoubleDoubleToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncDoubleDoubleDoubleToBoolean(a, b, c), (a, b, c) -> new FuncDoubleDoubleDoubleToBoolean(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncDoubleDoubleDoubleToBoolean(a, b, c), (a, b, c) -> NodeConstantBoolean.of(NodeFuncDoubleDoubleDoubleToBoolean.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleDoubleDoubleToBoolean.this.canInline) {
                if (NodeFuncDoubleDoubleDoubleToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleDoubleDoubleToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleDoubleDoubleToBoolean.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleDoubleDoubleToBoolean.this;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.argA, this.argB, this.argC);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final FuncDoubleDoubleDoubleToBoolean other = (FuncDoubleDoubleDoubleToBoolean)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleDoubleDoubleToBoolean
    {
        boolean apply(final double p0, final double p1, final double p2);
    }
}
