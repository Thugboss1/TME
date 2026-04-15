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

public class NodeFuncDoubleToLong extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncDoubleToLong function;
    private final StringFunctionBi stringFunction;
    
    public NodeFuncDoubleToLong(final String name, final IFuncDoubleToLong function) {
        this(function, a -> "[ double -> long ] " + name + "(" + a + ")");
    }
    
    public NodeFuncDoubleToLong(final IFuncDoubleToLong function, final StringFunctionBi stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncDoubleToLong setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a);
    }
    
    public FuncDoubleToLong create(final IExpressionNode.INodeDouble argA) {
        return new FuncDoubleToLong(argA);
    }
    
    public class FuncDoubleToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        
        public FuncDoubleToLong(final IExpressionNode.INodeDouble argA) {
            this.argA = argA;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncDoubleToLong.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncDoubleToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncDoubleToLong(a), a -> new FuncDoubleToLong(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, a -> new FuncDoubleToLong(a), a -> NodeConstantLong.of(NodeFuncDoubleToLong.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleToLong.this.canInline) {
                if (NodeFuncDoubleToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleToLong.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleToLong.this;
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
            final FuncDoubleToLong other = (FuncDoubleToLong)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleToLong
    {
        long apply(final double p0);
    }
}
