// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import java.util.Objects;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncLongLongLongLongToDouble extends NodeFuncBase implements INodeFunc.INodeFuncDouble
{
    public final IFuncLongLongLongLongToDouble function;
    private final StringFunctionPenta stringFunction;
    
    public NodeFuncLongLongLongLongToDouble(final String name, final IFuncLongLongLongLongToDouble function) {
        this(function, (a, b, c, d) -> "[ long, long, long, long -> double ] " + name + "(" + a + ", " + b + ", " + c + ", " + d + ")");
    }
    
    public NodeFuncLongLongLongLongToDouble(final IFuncLongLongLongLongToDouble function, final StringFunctionPenta stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}", "{D}");
    }
    
    @Override
    public NodeFuncLongLongLongLongToDouble setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeDouble getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeLong d = stack.popLong();
        final IExpressionNode.INodeLong c = stack.popLong();
        final IExpressionNode.INodeLong b = stack.popLong();
        final IExpressionNode.INodeLong a = stack.popLong();
        return this.create(a, b, c, d);
    }
    
    public FuncLongLongLongLongToDouble create(final IExpressionNode.INodeLong argA, final IExpressionNode.INodeLong argB, final IExpressionNode.INodeLong argC, final IExpressionNode.INodeLong argD) {
        return new FuncLongLongLongLongToDouble(argA, argB, argC, argD);
    }
    
    public class FuncLongLongLongLongToDouble implements IExpressionNode.INodeDouble, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeLong argA;
        public final IExpressionNode.INodeLong argB;
        public final IExpressionNode.INodeLong argC;
        public final IExpressionNode.INodeLong argD;
        
        public FuncLongLongLongLongToDouble(final IExpressionNode.INodeLong argA, final IExpressionNode.INodeLong argB, final IExpressionNode.INodeLong argC, final IExpressionNode.INodeLong argD) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
            this.argD = argD;
        }
        
        @Override
        public double evaluate() {
            return NodeFuncLongLongLongLongToDouble.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate(), this.argD.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeDouble inline() {
            if (!NodeFuncLongLongLongLongToDouble.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncLongLongLongLongToDouble(a, b, c, d), (a, b, c, d) -> new FuncLongLongLongLongToDouble(a, b, c, d));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeDouble)this, this.argA, this.argB, this.argC, this.argD, (a, b, c, d) -> new FuncLongLongLongLongToDouble(a, b, c, d), (a, b, c, d) -> NodeConstantDouble.of(NodeFuncLongLongLongLongToDouble.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate(), d.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncLongLongLongLongToDouble.this.canInline) {
                if (NodeFuncLongLongLongLongToDouble.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncLongLongLongLongToDouble.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC, this.argD);
        }
        
        @Override
        public String toString() {
            return NodeFuncLongLongLongLongToDouble.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString(), this.argD.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncLongLongLongLongToDouble.this;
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
            final FuncLongLongLongLongToDouble other = (FuncLongLongLongLongToDouble)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC) && Objects.equals(this.argD, other.argD);
        }
    }
    
    @FunctionalInterface
    public interface IFuncLongLongLongLongToDouble
    {
        double apply(final long p0, final long p1, final long p2, final long p3);
    }
}
