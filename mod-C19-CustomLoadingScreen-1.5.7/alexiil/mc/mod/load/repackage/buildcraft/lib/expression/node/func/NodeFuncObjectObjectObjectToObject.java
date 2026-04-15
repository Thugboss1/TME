// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import java.util.Objects;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantObject;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncObjectObjectObjectToObject<A, B, C, R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncObjectObjectObjectToObject<A, B, C, R> function;
    private final StringFunctionQuad stringFunction;
    private final Class<A> argTypeA;
    private final Class<B> argTypeB;
    private final Class<C> argTypeC;
    private final Class<R> returnType;
    
    public NodeFuncObjectObjectObjectToObject(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<R> returnType, final IFuncObjectObjectObjectToObject<A, B, C, R> function) {
        this(argTypeA, argTypeB, argTypeC, returnType, function, (a, b, c) -> "[ " + NodeTypes.getName(argTypeA) + ", " + NodeTypes.getName(argTypeB) + ", " + NodeTypes.getName(argTypeC) + " -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncObjectObjectObjectToObject(final Class<A> argTypeA, final Class<B> argTypeB, final Class<C> argTypeC, final Class<R> returnType, final IFuncObjectObjectObjectToObject<A, B, C, R> function, final StringFunctionQuad stringFunction) {
        this.argTypeA = argTypeA;
        this.argTypeB = argTypeB;
        this.argTypeC = argTypeC;
        this.returnType = returnType;
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public Class<R> getType() {
        return this.returnType;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncObjectObjectObjectToObject<A, B, C, R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeObject<C> c = stack.popObject(this.argTypeC);
        final IExpressionNode.INodeObject<B> b = stack.popObject(this.argTypeB);
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b, c);
    }
    
    public FuncObjectObjectObjectToObject create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB, final IExpressionNode.INodeObject<C> argC) {
        return new FuncObjectObjectObjectToObject(argA, argB, argC);
    }
    
    public class FuncObjectObjectObjectToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeObject<B> argB;
        public final IExpressionNode.INodeObject<C> argC;
        
        public FuncObjectObjectObjectToObject(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB, final IExpressionNode.INodeObject<C> argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncObjectObjectObjectToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncObjectObjectObjectToObject.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncObjectObjectObjectToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectObjectObjectToObject(a, b, c), (a, b, c) -> new FuncObjectObjectObjectToObject(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectObjectObjectToObject(a, b, c), (a, b, c) -> new NodeConstantObject(NodeFuncObjectObjectObjectToObject.this.returnType, NodeFuncObjectObjectObjectToObject.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectObjectObjectToObject.this.canInline) {
                if (NodeFuncObjectObjectObjectToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectObjectObjectToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectObjectObjectToObject.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectObjectObjectToObject.this;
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
            final FuncObjectObjectObjectToObject other = (FuncObjectObjectObjectToObject)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectObjectObjectToObject<A, B, C, R>
    {
        R apply(final A p0, final B p1, final C p2);
    }
}
