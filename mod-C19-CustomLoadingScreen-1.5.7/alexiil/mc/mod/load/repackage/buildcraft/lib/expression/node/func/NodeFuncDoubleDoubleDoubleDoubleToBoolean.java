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

public class NodeFuncDoubleDoubleDoubleDoubleToBoolean extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncDoubleDoubleDoubleDoubleToBoolean function;
    private final StringFunctionPenta stringFunction;
    
    public NodeFuncDoubleDoubleDoubleDoubleToBoolean(final String name, final IFuncDoubleDoubleDoubleDoubleToBoolean function) {
        this(function, (a, b, c, d) -> "[ double, double, double, double -> boolean ] " + name + "(" + a + ", " + b + ", " + c + ", " + d + ")");
    }
    
    public NodeFuncDoubleDoubleDoubleDoubleToBoolean(final IFuncDoubleDoubleDoubleDoubleToBoolean function, final StringFunctionPenta stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}", "{D}");
    }
    
    @Override
    public NodeFuncDoubleDoubleDoubleDoubleToBoolean setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble d = stack.popDouble();
        final IExpressionNode.INodeDouble c = stack.popDouble();
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a, b, c, d);
    }
    
    public FuncDoubleDoubleDoubleDoubleToBoolean create(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC, final IExpressionNode.INodeDouble argD) {
        return new FuncDoubleDoubleDoubleDoubleToBoolean(argA, argB, argC, argD);
    }
    
    public class FuncDoubleDoubleDoubleDoubleToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        public final IExpressionNode.INodeDouble argB;
        public final IExpressionNode.INodeDouble argC;
        public final IExpressionNode.INodeDouble argD;
        
        public FuncDoubleDoubleDoubleDoubleToBoolean(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC, final IExpressionNode.INodeDouble argD) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
            this.argD = argD;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncDoubleDoubleDoubleDoubleToBoolean.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate(), this.argD.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncDoubleDoubleDoubleDoubleToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncDoubleDoubleDoubleDoubleToBoolean(a, b, c, d), (a, b, c, d) -> new FuncDoubleDoubleDoubleDoubleToBoolean(a, b, c, d));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncDoubleDoubleDoubleDoubleToBoolean(a, b, c, d), (a, b, c, d) -> NodeConstantBoolean.of(NodeFuncDoubleDoubleDoubleDoubleToBoolean.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate(), d.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleDoubleDoubleDoubleToBoolean.this.canInline) {
                if (NodeFuncDoubleDoubleDoubleDoubleToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleDoubleDoubleDoubleToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleDoubleDoubleDoubleToBoolean.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString(), this.argD.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleDoubleDoubleDoubleToBoolean.this;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final FuncDoubleDoubleDoubleDoubleToBoolean other = (FuncDoubleDoubleDoubleDoubleToBoolean)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC) && Objects.equals(this.argD, other.argD);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleDoubleDoubleDoubleToBoolean
    {
        boolean apply(final double p0, final double p1, final double p2, final double p3);
    }
}
