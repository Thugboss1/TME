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
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncObjectBooleanToLong<A> extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncObjectBooleanToLong<A> function;
    private final StringFunctionTri stringFunction;
    private final Class<A> argTypeA;
    
    public NodeFuncObjectBooleanToLong(final String name, final Class<A> argTypeA, final IFuncObjectBooleanToLong<A> function) {
        this(argTypeA, function, (a, b) -> "[ " + NodeTypes.getName(argTypeA) + ", boolean -> long ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncObjectBooleanToLong(final Class<A> argTypeA, final IFuncObjectBooleanToLong<A> function, final StringFunctionTri stringFunction) {
        this.argTypeA = argTypeA;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncObjectBooleanToLong<A> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b);
    }
    
    public FuncObjectBooleanToLong create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeBoolean argB) {
        return new FuncObjectBooleanToLong(argA, argB);
    }
    
    public class FuncObjectBooleanToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeBoolean argB;
        
        public FuncObjectBooleanToLong(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeBoolean argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncObjectBooleanToLong.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncObjectBooleanToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncObjectBooleanToLong(a, b), (a, b) -> new FuncObjectBooleanToLong(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, this.argB, (a, b) -> new FuncObjectBooleanToLong(a, b), (a, b) -> NodeConstantLong.of(NodeFuncObjectBooleanToLong.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectBooleanToLong.this.canInline) {
                if (NodeFuncObjectBooleanToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectBooleanToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectBooleanToLong.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectBooleanToLong.this;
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
            final FuncObjectBooleanToLong other = (FuncObjectBooleanToLong)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectBooleanToLong<A>
    {
        long apply(final A p0, final boolean p1);
    }
}
