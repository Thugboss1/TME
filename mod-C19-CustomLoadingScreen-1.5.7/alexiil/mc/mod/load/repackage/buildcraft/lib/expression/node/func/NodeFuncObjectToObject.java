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

public class NodeFuncObjectToObject<A, R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncObjectToObject<A, R> function;
    private final StringFunctionBi stringFunction;
    private final Class<A> argTypeA;
    private final Class<R> returnType;
    
    public NodeFuncObjectToObject(final String name, final Class<A> argTypeA, final Class<R> returnType, final IFuncObjectToObject<A, R> function) {
        this(argTypeA, returnType, function, a -> "[ " + NodeTypes.getName(argTypeA) + " -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ")");
    }
    
    public NodeFuncObjectToObject(final Class<A> argTypeA, final Class<R> returnType, final IFuncObjectToObject<A, R> function, final StringFunctionBi stringFunction) {
        this.argTypeA = argTypeA;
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
        return this.stringFunction.apply("{A}");
    }
    
    @Override
    public NodeFuncObjectToObject<A, R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a);
    }
    
    public FuncObjectToObject create(final IExpressionNode.INodeObject<A> argA) {
        return new FuncObjectToObject(argA);
    }
    
    public class FuncObjectToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        
        public FuncObjectToObject(final IExpressionNode.INodeObject<A> argA) {
            this.argA = argA;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncObjectToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncObjectToObject.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncObjectToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncObjectToObject(a), a -> new FuncObjectToObject(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, a -> new FuncObjectToObject(a), a -> new NodeConstantObject(NodeFuncObjectToObject.this.returnType, NodeFuncObjectToObject.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectToObject.this.canInline) {
                if (NodeFuncObjectToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectToObject.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectToObject.this;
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
            final FuncObjectToObject other = (FuncObjectToObject)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectToObject<A, R>
    {
        R apply(final A p0);
    }
}
