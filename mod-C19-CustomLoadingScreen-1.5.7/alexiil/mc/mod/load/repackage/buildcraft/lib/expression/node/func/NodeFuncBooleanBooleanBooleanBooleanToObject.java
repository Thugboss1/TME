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

public class NodeFuncBooleanBooleanBooleanBooleanToObject<R> extends NodeFuncBase implements INodeFunc.INodeFuncObject<R>
{
    public final IFuncBooleanBooleanBooleanBooleanToObject<R> function;
    private final StringFunctionPenta stringFunction;
    private final Class<R> returnType;
    
    public NodeFuncBooleanBooleanBooleanBooleanToObject(final String name, final Class<R> returnType, final IFuncBooleanBooleanBooleanBooleanToObject<R> function) {
        this(returnType, function, (a, b, c, d) -> "[ boolean, boolean, boolean, boolean -> " + NodeTypes.getName(returnType) + " ] " + name + "(" + a + ", " + b + ", " + c + ", " + d + ")");
    }
    
    public NodeFuncBooleanBooleanBooleanBooleanToObject(final Class<R> returnType, final IFuncBooleanBooleanBooleanBooleanToObject<R> function, final StringFunctionPenta stringFunction) {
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
    public NodeFuncBooleanBooleanBooleanBooleanToObject<R> setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeObject<R> getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeBoolean d = stack.popBoolean();
        final IExpressionNode.INodeBoolean c = stack.popBoolean();
        final IExpressionNode.INodeBoolean b = stack.popBoolean();
        final IExpressionNode.INodeBoolean a = stack.popBoolean();
        return this.create(a, b, c, d);
    }
    
    public FuncBooleanBooleanBooleanBooleanToObject create(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC, final IExpressionNode.INodeBoolean argD) {
        return new FuncBooleanBooleanBooleanBooleanToObject(argA, argB, argC, argD);
    }
    
    public class FuncBooleanBooleanBooleanBooleanToObject implements IExpressionNode.INodeObject<R>, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeBoolean argA;
        public final IExpressionNode.INodeBoolean argB;
        public final IExpressionNode.INodeBoolean argC;
        public final IExpressionNode.INodeBoolean argD;
        
        public FuncBooleanBooleanBooleanBooleanToObject(final IExpressionNode.INodeBoolean argA, final IExpressionNode.INodeBoolean argB, final IExpressionNode.INodeBoolean argC, final IExpressionNode.INodeBoolean argD) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
            this.argD = argD;
        }
        
        @Override
        public Class<R> getType() {
            return NodeFuncBooleanBooleanBooleanBooleanToObject.this.returnType;
        }
        
        @Override
        public R evaluate() {
            return NodeFuncBooleanBooleanBooleanBooleanToObject.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate(), this.argD.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeObject<R> inline() {
            if (!NodeFuncBooleanBooleanBooleanBooleanToObject.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncBooleanBooleanBooleanBooleanToObject(a, b, c, d), (a, b, c, d) -> new FuncBooleanBooleanBooleanBooleanToObject(a, b, c, d));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeObject<R>)this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncBooleanBooleanBooleanBooleanToObject(a, b, c, d), (a, b, c, d) -> new NodeConstantObject(NodeFuncBooleanBooleanBooleanBooleanToObject.this.returnType, NodeFuncBooleanBooleanBooleanBooleanToObject.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate(), d.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncBooleanBooleanBooleanBooleanToObject.this.canInline) {
                if (NodeFuncBooleanBooleanBooleanBooleanToObject.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncBooleanBooleanBooleanBooleanToObject.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public String toString() {
            return NodeFuncBooleanBooleanBooleanBooleanToObject.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString(), this.argD.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncBooleanBooleanBooleanBooleanToObject.this;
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
            final FuncBooleanBooleanBooleanBooleanToObject other = (FuncBooleanBooleanBooleanBooleanToObject)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC) && Objects.equals(this.argD, other.argD);
        }
    }
    
    @FunctionalInterface
    public interface IFuncBooleanBooleanBooleanBooleanToObject<R>
    {
        R apply(final boolean p0, final boolean p1, final boolean p2, final boolean p3);
    }
}
