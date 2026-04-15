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

public class NodeFuncLongToDouble extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncLongToDouble function;
    private final StringFunctionBi stringFunction;
    
    public NodeFuncLongToDouble(final String name, final IFuncLongToDouble function) {
        this(function, a -> "[ long -> double ] " + name + "(" + a + ")");
    }
    
    public NodeFuncLongToDouble(final IFuncLongToDouble function, final StringFunctionBi stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncLongToDouble setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeLong a = stack.popLong();
        return this.create(a);
    }
    
    public FuncLongToDouble create(final IExpressionNode.INodeLong argA) {
        return new FuncLongToDouble(argA);
    }
    
    public class FuncLongToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeLong argA;
        
        public FuncLongToDouble(final IExpressionNode.INodeLong argA) {
            this.argA = argA;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncLongToDouble.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncLongToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncLongToDouble(a), a -> new FuncLongToDouble(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, a -> new FuncLongToDouble(a), a -> NodeConstantDouble.of(NodeFuncLongToDouble.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncLongToDouble.this.canInline) {
                if (NodeFuncLongToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncLongToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncLongToDouble.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncLongToDouble.this;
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
            final FuncLongToDouble other = (FuncLongToDouble)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncLongToDouble
    {
        double apply(final long p0);
    }
}
