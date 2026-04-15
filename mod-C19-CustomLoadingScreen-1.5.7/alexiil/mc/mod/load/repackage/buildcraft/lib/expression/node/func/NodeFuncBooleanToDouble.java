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

public class NodeFuncBooleanToDouble extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncBooleanToDouble function;
    private final StringFunctionBi stringFunction;
    
    public NodeFuncBooleanToDouble(final String name, final IFuncBooleanToDouble function) {
        this(function, a -> "[ boolean -> double ] " + name + "(" + a + ")");
    }
    
    public NodeFuncBooleanToDouble(final IFuncBooleanToDouble function, final StringFunctionBi stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncBooleanToDouble setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean a = stack.popBoolean();
        return this.create(a);
    }
    
    public FuncBooleanToDouble create(final IExpressionNode.INodeBoolean argA) {
        return new FuncBooleanToDouble(argA);
    }
    
    public class FuncBooleanToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeBoolean argA;
        
        public FuncBooleanToDouble(final IExpressionNode.INodeBoolean argA) {
            this.argA = argA;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncBooleanToDouble.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncBooleanToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncBooleanToDouble(a), a -> new FuncBooleanToDouble(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, a -> new FuncBooleanToDouble(a), a -> NodeConstantDouble.of(NodeFuncBooleanToDouble.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncBooleanToDouble.this.canInline) {
                if (NodeFuncBooleanToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncBooleanToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncBooleanToDouble.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncBooleanToDouble.this;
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
            final FuncBooleanToDouble other = (FuncBooleanToDouble)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncBooleanToDouble
    {
        double apply(final boolean p0);
    }
}
