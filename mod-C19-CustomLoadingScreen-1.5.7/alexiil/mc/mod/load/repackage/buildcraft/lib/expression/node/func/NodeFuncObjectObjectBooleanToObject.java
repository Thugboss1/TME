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

public class NodeFuncObjectObjectBooleanToObject<A, B, R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncObjectObjectBooleanToObject<A, B, R> function;
    private final StringFunctionQuad stringFunction;
    private final Class<A> argTypeA;
    private final Class<B> argTypeB;
    private final Class<R> returnType;
    
    public NodeFuncObjectObjectBooleanToObject(final String name, final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final IFuncObjectObjectBooleanToObject<A, B, R> function) {
        this(argTypeA, argTypeB, returnType, function, (a, b, c) -> "[ " + NodeTypes.getName(argTypeA) + ", " + NodeTypes.getName(argTypeB) + ", boolean -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncObjectObjectBooleanToObject(final Class<A> argTypeA, final Class<B> argTypeB, final Class<R> returnType, final IFuncObjectObjectBooleanToObject<A, B, R> function, final StringFunctionQuad stringFunction) {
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
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncObjectObjectBooleanToObject<A, B, R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean c = stack.popBoolean();
        final IExpressionNode.INodeObject<B> b = stack.popObject(this.argTypeB);
        final IExpressionNode.INodeObject<A> a = stack.popObject(this.argTypeA);
        return this.create(a, b, c);
    }
    
    public FuncObjectObjectBooleanToObject create(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB, final IExpressionNode.INodeBoolean argC) {
        return new FuncObjectObjectBooleanToObject(argA, argB, argC);
    }
    
    public class FuncObjectObjectBooleanToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeObject<A> argA;
        public final IExpressionNode.INodeObject<B> argB;
        public final IExpressionNode.INodeBoolean argC;
        
        public FuncObjectObjectBooleanToObject(final IExpressionNode.INodeObject<A> argA, final IExpressionNode.INodeObject<B> argB, final IExpressionNode.INodeBoolean argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncObjectObjectBooleanToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncObjectObjectBooleanToObject.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncObjectObjectBooleanToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectObjectBooleanToObject(a, b, c), (a, b, c) -> new FuncObjectObjectBooleanToObject(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncObjectObjectBooleanToObject(a, b, c), (a, b, c) -> new NodeConstantObject(NodeFuncObjectObjectBooleanToObject.this.returnType, NodeFuncObjectObjectBooleanToObject.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncObjectObjectBooleanToObject.this.canInline) {
                if (NodeFuncObjectObjectBooleanToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncObjectObjectBooleanToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncObjectObjectBooleanToObject.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncObjectObjectBooleanToObject.this;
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
            final FuncObjectObjectBooleanToObject other = (FuncObjectObjectBooleanToObject)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncObjectObjectBooleanToObject<A, B, R>
    {
        R apply(final A p0, final B p1, final boolean p2);
    }
}
