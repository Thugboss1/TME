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
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncObjectBooleanToDouble<A> extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncObjectBooleanToDouble<A> function;
    private final StringFunctionTri stringFunction;
    private final Class<A> argTypeA;
    
    public NodeFuncObjectBooleanToDouble(final String name, final Class<A> argTypeA, final IFuncObjectBooleanToDouble<A> function) {
        this(argTypeA, function, (a, b) -> "[ " + NodeTypes.getName(argTypeA) + ", boolean -> double ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncObjectBooleanToDouble(final Class<A> argTypeA, final IFuncObjectBooleanToDouble<A> function, final StringFunctionTri stringFunction) {
        this.argTypeA = argTypeA;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncObjectBooleanToDouble<A> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b);
    }
    
    public FuncObjectBooleanToDouble create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeBoolean argB) {
        return new FuncObjectBooleanToDouble(argA, argB);
    }
    
    public class FuncObjectBooleanToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeBoolean argB;
        
        public FuncObjectBooleanToDouble(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeBoolean argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncObjectBooleanToDouble.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncObjectBooleanToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncObjectBooleanToDouble(a, b), (a, b) -> new FuncObjectBooleanToDouble(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, this.argB, (a, b) -> new FuncObjectBooleanToDouble(a, b), (a, b) -> NodeConstantDouble.of(NodeFuncObjectBooleanToDouble.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectBooleanToDouble.this.canInline) {
                if (NodeFuncObjectBooleanToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectBooleanToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectBooleanToDouble.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectBooleanToDouble.this;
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
            final FuncObjectBooleanToDouble other = (FuncObjectBooleanToDouble)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectBooleanToDouble<A>
    {
        double apply(final A p0, final boolean p1);
    }
}
