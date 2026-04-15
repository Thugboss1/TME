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

public class NodeFuncBooleanToBoolean extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncBooleanToBoolean function;
    private final StringFunctionBi stringFunction;
    
    public NodeFuncBooleanToBoolean(final String name, final IFuncBooleanToBoolean function) {
        this(function, a -> "[ boolean -> boolean ] " + name + "(" + a + ")");
    }
    
    public NodeFuncBooleanToBoolean(final IFuncBooleanToBoolean function, final StringFunctionBi stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncBooleanToBoolean setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean a = stack.popBoolean();
        return this.create(a);
    }
    
    public FuncBooleanToBoolean create(final IExpressionNode.INodeBoolean argA) {
        return new FuncBooleanToBoolean(argA);
    }
    
    public class FuncBooleanToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeBoolean argA;
        
        public FuncBooleanToBoolean(final IExpressionNode.INodeBoolean argA) {
            this.argA = argA;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncBooleanToBoolean.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncBooleanToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncBooleanToBoolean(a), a -> new FuncBooleanToBoolean(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, a -> new FuncBooleanToBoolean(a), a -> NodeConstantBoolean.of(NodeFuncBooleanToBoolean.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncBooleanToBoolean.this.canInline) {
                if (NodeFuncBooleanToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncBooleanToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncBooleanToBoolean.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncBooleanToBoolean.this;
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
            final FuncBooleanToBoolean other = (FuncBooleanToBoolean)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncBooleanToBoolean
    {
        boolean apply(final boolean p0);
    }
}
