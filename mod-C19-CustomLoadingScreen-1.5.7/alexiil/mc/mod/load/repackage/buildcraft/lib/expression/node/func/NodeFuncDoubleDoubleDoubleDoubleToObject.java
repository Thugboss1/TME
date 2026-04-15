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

public class NodeFuncDoubleDoubleDoubleDoubleToObject<R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncDoubleDoubleDoubleDoubleToObject<R> function;
    private final StringFunctionPenta stringFunction;
    private final Class<R> returnType;
    
    public NodeFuncDoubleDoubleDoubleDoubleToObject(final String name, final Class<R> returnType, final IFuncDoubleDoubleDoubleDoubleToObject<R> function) {
        this(returnType, function, (a, b, c, d) -> "[ double, double, double, double -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ", " + b + ", " + c + ", " + d + ")");
    }
    
    public NodeFuncDoubleDoubleDoubleDoubleToObject(final Class<R> returnType, final IFuncDoubleDoubleDoubleDoubleToObject<R> function, final StringFunctionPenta stringFunction) {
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
        return this.stringFunction.apply("{A}", "{B}", "{C}", "{D}");
    }
    
    @Override
    public NodeFuncDoubleDoubleDoubleDoubleToObject<R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble d = stack.popDouble();
        final IExpressionNode.INodeDouble c = stack.popDouble();
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a, b, c, d);
    }
    
    public FuncDoubleDoubleDoubleDoubleToObject create(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC, final IExpressionNode.INodeDouble argD) {
        return new FuncDoubleDoubleDoubleDoubleToObject(argA, argB, argC, argD);
    }
    
    public class FuncDoubleDoubleDoubleDoubleToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        public final IExpressionNode.INodeDouble argB;
        public final IExpressionNode.INodeDouble argC;
        public final IExpressionNode.INodeDouble argD;
        
        public FuncDoubleDoubleDoubleDoubleToObject(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC, final IExpressionNode.INodeDouble argD) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
            this.argD = argD;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncDoubleDoubleDoubleDoubleToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncDoubleDoubleDoubleDoubleToObject.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate(), this.argD.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncDoubleDoubleDoubleDoubleToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncDoubleDoubleDoubleDoubleToObject(a, b, c, d), (a, b, c, d) -> new FuncDoubleDoubleDoubleDoubleToObject(a, b, c, d));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncDoubleDoubleDoubleDoubleToObject(a, b, c, d), (a, b, c, d) -> new NodeConstantObject(NodeFuncDoubleDoubleDoubleDoubleToObject.this.returnType, NodeFuncDoubleDoubleDoubleDoubleToObject.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate(), d.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleDoubleDoubleDoubleToObject.this.canInline) {
                if (NodeFuncDoubleDoubleDoubleDoubleToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleDoubleDoubleDoubleToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleDoubleDoubleDoubleToObject.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString(), this.argD.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleDoubleDoubleDoubleToObject.this;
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
            final FuncDoubleDoubleDoubleDoubleToObject other = (FuncDoubleDoubleDoubleDoubleToObject)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC) && Objects.equals(this.argD, other.argD);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleDoubleDoubleDoubleToObject<R>
    {
        R apply(final double p0, final double p1, final double p2, final double p3);
    }
}
