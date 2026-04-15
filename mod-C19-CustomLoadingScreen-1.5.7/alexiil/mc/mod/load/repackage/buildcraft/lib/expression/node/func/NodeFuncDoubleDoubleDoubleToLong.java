// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func;

import java.util.Objects;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependancyVisitor;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantLong;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.NodeInliningHelper;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IDependantNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.InvalidExpressionException;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeStack;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.INodeFunc;

public class NodeFuncDoubleDoubleDoubleToLong extends NodeFuncBase implements INodeFunc.INodeFuncLong
{
    public final IFuncDoubleDoubleDoubleToLong function;
    private final StringFunctionQuad stringFunction;
    
    public NodeFuncDoubleDoubleDoubleToLong(final String name, final IFuncDoubleDoubleDoubleToLong function) {
        this(function, (a, b, c) -> "[ double, double, double -> long ] " + name + "(" + a + ", " + b + ", " + c + ")");
    }
    
    public NodeFuncDoubleDoubleDoubleToLong(final IFuncDoubleDoubleDoubleToLong function, final StringFunctionQuad stringFunction) {
        this.function = function;
        this.stringFunction = stringFunction;
    }
    
    @Override
    public String toString() {
        return this.stringFunction.apply("{A}", "{B}", "{C}");
    }
    
    @Override
    public NodeFuncDoubleDoubleDoubleToLong setNeverInline() {
        super.setNeverInline();
        return this;
    }
    
    @Override
    public IExpressionNode.INodeLong getNode(final INodeStack stack) throws InvalidExpressionException {
        final IExpressionNode.INodeDouble c = stack.popDouble();
        final IExpressionNode.INodeDouble b = stack.popDouble();
        final IExpressionNode.INodeDouble a = stack.popDouble();
        return this.create(a, b, c);
    }
    
    public FuncDoubleDoubleDoubleToLong create(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
        return new FuncDoubleDoubleDoubleToLong(argA, argB, argC);
    }
    
    public class FuncDoubleDoubleDoubleToLong implements IExpressionNode.INodeLong, IDependantNode, IFunctionNode
    {
        public final IExpressionNode.INodeDouble argA;
        public final IExpressionNode.INodeDouble argB;
        public final IExpressionNode.INodeDouble argC;
        
        public FuncDoubleDoubleDoubleToLong(final IExpressionNode.INodeDouble argA, final IExpressionNode.INodeDouble argB, final IExpressionNode.INodeDouble argC) {
            this.argA = argA;
            this.argB = argB;
            this.argC = argC;
        }
        
        @Override
        public long evaluate() {
            return NodeFuncDoubleDoubleDoubleToLong.this.function.apply(this.argA.evaluate(), this.argB.evaluate(), this.argC.evaluate());
        }
        
        @Override
        public IExpressionNode.INodeLong inline() {
            if (!NodeFuncDoubleDoubleDoubleToLong.this.canInline) {
                return NodeInliningHelper.tryInline(this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncDoubleDoubleDoubleToLong(a, b, c), (a, b, c) -> new FuncDoubleDoubleDoubleToLong(a, b, c));
            }
            return NodeInliningHelper.tryInline((IExpressionNode.INodeLong)this, this.argA, this.argB, this.argC, (a, b, c) -> new FuncDoubleDoubleDoubleToLong(a, b, c), (a, b, c) -> NodeConstantLong.of(NodeFuncDoubleDoubleDoubleToLong.this.function.apply(a.evaluate(), b.evaluate(), c.evaluate())));
        }
        
        @Override
        public void visitDependants(final IDependancyVisitor visitor) {
            if (!NodeFuncDoubleDoubleDoubleToLong.this.canInline) {
                if (NodeFuncDoubleDoubleDoubleToLong.this.function instanceof IDependantNode) {
                    visitor.dependOn((IDependantNode)NodeFuncDoubleDoubleDoubleToLong.this.function);
                }
                else {
                    visitor.dependOnExplictly(this);
                }
            }
            visitor.dependOn(this.argA, this.argB, this.argC);
        }
        
        @Override
        public String toString() {
            return NodeFuncDoubleDoubleDoubleToLong.this.stringFunction.apply(this.argA.toString(), this.argB.toString(), this.argC.toString());
        }
        
        @Override
        public NodeFuncBase getFunction() {
            return NodeFuncDoubleDoubleDoubleToLong.this;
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
            final FuncDoubleDoubleDoubleToLong other = (FuncDoubleDoubleDoubleToLong)obj;
            return Objects.equals(this.argA, other.argA) && Objects.equals(this.argB, other.argB) && Objects.equals(this.argC, other.argC);
        }
    }
    
    @FunctionalInterface
    public interface IFuncDoubleDoubleDoubleToLong
    {
        long apply(final double p0, final double p1, final double p2);
    }
}
