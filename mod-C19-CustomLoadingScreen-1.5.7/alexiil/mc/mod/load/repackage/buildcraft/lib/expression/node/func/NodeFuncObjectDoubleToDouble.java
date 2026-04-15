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

public class NodeFuncObjectDoubleToDouble<A> extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncObjectDoubleToDouble<A> function;
    private final StringFunctionTri stringFunction;
    private final Class<A> argTypeA;
    
    public NodeFuncObjectDoubleToDouble(final String name, final Class<A> argTypeA, final IFuncObjectDoubleToDouble<A> function) {
        this(argTypeA, function, (a, b) -> "[ " + NodeTypes.getName(argTypeA) + ", double -> double ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncObjectDoubleToDouble(final Class<A> argTypeA, final IFuncObjectDoubleToDouble<A> function, final StringFunctionTri stringFunction) {
        this.argTypeA = argTypeA;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncObjectDoubleToDouble<A> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b);
    }
    
    public FuncObjectDoubleToDouble create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeDouble argB) {
        return new FuncObjectDoubleToDouble(argA, argB);
    }
    
    public class FuncObjectDoubleToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeDouble argB;
        
        public FuncObjectDoubleToDouble(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeDouble argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncObjectDoubleToDouble.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncObjectDoubleToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncObjectDoubleToDouble(a, b), (a, b) -> new FuncObjectDoubleToDouble(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, this.argB, (a, b) -> new FuncObjectDoubleToDouble(a, b), (a, b) -> NodeConstantDouble.of(NodeFuncObjectDoubleToDouble.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectDoubleToDouble.this.canInline) {
                if (NodeFuncObjectDoubleToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectDoubleToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectDoubleToDouble.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectDoubleToDouble.this;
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
            final FuncObjectDoubleToDouble other = (FuncObjectDoubleToDouble)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectDoubleToDouble<A>
    {
        double apply(final A p0, final double p1);
    }
}
