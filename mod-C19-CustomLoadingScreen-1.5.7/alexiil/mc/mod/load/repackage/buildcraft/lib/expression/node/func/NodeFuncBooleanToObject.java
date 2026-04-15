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

public class NodeFuncBooleanToObject<R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncBooleanToObject<R> function;
    private final StringFunctionBi stringFunction;
    private final Class<R> returnType;
    
    public NodeFuncBooleanToObject(final String name, final Class<R> returnType, final IFuncBooleanToObject<R> function) {
        this(returnType, function, a -> "[ boolean -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ")");
    }
    
    public NodeFuncBooleanToObject(final Class<R> returnType, final IFuncBooleanToObject<R> function, final StringFunctionBi stringFunction) {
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
    public NodeFuncBooleanToObject<R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean a = stack.popBoolean();
        return this.create(a);
    }
    
    public FuncBooleanToObject create(final IExpressionNode.INodeBoolean argA) {
        return new FuncBooleanToObject(argA);
    }
    
    public class FuncBooleanToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeBoolean argA;
        
        public FuncBooleanToObject(final IExpressionNode.INodeBoolean argA) {
            this.argA = argA;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncBooleanToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncBooleanToObject.this.function.apply(this.argA.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncBooleanToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, a -> new FuncBooleanToObject(a), a -> new FuncBooleanToObject(a));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, a -> new FuncBooleanToObject(a), a -> new NodeConstantObject(NodeFuncBooleanToObject.this.returnType, NodeFuncBooleanToObject.this.function.apply(a.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncBooleanToObject.this.canInline) {
                if (NodeFuncBooleanToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncBooleanToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA);
        }
        
        @Override
        public String toString() {
            return NodeFuncBooleanToObject.this.stringFunction.apply(this.argA.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncBooleanToObject.this;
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
            final FuncBooleanToObject other = (FuncBooleanToObject)obj;
            return Objects.equals(this.argA, other.argA);
        }
    }
    
    @FunctionalInterface
    public interface IFuncBooleanToObject<R>
    {
        R apply(final boolean p0);
    }
}
