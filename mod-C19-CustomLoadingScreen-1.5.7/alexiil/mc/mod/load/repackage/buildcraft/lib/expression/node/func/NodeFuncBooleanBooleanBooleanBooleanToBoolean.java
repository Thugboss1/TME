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

public class NodeFuncBooleanBooleanBooleanBooleanToBoolean extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncBooleanBooleanBooleanBooleanToBoolean function;
    private final StringFunctionPenta stringFunction;
    
    public NodeFuncBooleanBooleanBooleanBooleanToBoolean(final String name, final IFuncBooleanBooleanBooleanBooleanToBoolean function) {
        this(function, (a, b, c, d) -> "[ boolean, boolean, boolean, boolean -> boolean ] " + name + "(" + a + ", " + b + ", " + c + ", " + d + ")");
    }
    
    public NodeFuncBooleanBooleanBooleanBooleanToBoolean(final IFuncBooleanBooleanBooleanBooleanToBoolean function, final StringFunctionPenta stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}", "{D}");
    }
    
    @Override
    public NodeFuncBooleanBooleanBooleanBooleanToBoolean setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean d = stack.popBoolean();
        final IExpressionNode.INodeBoolean c = stack.popBoolean();
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeBoolean a = stack.popBoolean();
        return this.create(a, b, c, d);
    }
    
    public FuncBooleanBooleanBooleanBooleanToBoolean create(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC, final IExpressionNode.INodeBoolean argD) {
        return new FuncBooleanBooleanBooleanBooleanToBoolean(argA, argB, argC, argD);
    }
    
    public class FuncBooleanBooleanBooleanBooleanToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeBoolean argA;
        public final IExpressionNode.INodeBoolean argB;
        public final IExpressionNode.INodeBoolean argC;
        public final IExpressionNode.INodeBoolean argD;
        
        public FuncBooleanBooleanBooleanBooleanToBoolean(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC, final IExpressionNode.INodeBoolean argD) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
            this.argD = argD;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncBooleanBooleanBooleanBooleanToBoolean.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate(), this.argD.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncBooleanBooleanBooleanBooleanToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncBooleanBooleanBooleanBooleanToBoolean(a, b, c, d), (a, b, c, d) -> new FuncBooleanBooleanBooleanBooleanToBoolean(a, b, c, d));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncBooleanBooleanBooleanBooleanToBoolean(a, b, c, d), (a, b, c, d) -> NodeConstantBoolean.of(NodeFuncBooleanBooleanBooleanBooleanToBoolean.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate(), d.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncBooleanBooleanBooleanBooleanToBoolean.this.canInline) {
                if (NodeFuncBooleanBooleanBooleanBooleanToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncBooleanBooleanBooleanBooleanToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public String toString() {
            return NodeFuncBooleanBooleanBooleanBooleanToBoolean.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString(), this.argD.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncBooleanBooleanBooleanBooleanToBoolean.this;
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
            final FuncBooleanBooleanBooleanBooleanToBoolean other = (FuncBooleanBooleanBooleanBooleanToBoolean)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC) && Objects.equals(this.argD, other.argD);
        }
    }
    
    @FunctionalInterface
    public interface IFuncBooleanBooleanBooleanBooleanToBoolean
    {
        boolean apply(final boolean p0, final boolean p1, final boolean p2, final boolean p3);
    }
}
