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

public class NodeFuncObjectObjectToObject<A, B, R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncObjectObjectToObject<A, B, R> function;
    private final StringFunctionTri stringFunction;
    private final Class<A> argTypeA;
    private final Class<B> argTypeB;
    private final Class<R> returnType;
    
    public NodeFuncObjectObjectToObject(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final IFuncObjectObjectToObject<A, B, R> function) {
        this(argTypeA, argTypeB, returnType, function, (a, b) -> "[ " + NodeTypes.getName(argTypeA) + ", " + NodeTypes.getName(argTypeB) + " -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ", " + b + ")");
    }
    
    public NodeFuncObjectObjectToObject(final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final IFuncObjectObjectToObject<A, B, R> function, final StringFunctionTri stringFunction) {
        this.argTypeA = argTypeA;
        this.argTypeB = argTypeB;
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
        return this.stringFunction.apply("{A}", "{B}");
    }
    
    @Override
    public NodeFuncObjectObjectToObject<A, B, R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeObject<B> b = stack.popObject(this.argTypeB);
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b);
    }
    
    public FuncObjectObjectToObject create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB) {
        return new FuncObjectObjectToObject(argA, argB);
    }
    
    public class FuncObjectObjectToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeObject<B> argB;
        
        public FuncObjectObjectToObject(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB) {
            this.argA = argA;
            this.argB = argB;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncObjectObjectToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncObjectObjectToObject.this.function.apply(this.argA.evaluate(), this.argB.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncObjectObjectToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, (a, b) -> new FuncObjectObjectToObject(a, b), (a, b) -> new FuncObjectObjectToObject(a, b));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, this.argB, (a, b) -> new FuncObjectObjectToObject(a, b), (a, b) -> new NodeConstantObject(NodeFuncObjectObjectToObject.this.returnType, NodeFuncObjectObjectToObject.this.function.apply(a.evaluate(), b.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectObjectToObject.this.canInline) {
                if (NodeFuncObjectObjectToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectObjectToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectObjectToObject.this.stringFunction.apply(this.argA.toString(), this.argB.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectObjectToObject.this;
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
            final FuncObjectObjectToObject other = (FuncObjectObjectToObject)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectObjectToObject<A, B, R>
    {
        R apply(final A p0, final B p1);
    }
}
