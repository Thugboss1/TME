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

public class NodeFuncDoubleDoubleDoubleToObject<R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncDoubleDoubleDoubleToObject<R> function;
    private final StringFunctionQuad stringFunction;
    private final Class<R> returnType;
    
    public NodeFuncDoubleDoubleDoubleToObject(final String name, final Class<R> returnType, final IFuncDoubleDoubleDoubleToObject<R> function) {
        this(returnType, function, (a, b, c) -> "[ double, double, double -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncDoubleDoubleDoubleToObject(final Class<R> returnType, final IFuncDoubleDoubleDoubleToObject<R> function, final StringFunctionQuad stringFunction) {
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
    public NodeFuncDoubleDoubleDoubleToObject<R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble c = stack.popDouble();
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a, b, c);
    }
    
    public FuncDoubleDoubleDoubleToObject create(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
        return new FuncDoubleDoubleDoubleToObject(argA, argB, argC);
    }
    
    public class FuncDoubleDoubleDoubleToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        public final IExpressionNode.INodeDouble argB;
        public final IExpressionNode.INodeDouble argC;
        
        public FuncDoubleDoubleDoubleToObject(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncDoubleDoubleDoubleToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncDoubleDoubleDoubleToObject.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncDoubleDoubleDoubleToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncDoubleDoubleDoubleToObject(a, b, c), (a, b, c) -> new FuncDoubleDoubleDoubleToObject(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncDoubleDoubleDoubleToObject(a, b, c), (a, b, c) -> new NodeConstantObject(NodeFuncDoubleDoubleDoubleToObject.this.returnType, NodeFuncDoubleDoubleDoubleToObject.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleDoubleDoubleToObject.this.canInline) {
                if (NodeFuncDoubleDoubleDoubleToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleDoubleDoubleToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleDoubleDoubleToObject.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleDoubleDoubleToObject.this;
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
            final FuncDoubleDoubleDoubleToObject other = (FuncDoubleDoubleDoubleToObject)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleDoubleDoubleToObject<R>
    {
        R apply(final double p0, final double p1, final double p2);
    }
}
