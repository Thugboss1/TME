// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.filter;

import de.keksuccino.konkrete.json.jsonpath.Predicate;

public abstract class ExpressionNode implements Predicate
{
    public static ExpressionNode createExpressionNode(final ExpressionNode right, final LogicalOperator operator, final ExpressionNode left) {
        if (operator == LogicalOperator.AND) {
            if (right instanceof LogicalExpressionNode && ((LogicalExpressionNode)right).getOperator() == LogicalOperator.AND) {
                final LogicalExpressionNode len = (LogicalExpressionNode)right;
                return len.append(left);
            }
            return LogicalExpressionNode.createLogicalAnd(left, right);
        }
        else {
            if (right instanceof LogicalExpressionNode && ((LogicalExpressionNode)right).getOperator() == LogicalOperator.OR) {
                final LogicalExpressionNode len = (LogicalExpressionNode)right;
                return len.append(left);
            }
            return LogicalExpressionNode.createLogicalOr(left, right);
        }
    }
}
