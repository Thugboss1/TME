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

public class NodeFuncBooleanBooleanBooleanBooleanToDouble extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncBooleanBooleanBooleanBooleanToDouble function;
    private final StringFunctionPenta stringFunction;
    
    public NodeFuncBooleanBooleanBooleanBooleanToDouble(final String name, final IFuncBooleanBooleanBooleanBooleanToDouble function) {
        this(function, (a, b, c, d) -> "[ boolean, boolean, boolean, boolean -> double ] " + name + "(" + a + ", " + b + ", " + c + ", " + d + ")");
    }
    
    public NodeFuncBooleanBooleanBooleanBooleanToDouble(final IFuncBooleanBooleanBooleanBooleanToDouble function, final StringFunctionPenta stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}", "{D}");
    }
    
    @Override
    public NodeFuncBooleanBooleanBooleanBooleanToDouble setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean d = stack.popBoolean();
        final IExpressionNode.INodeBoolean c = stack.popBoolean();
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeBoolean a = stack.popBoolean();
        return this.create(a, b, c, d);
    }
    
    public FuncBooleanBooleanBooleanBooleanToDouble create(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC, final IExpressionNode.INodeBoolean argD) {
        return new FuncBooleanBooleanBooleanBooleanToDouble(argA, argB, argC, argD);
    }
    
    public class FuncBooleanBooleanBooleanBooleanToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeBoolean argA;
        public final IExpressionNode.INodeBoolean argB;
        public final IExpressionNode.INodeBoolean argC;
        public final IExpressionNode.INodeBoolean argD;
        
        public FuncBooleanBooleanBooleanBooleanToDouble(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC, final IExpressionNode.INodeBoolean argD) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
            this.argD = argD;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncBooleanBooleanBooleanBooleanToDouble.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate(), this.argD.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncBooleanBooleanBooleanBooleanToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncBooleanBooleanBooleanBooleanToDouble(a, b, c, d), (a, b, c, d) -> new FuncBooleanBooleanBooleanBooleanToDouble(a, b, c, d));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncBooleanBooleanBooleanBooleanToDouble(a, b, c, d), (a, b, c, d) -> NodeConstantDouble.of(NodeFuncBooleanBooleanBooleanBooleanToDouble.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate(), d.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncBooleanBooleanBooleanBooleanToDouble.this.canInline) {
                if (NodeFuncBooleanBooleanBooleanBooleanToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncBooleanBooleanBooleanBooleanToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public String toString() {
            return NodeFuncBooleanBooleanBooleanBooleanToDouble.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString(), this.argD.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncBooleanBooleanBooleanBooleanToDouble.this;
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
            final FuncBooleanBooleanBooleanBooleanToDouble other = (FuncBooleanBooleanBooleanBooleanToDouble)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC) && Objects.equals(this.argD, other.argD);
        }
    }
    
    @FunctionalInterface
    public interface IFuncBooleanBooleanBooleanBooleanToDouble
    {
        double apply(final boolean p0, final boolean p1, final boolean p2, final boolean p3);
    }
}
