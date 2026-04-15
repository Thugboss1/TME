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

public class NodeFuncBooleanBooleanBooleanToBoolean extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncBooleanBooleanBooleanToBoolean function;
    private final StringFunctionQuad stringFunction;
    
    public NodeFuncBooleanBooleanBooleanToBoolean(final String name, final IFuncBooleanBooleanBooleanToBoolean function) {
        this(function, (a, b, c) -> "[ boolean, boolean, boolean -> boolean ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncBooleanBooleanBooleanToBoolean(final IFuncBooleanBooleanBooleanToBoolean function, final StringFunctionQuad stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncBooleanBooleanBooleanToBoolean setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean c = stack.popBoolean();
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeBoolean a = stack.popBoolean();
        return this.create(a, b, c);
    }
    
    public FuncBooleanBooleanBooleanToBoolean create(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC) {
        return new FuncBooleanBooleanBooleanToBoolean(argA, argB, argC);
    }
    
    public class FuncBooleanBooleanBooleanToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeBoolean argA;
        public final IExpressionNode.INodeBoolean argB;
        public final IExpressionNode.INodeBoolean argC;
        
        public FuncBooleanBooleanBooleanToBoolean(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncBooleanBooleanBooleanToBoolean.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncBooleanBooleanBooleanToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncBooleanBooleanBooleanToBoolean(a, b, c), (a, b, c) -> new FuncBooleanBooleanBooleanToBoolean(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncBooleanBooleanBooleanToBoolean(a, b, c), (a, b, c) -> NodeConstantBoolean.of(NodeFuncBooleanBooleanBooleanToBoolean.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncBooleanBooleanBooleanToBoolean.this.canInline) {
                if (NodeFuncBooleanBooleanBooleanToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncBooleanBooleanBooleanToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncBooleanBooleanBooleanToBoolean.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncBooleanBooleanBooleanToBoolean.this;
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
            final FuncBooleanBooleanBooleanToBoolean other = (FuncBooleanBooleanBooleanToBoolean)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncBooleanBooleanBooleanToBoolean
    {
        boolean apply(final boolean p0, final boolean p1, final boolean p2);
    }
}
