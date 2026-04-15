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

public class NodeFuncBooleanBooleanBooleanToLong extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncBooleanBooleanBooleanToLong function;
    private final StringFunctionQuad stringFunction;
    
    public NodeFuncBooleanBooleanBooleanToLong(final String name, final IFuncBooleanBooleanBooleanToLong function) {
        this(function, (a, b, c) -> "[ boolean, boolean, boolean -> long ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncBooleanBooleanBooleanToLong(final IFuncBooleanBooleanBooleanToLong function, final StringFunctionQuad stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncBooleanBooleanBooleanToLong setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean c = stack.popBoolean();
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeBoolean a = stack.popBoolean();
        return this.create(a, b, c);
    }
    
    public FuncBooleanBooleanBooleanToLong create(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC) {
        return new FuncBooleanBooleanBooleanToLong(argA, argB, argC);
    }
    
    public class FuncBooleanBooleanBooleanToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeBoolean argA;
        public final IExpressionNode.INodeBoolean argB;
        public final IExpressionNode.INodeBoolean argC;
        
        public FuncBooleanBooleanBooleanToLong(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncBooleanBooleanBooleanToLong.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncBooleanBooleanBooleanToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncBooleanBooleanBooleanToLong(a, b, c), (a, b, c) -> new FuncBooleanBooleanBooleanToLong(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncBooleanBooleanBooleanToLong(a, b, c), (a, b, c) -> NodeConstantLong.of(NodeFuncBooleanBooleanBooleanToLong.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncBooleanBooleanBooleanToLong.this.canInline) {
                if (NodeFuncBooleanBooleanBooleanToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncBooleanBooleanBooleanToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncBooleanBooleanBooleanToLong.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncBooleanBooleanBooleanToLong.this;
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
            final FuncBooleanBooleanBooleanToLong other = (FuncBooleanBooleanBooleanToLong)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncBooleanBooleanBooleanToLong
    {
        long apply(final boolean p0, final boolean p1, final boolean p2);
    }
}
