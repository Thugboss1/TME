// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import java.util.Objects;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncDoubleDoubleToLong extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncDoubleDoubleToLong function;
    private final StringFunctionTri stringFunction;
    
    public NodeFuncDoubleDoubleToLong(final String name, final IFuncDoubleDoubleToLong function) {
        this(function, (a, b) -> "[ double, double -> long ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncDoubleDoubleToLong(final IFuncDoubleDoubleToLong function, final StringFunctionTri stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncDoubleDoubleToLong setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a, b);
    }
    
    public FuncDoubleDoubleToLong create(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB) {
        return new FuncDoubleDoubleToLong(argA, argB);
    }
    
    public class FuncDoubleDoubleToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        public final IExpressionNode.INodeDouble argB;
        
        public FuncDoubleDoubleToLong(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncDoubleDoubleToLong.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncDoubleDoubleToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncDoubleDoubleToLong(a, b), (a, b) -> new FuncDoubleDoubleToLong(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, this.argB, (a, b) -> new FuncDoubleDoubleToLong(a, b), (a, b) -> NodeConstantLong.of(NodeFuncDoubleDoubleToLong.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleDoubleToLong.this.canInline) {
                if (NodeFuncDoubleDoubleToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleDoubleToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleDoubleToLong.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleDoubleToLong.this;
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
            final FuncDoubleDoubleToLong other = (FuncDoubleDoubleToLong)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleDoubleToLong
    {
        long apply(final double p0, final double p1);
    }
}
