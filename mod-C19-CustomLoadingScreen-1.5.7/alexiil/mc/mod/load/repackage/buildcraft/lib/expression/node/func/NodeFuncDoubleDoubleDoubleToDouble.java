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
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncDoubleDoubleDoubleToDouble extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncDoubleDoubleDoubleToDouble function;
    private final StringFunctionQuad stringFunction;
    
    public NodeFuncDoubleDoubleDoubleToDouble(final String name, final IFuncDoubleDoubleDoubleToDouble function) {
        this(function, (a, b, c) -> "[ double, double, double -> double ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncDoubleDoubleDoubleToDouble(final IFuncDoubleDoubleDoubleToDouble function, final StringFunctionQuad stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncDoubleDoubleDoubleToDouble setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble c = stack.popDouble();
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a, b, c);
    }
    
    public FuncDoubleDoubleDoubleToDouble create(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
        return new FuncDoubleDoubleDoubleToDouble(argA, argB, argC);
    }
    
    public class FuncDoubleDoubleDoubleToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        public final IExpressionNode.INodeDouble argB;
        public final IExpressionNode.INodeDouble argC;
        
        public FuncDoubleDoubleDoubleToDouble(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncDoubleDoubleDoubleToDouble.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncDoubleDoubleDoubleToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncDoubleDoubleDoubleToDouble(a, b, c), (a, b, c) -> new FuncDoubleDoubleDoubleToDouble(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncDoubleDoubleDoubleToDouble(a, b, c), (a, b, c) -> NodeConstantDouble.of(NodeFuncDoubleDoubleDoubleToDouble.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleDoubleDoubleToDouble.this.canInline) {
                if (NodeFuncDoubleDoubleDoubleToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleDoubleDoubleToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleDoubleDoubleToDouble.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleDoubleDoubleToDouble.this;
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
            final FuncDoubleDoubleDoubleToDouble other = (FuncDoubleDoubleDoubleToDouble)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleDoubleDoubleToDouble
    {
        double apply(final double p0, final double p1, final double p2);
    }
}
