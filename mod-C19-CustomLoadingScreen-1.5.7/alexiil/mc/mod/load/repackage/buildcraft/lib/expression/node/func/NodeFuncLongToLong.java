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

public class NodeFuncLongToLong extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncLongToLong function;
    private final StringFunctionBi stringFunction;
    
    public NodeFuncLongToLong(final String name, final IFuncLongToLong function) {
        this(function, a -> "[ long -> long ] " + name + "(" + a + ")");
    }
    
    public NodeFuncLongToLong(final IFuncLongToLong function, final StringFunctionBi stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncLongToLong setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeLong a = stack.popLong();
        return this.create(a);
    }
    
    public FuncLongToLong create(final IExpressionNode.INodeLong argA) {
        return new FuncLongToLong(argA);
    }
    
    public class FuncLongToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeLong argA;
        
        public FuncLongToLong(final IExpressionNode.INodeLong argA) {
            this.argA = argA;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncLongToLong.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncLongToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncLongToLong(a), a -> new FuncLongToLong(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, a -> new FuncLongToLong(a), a -> NodeConstantLong.of(NodeFuncLongToLong.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncLongToLong.this.canInline) {
                if (NodeFuncLongToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncLongToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncLongToLong.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncLongToLong.this;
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
            final FuncLongToLong other = (FuncLongToLong)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncLongToLong
    {
        long apply(final long p0);
    }
}
