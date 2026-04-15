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

public class NodeFuncBooleanBooleanToLong extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncBooleanBooleanToLong function;
    private final StringFunctionTri stringFunction;
    
    public NodeFuncBooleanBooleanToLong(final String name, final IFuncBooleanBooleanToLong function) {
        this(function, (a, b) -> "[ boolean, boolean -> long ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncBooleanBooleanToLong(final IFuncBooleanBooleanToLong function, final StringFunctionTri stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncBooleanBooleanToLong setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeBoolean a = stack.popBoolean();
        return this.create(a, b);
    }
    
    public FuncBooleanBooleanToLong create(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB) {
        return new FuncBooleanBooleanToLong(argA, argB);
    }
    
    public class FuncBooleanBooleanToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeBoolean argA;
        public final IExpressionNode.INodeBoolean argB;
        
        public FuncBooleanBooleanToLong(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncBooleanBooleanToLong.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncBooleanBooleanToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncBooleanBooleanToLong(a, b), (a, b) -> new FuncBooleanBooleanToLong(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, this.argB, (a, b) -> new FuncBooleanBooleanToLong(a, b), (a, b) -> NodeConstantLong.of(NodeFuncBooleanBooleanToLong.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncBooleanBooleanToLong.this.canInline) {
                if (NodeFuncBooleanBooleanToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncBooleanBooleanToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncBooleanBooleanToLong.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncBooleanBooleanToLong.this;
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
            final FuncBooleanBooleanToLong other = (FuncBooleanBooleanToLong)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncBooleanBooleanToLong
    {
        long apply(final boolean p0, final boolean p1);
    }
}
