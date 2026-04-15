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

public class NodeFuncObjectObjectToLong<A, B> extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncObjectObjectToLong<A, B> function;
    private final StringFunctionTri stringFunction;
    private final Class<A> argTypeA;
    private final Class<B> argTypeB;
    
    public NodeFuncObjectObjectToLong(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final IFuncObjectObjectToLong<A, B> function) {
        this(argTypeA, argTypeB, function, (a, b) -> "[ " + NodeTypes.getName(argTypeA) + ", " + NodeTypes.getName(argTypeB) + " -> long ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncObjectObjectToLong(final Class<A> argTypeA, final Class<B> argTypeB, final IFuncObjectObjectToLong<A, B> function, final StringFunctionTri stringFunction) {
        this.argTypeA = argTypeA;
        this.argTypeB = argTypeB;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncObjectObjectToLong<A, B> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeObject<B> b = stack.popObject(this.argTypeB);
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b);
    }
    
    public FuncObjectObjectToLong create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB) {
        return new FuncObjectObjectToLong(argA, argB);
    }
    
    public class FuncObjectObjectToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeObject<B> argB;
        
        public FuncObjectObjectToLong(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncObjectObjectToLong.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncObjectObjectToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncObjectObjectToLong(a, b), (a, b) -> new FuncObjectObjectToLong(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, this.argB, (a, b) -> new FuncObjectObjectToLong(a, b), (a, b) -> NodeConstantLong.of(NodeFuncObjectObjectToLong.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectObjectToLong.this.canInline) {
                if (NodeFuncObjectObjectToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectObjectToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectObjectToLong.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectObjectToLong.this;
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
            final FuncObjectObjectToLong other = (FuncObjectObjectToLong)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectObjectToLong<A, B>
    {
        long apply(final A p0, final B p1);
    }
}
