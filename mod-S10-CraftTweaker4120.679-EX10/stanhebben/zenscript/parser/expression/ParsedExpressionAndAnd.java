// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.expression.ExpressionAndAnd;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedExpressionAndAnd extends ParsedExpression
{
    private final ParsedExpression left;
    private final ParsedExpression right;
    
    public ParsedExpressionAndAnd(final ZenPosition position, final ParsedExpression left, final ParsedExpression right) {
        super(position);
        this.left = left;
        this.right = right;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        return new ExpressionAndAnd(this.getPosition(), this.left.compile(environment, predictedType).eval(environment), this.right.compile(environment, predictedType).eval(environment));
    }
}
