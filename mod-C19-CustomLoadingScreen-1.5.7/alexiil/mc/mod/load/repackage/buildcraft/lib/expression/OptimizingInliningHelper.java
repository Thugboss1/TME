// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.repackage.buildcraft.lib.expression;

import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncBase;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.NodeTypes;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.value.NodeConstantDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.node.func.NodeFuncDoubleDoubleToDouble;
import alexiil.mc.mod.load.repackage.buildcraft.lib.expression.api.IExpressionNode;

public class OptimizingInliningHelper
{
    public static IExpressionNode tryOptimizedInline(final IExpressionNode node) {
        if (isDoubleMultiply(node)) {
            final NodeFuncDoubleDoubleToDouble.FuncDoubleDoubleToDouble n = (NodeFuncDoubleDoubleToDouble.FuncDoubleDoubleToDouble)node;
            IExpressionNode.INodeDouble n2 = n.argA.inline();
            IExpressionNode.INodeDouble n3 = n.argB.inline();
            boolean hasConst = false;
            if (n2 instanceof NodeConstantDouble) {
                if (n3 instanceof NodeConstantDouble) {
                    return new NodeConstantDouble(n2.evaluate() * n3.evaluate());
                }
                hasConst = true;
            }
            else if (n3 instanceof NodeConstantDouble) {
                final IExpressionNode.INodeDouble t = n2;
                n2 = n3;
                n3 = t;
                hasConst = true;
            }
            if (hasConst) {
                if (!isDoubleMultiply(n3)) {
                    return NodeTypes.DoubleFunctions.MUL.create(n2, n3);
                }
                final NodeFuncDoubleDoubleToDouble.FuncDoubleDoubleToDouble mul2 = (NodeFuncDoubleDoubleToDouble.FuncDoubleDoubleToDouble)n3;
                if (mul2.argA instanceof NodeConstantDouble) {
                    final double c1 = n2.evaluate();
                    final double c2 = mul2.argA.evaluate();
                    return NodeTypes.DoubleFunctions.MUL.create(new NodeConstantDouble(c1 * c2), mul2.argB);
                }
            }
        }
        return null;
    }
    
    public static boolean isDoubleMultiply(final IExpressionNode node) {
        if (node instanceof NodeFuncBase.IFunctionNode) {
            final NodeFuncBase base = ((NodeFuncBase.IFunctionNode)node).getFunction();
            if (base == NodeTypes.DoubleFunctions.MUL) {
                return true;
            }
        }
        return false;
    }
}
