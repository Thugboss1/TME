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

public class NodeFuncLongLongToBoolean extends NodeFuncBase implements INodeFunc.INodeFuncBoolean
{
    public final IFuncLongLongToBoolean function;
    private final StringFunctionTri stringFunction;
    
    public NodeFuncLongLongToBoolean(final String name, final IFuncLongLongToBoolean function) {
        this(function, (a, b) -> "[ long, long -> boolean ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncLongLongToBoolean(final IFuncLongLongToBoolean function, final StringFunctionTri stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncLongLongToBoolean setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeBoolean getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeLong b = stack.popLong();
        final IExpressionNode.INodeLong a = stack.popLong();
        return this.create(a, b);
    }
    
    public FuncLongLongToBoolean create(final IExpressionNode.INodeLong argA, final IExpressionNode.INodeLong argB) {
        return new FuncLongLongToBoolean(argA, argB);
    }
    
    public class FuncLongLongToBoolean implements IExpressionNode.INodeBoolean, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeLong argA;
        public final IExpressionNode.INodeLong argB;
        
        public FuncLongLongToBoolean(final IExpressionNode.INodeLong argA, final IExpressionNode.INodeLong argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public boolean evaluate() {
            return NodeFuncLongLongToBoolean.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeBoolean inline() {
            if (!NodeFuncLongLongToBoolean.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncLongLongToBoolean(a, b), (a, b) -> new FuncLongLongToBoolean(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeBoolean)this, this.argA, this.argB, (a, b) -> new FuncLongLongToBoolean(a, b), (a, b) -> NodeConstantBoolean.of(NodeFuncLongLongToBoolean.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncLongLongToBoolean.this.canInline) {
                if (NodeFuncLongLongToBoolean.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncLongLongToBoolean.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncLongLongToBoolean.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncLongLongToBoolean.this;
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
            final FuncLongLongToBoolean other = (FuncLongLongToBoolean)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncLongLongToBoolean
    {
        boolean apply(final long p0, final long p1);
    }
}
