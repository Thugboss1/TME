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

public class NodeFuncObjectObjectObjectObjectToLong<A, B, C, D> extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncObjectObjectObjectObjectToLong<A, B, C, D> function;
    private final StringFunctionPenta stringFunction;
    private final Class<A> argTypeA;
    private final Class<B> argTypeB;
    private final Class<C> argTypeC;
    private final Class<D> argTypeD;
    
    public NodeFuncObjectObjectObjectObjectToLong(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final IFuncObjectObjectObjectObjectToLong<A, B, C, D> function) {
        this(argTypeA, argTypeB, argTypeC, argTypeD, function, (a, b, c, d) -> "[ " + NodeTypes.getName(argTypeA) + ", " + NodeTypes.getName(argTypeB) + ", " + NodeTypes.getName(argTypeC) + ", " + NodeTypes.getName(argTypeD) + " -> long ] " + name + "(" + a + ", " + b + ", " + c + ", " + d + ")");
    }
    
    public NodeFuncObjectObjectObjectObjectToLong(final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<D> argTypeD, final IFuncObjectObjectObjectObjectToLong<A, B, C, D> function, final StringFunctionPenta stringFunction) {
        this.argTypeA = argTypeA;
        this.argTypeB = argTypeB;
        this.argTypeC = argTypeC;
        this.argTypeD = argTypeD;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}", "{D}");
    }
    
    @Override
    public NodeFuncObjectObjectObjectObjectToLong<A, B, C, D> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeObject<D> d = stack.popObject(this.argTypeD);
        final IExpressionNode.INodeObject<C> c = stack.popObject(this.argTypeC);
        final IExpressionNode.INodeObject<B> b = stack.popObject(this.argTypeB);
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b, c, d);
    }
    
    public FuncObjectObjectObjectObjectToLong create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB, final IExpressionNode.INodeObject<C> argC, final IExpressionNode.INodeObject<D> argD) {
        return new FuncObjectObjectObjectObjectToLong(argA, argB, argC, argD);
    }
    
    public class FuncObjectObjectObjectObjectToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeObject<B> argB;
        public final IExpressionNode.INodeObject<C> argC;
        public final IExpressionNode.INodeObject<D> argD;
        
        public FuncObjectObjectObjectObjectToLong(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB, final IExpressionNode.INodeObject<C> argC, final IExpressionNode.INodeObject<D> argD) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
            this.argD = argD;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncObjectObjectObjectObjectToLong.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate(), this.argD.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncObjectObjectObjectObjectToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncObjectObjectObjectObjectToLong(a, b, c, d), (a, b, c, d) -> new FuncObjectObjectObjectObjectToLong(a, b, c, d));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncObjectObjectObjectObjectToLong(a, b, c, d), (a, b, c, d) -> NodeConstantLong.of(NodeFuncObjectObjectObjectObjectToLong.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate(), d.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectObjectObjectObjectToLong.this.canInline) {
                if (NodeFuncObjectObjectObjectObjectToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectObjectObjectObjectToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectObjectObjectObjectToLong.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString(), this.argD.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectObjectObjectObjectToLong.this;
        }
        
        @Override
        public int hashCode() {
            return Objects.hash(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || this.getClass() != obj.getClass()) {
                return false;
            }
            final FuncObjectObjectObjectObjectToLong other = (FuncObjectObjectObjectObjectToLong)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC) && Objects.equals(this.argD, other.argD);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectObjectObjectObjectToLong<A, B, C, D>
    {
        long apply(final A p0, final B p1, final C p2, final D p3);
    }
}
