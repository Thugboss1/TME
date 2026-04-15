// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.filter;

import java.util.Iterator;
import de.keksuccino.konkrete.json.jsonpath.Predicate;
import de.keksuccino.konkrete.json.jsonpath.internal.Utils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class LogicalExpressionNode extends ExpressionNode
{
    protected List<ExpressionNode> chain;
    private final LogicalOperator operator;
    
    public static ExpressionNode createLogicalNot(final ExpressionNode op) {
        return new LogicalExpressionNode(op, LogicalOperator.NOT, null);
    }
    
    public static LogicalExpressionNode createLogicalOr(final ExpressionNode left, final ExpressionNode right) {
        return new LogicalExpressionNode(left, LogicalOperator.OR, right);
    }
    
    public static LogicalExpressionNode createLogicalOr(final Collection<ExpressionNode> operands) {
        return new LogicalExpressionNode(LogicalOperator.OR, operands);
    }
    
    public static LogicalExpressionNode createLogicalAnd(final ExpressionNode left, final ExpressionNode right) {
        return new LogicalExpressionNode(left, LogicalOperator.AND, right);
    }
    
    public static LogicalExpressionNode createLogicalAnd(final Collection<ExpressionNode> operands) {
        return new LogicalExpressionNode(LogicalOperator.AND, operands);
    }
    
    private LogicalExpressionNode(final ExpressionNode left, final LogicalOperator operator, final ExpressionNode right) {
        (this.chain = new ArrayList<ExpressionNode>()).add(left);
        this.chain.add(right);
        this.operator = operator;
    }
    
    private LogicalExpressionNode(final LogicalOperator operator, final Collection<ExpressionNode> operands) {
        (this.chain = new ArrayList<ExpressionNode>()).addAll(operands);
        this.operator = operator;
    }
    
    public LogicalExpressionNode and(final LogicalExpressionNode other) {
        return createLogicalAnd(this, other);
    }
    
    public LogicalExpressionNode or(final LogicalExpressionNode other) {
        return createLogicalOr(this, other);
    }
    
    public LogicalOperator getOperator() {
        return this.operator;
    }
    
    public LogicalExpressionNode append(final ExpressionNode expressionNode) {
        this.chain.add(0, expressionNode);
        return this;
    }
    
    @Override
    public String toString() {
        return "(" + Utils.join(" " + this.operator.getOperatorString() + " ", this.chain) + ")";
    }
    
    @Override
    public boolean apply(final Predicate.PredicateContext ctx) {
        if (this.operator == LogicalOperator.OR) {
            for (final ExpressionNode expression : this.chain) {
                if (expression.apply(ctx)) {
                    return true;
                }
            }
            return false;
        }
        if (this.operator == LogicalOperator.AND) {
            for (final ExpressionNode expression : this.chain) {
                if (!expression.apply(ctx)) {
                    return false;
                }
            }
            return true;
        }
        final ExpressionNode expression2 = this.chain.get(0);
        return !expression2.apply(ctx);
    }
}
