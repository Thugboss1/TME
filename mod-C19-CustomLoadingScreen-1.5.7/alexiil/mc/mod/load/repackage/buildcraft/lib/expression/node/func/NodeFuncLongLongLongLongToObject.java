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

public class NodeFuncLongLongLongLongToObject<R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncLongLongLongLongToObject<R> function;
    private final StringFunctionPenta stringFunction;
    private final Class<R> returnType;
    
    public NodeFuncLongLongLongLongToObject(final String name, final Class<R> returnType, final IFuncLongLongLongLongToObject<R> function) {
        this(returnType, function, (a, b, c, d) -> "[ long, long, long, long -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ", " + b + ", " + c + ", " + d + ")");
    }
    
    public NodeFuncLongLongLongLongToObject(final Class<R> returnType, final IFuncLongLongLongLongToObject<R> function, final StringFunctionPenta stringFunction) {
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
    public NodeFuncLongLongLongLongToObject<R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeLong d = stack.popLong();
        final IExpressionNode.INodeLong c = stack.popLong();
        final IExpressionNode.INodeLong b = stack.popLong();
        final IExpressionNode.INodeLong a = stack.popLong();
        return this.create(a, b, c, d);
    }
    
    public FuncLongLongLongLongToObject create(final IExpressionNode.INodeLong argA, final IExpressionNode.INodeLong argB, final IExpressionNode.INodeLong argC, final IExpressionNode.INodeLong argD) {
        return new FuncLongLongLongLongToObject(argA, argB, argC, argD);
    }
    
    public class FuncLongLongLongLongToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeLong argA;
        public final IExpressionNode.INodeLong argB;
        public final IExpressionNode.INodeLong argC;
        public final IExpressionNode.INodeLong argD;
        
        public FuncLongLongLongLongToObject(final IExpressionNode.INodeLong argA, final IExpressionNode.INodeLong argB, final IExpressionNode.INodeLong argC, final IExpressionNode.INodeLong argD) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
            this.argD = argD;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncLongLongLongLongToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncLongLongLongLongToObject.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate(), this.argD.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncLongLongLongLongToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncLongLongLongLongToObject(a, b, c, d), (a, b, c, d) -> new FuncLongLongLongLongToObject(a, b, c, d));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncLongLongLongLongToObject(a, b, c, d), (a, b, c, d) -> new NodeConstantObject(NodeFuncLongLongLongLongToObject.this.returnType, NodeFuncLongLongLongLongToObject.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate(), d.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncLongLongLongLongToObject.this.canInline) {
                if (NodeFuncLongLongLongLongToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncLongLongLongLongToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public String toString() {
            return NodeFuncLongLongLongLongToObject.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString(), this.argD.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncLongLongLongLongToObject.this;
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
            final FuncLongLongLongLongToObject other = (FuncLongLongLongLongToObject)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC) && Objects.equals(this.argD, other.argD);
        }
    }
    
    @FunctionalInterface
    public interface IFuncLongLongLongLongToObject<R>
    {
        R apply(final long p0, final long p1, final long p2, final long p3);
    }
}
