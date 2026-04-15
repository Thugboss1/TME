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

public class NodeFuncObjectBooleanBooleanToObject<A, R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncObjectBooleanBooleanToObject<A, R> function;
    private final StringFunctionQuad stringFunction;
    private final Class<A> argTypeA;
    private final Class<R> returnType;
    
    public NodeFuncObjectBooleanBooleanToObject(final String name, final Class<A> argTypeA, final Class<R> returnType, final IFuncObjectBooleanBooleanToObject<A, R> function) {
        this(argTypeA, returnType, function, (a, b, c) -> "[ " + NodeTypes.getName(argTypeA) + ", boolean, boolean -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncObjectBooleanBooleanToObject(final Class<A> argTypeA, final Class<R> returnType, final IFuncObjectBooleanBooleanToObject<A, R> function, final StringFunctionQuad stringFunction) {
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
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncObjectBooleanBooleanToObject<A, R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean c = stack.popBoolean();
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b, c);
    }
    
    public FuncObjectBooleanBooleanToObject create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC) {
        return new FuncObjectBooleanBooleanToObject(argA, argB, argC);
    }
    
    public class FuncObjectBooleanBooleanToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeBoolean argB;
        public final IExpressionNode.INodeBoolean argC;
        
        public FuncObjectBooleanBooleanToObject(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncObjectBooleanBooleanToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncObjectBooleanBooleanToObject.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncObjectBooleanBooleanToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectBooleanBooleanToObject(a, b, c), (a, b, c) -> new FuncObjectBooleanBooleanToObject(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectBooleanBooleanToObject(a, b, c), (a, b, c) -> new NodeConstantObject(NodeFuncObjectBooleanBooleanToObject.this.returnType, NodeFuncObjectBooleanBooleanToObject.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectBooleanBooleanToObject.this.canInline) {
                if (NodeFuncObjectBooleanBooleanToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectBooleanBooleanToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectBooleanBooleanToObject.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectBooleanBooleanToObject.this;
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
            final FuncObjectBooleanBooleanToObject other = (FuncObjectBooleanBooleanToObject)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectBooleanBooleanToObject<A, R>
    {
        R apply(final A p0, final boolean p1, final boolean p2);
    }
}
