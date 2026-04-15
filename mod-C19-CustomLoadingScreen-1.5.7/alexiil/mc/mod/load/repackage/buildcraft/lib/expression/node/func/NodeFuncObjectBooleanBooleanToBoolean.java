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

public class NodeFuncObjectBooleanBooleanToBoolean<A> extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncObjectBooleanBooleanToBoolean<A> function;
    private final StringFunctionQuad stringFunction;
    private final Class<A> argTypeA;
    
    public NodeFuncObjectBooleanBooleanToBoolean(final String name, final Class<A> argTypeA, final IFuncObjectBooleanBooleanToBoolean<A> function) {
        this(argTypeA, function, (a, b, c) -> "[ " + NodeTypes.getName(argTypeA) + ", boolean, boolean -> boolean ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncObjectBooleanBooleanToBoolean(final Class<A> argTypeA, final IFuncObjectBooleanBooleanToBoolean<A> function, final StringFunctionQuad stringFunction) {
        this.argTypeA = argTypeA;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncObjectBooleanBooleanToBoolean<A> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean c = stack.popBoolean();
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b, c);
    }
    
    public FuncObjectBooleanBooleanToBoolean create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC) {
        return new FuncObjectBooleanBooleanToBoolean(argA, argB, argC);
    }
    
    public class FuncObjectBooleanBooleanToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeBoolean argB;
        public final IExpressionNode.INodeBoolean argC;
        
        public FuncObjectBooleanBooleanToBoolean(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncObjectBooleanBooleanToBoolean.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncObjectBooleanBooleanToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectBooleanBooleanToBoolean(a, b, c), (a, b, c) -> new FuncObjectBooleanBooleanToBoolean(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectBooleanBooleanToBoolean(a, b, c), (a, b, c) -> NodeConstantBoolean.of(NodeFuncObjectBooleanBooleanToBoolean.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectBooleanBooleanToBoolean.this.canInline) {
                if (NodeFuncObjectBooleanBooleanToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectBooleanBooleanToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectBooleanBooleanToBoolean.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectBooleanBooleanToBoolean.this;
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
            final FuncObjectBooleanBooleanToBoolean other = (FuncObjectBooleanBooleanToBoolean)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectBooleanBooleanToBoolean<A>
    {
        boolean apply(final A p0, final boolean p1, final boolean p2);
    }
}
