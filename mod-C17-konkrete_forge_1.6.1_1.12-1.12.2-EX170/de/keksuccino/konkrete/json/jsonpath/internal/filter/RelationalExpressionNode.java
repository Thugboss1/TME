// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.konkrete.json.jsonpath.internal.filter;

import de.keksuccino.konkrete.json.jsonpath.Predicate;

public class RelationalExpressionNode extends ExpressionNode
{
    private final ValueNode left;
    private final RelationalOperator relationalOperator;
    private final ValueNode right;
    
    public RelationalExpressionNode(final ValueNode left, final RelationalOperator relationalOperator, final ValueNode right) {
        this.left = left;
        this.relationalOperator = relationalOperator;
        this.right = right;
    }
    
    @Override
    public String toString() {
        if (this.relationalOperator == RelationalOperator.EXISTS) {
            return this.left.toString();
        }
        return this.left.toString() + " " + this.relationalOperator.toString() + " " + this.right.toString();
    }
    
    @Override
    public boolean apply(final Predicate.PredicateContext ctx) {
        ValueNode l = this.left;
        ValueNode r = this.right;
        if (this.left.isPathNode()) {
            l = this.left.asPathNode().evaluate(ctx);
        }
        if (this.right.isPathNode()) {
            r = this.right.asPathNode().evaluate(ctx);
        }
        final Evaluator evaluator = EvaluatorFactory.createEvaluator(this.relationalOperator);
        return evaluator != null && evaluator.evaluate(l, r, ctx);
    }
}
