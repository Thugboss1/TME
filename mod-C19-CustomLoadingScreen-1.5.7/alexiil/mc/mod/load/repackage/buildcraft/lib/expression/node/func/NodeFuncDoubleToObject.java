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

public class NodeFuncDoubleToObject<R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncDoubleToObject<R> function;
    private final StringFunctionBi stringFunction;
    private final Class<R> returnType;
    
    public NodeFuncDoubleToObject(final String name, final Class<R> returnType, final IFuncDoubleToObject<R> function) {
        this(returnType, function, a -> "[ double -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ")");
    }
    
    public NodeFuncDoubleToObject(final Class<R> returnType, final IFuncDoubleToObject<R> function, final StringFunctionBi stringFunction) {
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
    public NodeFuncDoubleToObject<R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a);
    }
    
    public FuncDoubleToObject create(final IExpressionNode.INodeDouble argA) {
        return new FuncDoubleToObject(argA);
    }
    
    public class FuncDoubleToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        
        public FuncDoubleToObject(final IExpressionNode.INodeDouble argA) {
            this.argA = argA;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncDoubleToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncDoubleToObject.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncDoubleToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncDoubleToObject(a), a -> new FuncDoubleToObject(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, a -> new FuncDoubleToObject(a), a -> new NodeConstantObject(NodeFuncDoubleToObject.this.returnType, NodeFuncDoubleToObject.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleToObject.this.canInline) {
                if (NodeFuncDoubleToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleToObject.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleToObject.this;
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
            final FuncDoubleToObject other = (FuncDoubleToObject)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleToObject<R>
    {
        R apply(final double p0);
    }
}
