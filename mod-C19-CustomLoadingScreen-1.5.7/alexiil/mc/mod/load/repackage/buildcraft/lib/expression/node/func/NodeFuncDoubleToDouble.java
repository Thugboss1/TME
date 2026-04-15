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

public class NodeFuncDoubleToDouble extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncDoubleToDouble function;
    private final StringFunctionBi stringFunction;
    
    public NodeFuncDoubleToDouble(final String name, final IFuncDoubleToDouble function) {
        this(function, a -> "[ double -> double ] " + name + "(" + a + ")");
    }
    
    public NodeFuncDoubleToDouble(final IFuncDoubleToDouble function, final StringFunctionBi stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncDoubleToDouble setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a);
    }
    
    public FuncDoubleToDouble create(final IExpressionNode.INodeDouble argA) {
        return new FuncDoubleToDouble(argA);
    }
    
    public class FuncDoubleToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        
        public FuncDoubleToDouble(final IExpressionNode.INodeDouble argA) {
            this.argA = argA;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncDoubleToDouble.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncDoubleToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncDoubleToDouble(a), a -> new FuncDoubleToDouble(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, a -> new FuncDoubleToDouble(a), a -> NodeConstantDouble.of(NodeFuncDoubleToDouble.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleToDouble.this.canInline) {
                if (NodeFuncDoubleToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleToDouble.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleToDouble.this;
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
            final FuncDoubleToDouble other = (FuncDoubleToDouble)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleToDouble
    {
        double apply(final double p0);
    }
}
