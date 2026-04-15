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
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncObjectDoubleDoubleToBoolean<A> extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncObjectDoubleDoubleToBoolean<A> function;
    private final StringFunctionQuad stringFunction;
    private final Class<A> argTypeA;
    
    public NodeFuncObjectDoubleDoubleToBoolean(final String name, final Class<A> argTypeA, final IFuncObjectDoubleDoubleToBoolean<A> function) {
        this(argTypeA, function, (a, b, c) -> "[ " + NodeTypes.getName(argTypeA) + ", double, double -> boolean ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncObjectDoubleDoubleToBoolean(final Class<A> argTypeA, final IFuncObjectDoubleDoubleToBoolean<A> function, final StringFunctionQuad stringFunction) {
        this.argTypeA = argTypeA;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncObjectDoubleDoubleToBoolean<A> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble c = stack.popDouble();
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b, c);
    }
    
    public FuncObjectDoubleDoubleToBoolean create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
        return new FuncObjectDoubleDoubleToBoolean(argA, argB, argC);
    }
    
    public class FuncObjectDoubleDoubleToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeDouble argB;
        public final IExpressionNode.INodeDouble argC;
        
        public FuncObjectDoubleDoubleToBoolean(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncObjectDoubleDoubleToBoolean.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncObjectDoubleDoubleToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectDoubleDoubleToBoolean(a, b, c), (a, b, c) -> new FuncObjectDoubleDoubleToBoolean(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectDoubleDoubleToBoolean(a, b, c), (a, b, c) -> NodeConstantBoolean.of(NodeFuncObjectDoubleDoubleToBoolean.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectDoubleDoubleToBoolean.this.canInline) {
                if (NodeFuncObjectDoubleDoubleToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectDoubleDoubleToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectDoubleDoubleToBoolean.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectDoubleDoubleToBoolean.this;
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
            final FuncObjectDoubleDoubleToBoolean other = (FuncObjectDoubleDoubleToBoolean)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectDoubleDoubleToBoolean<A>
    {
        boolean apply(final A p0, final double p1, final double p2);
    }
}
