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

public class NodeFuncDoubleDoubleToDouble extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncDoubleDoubleToDouble function;
    private final StringFunctionTri stringFunction;
    
    public NodeFuncDoubleDoubleToDouble(final String name, final IFuncDoubleDoubleToDouble function) {
        this(function, (a, b) -> "[ double, double -> double ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncDoubleDoubleToDouble(final IFuncDoubleDoubleToDouble function, final StringFunctionTri stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncDoubleDoubleToDouble setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a, b);
    }
    
    public FuncDoubleDoubleToDouble create(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB) {
        return new FuncDoubleDoubleToDouble(argA, argB);
    }
    
    public class FuncDoubleDoubleToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        public final IExpressionNode.INodeDouble argB;
        
        public FuncDoubleDoubleToDouble(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncDoubleDoubleToDouble.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncDoubleDoubleToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncDoubleDoubleToDouble(a, b), (a, b) -> new FuncDoubleDoubleToDouble(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, this.argB, (a, b) -> new FuncDoubleDoubleToDouble(a, b), (a, b) -> NodeConstantDouble.of(NodeFuncDoubleDoubleToDouble.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleDoubleToDouble.this.canInline) {
                if (NodeFuncDoubleDoubleToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleDoubleToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleDoubleToDouble.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleDoubleToDouble.this;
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
            final FuncDoubleDoubleToDouble other = (FuncDoubleDoubleToDouble)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleDoubleToDouble
    {
        double apply(final double p0, final double p1);
    }
}
