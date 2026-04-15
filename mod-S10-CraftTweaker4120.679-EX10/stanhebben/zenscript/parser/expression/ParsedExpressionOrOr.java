// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionOrOr;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedExpressionOrOr extends ParsedExpression
{
    private final ParsedExpression left;
    private final ParsedExpression right;
    
    public ParsedExpressionOrOr(final ZenPosition position, final ParsedExpression left, final ParsedExpression right) {
        super(position);
        this.left = left;
        this.right = right;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        final Expression cLeft = this.left.compile(environment, predictedType).eval(environment);
        final Expression cRight = this.right.compile(environment, predictedType).eval(environment);
        ZenType type;
        if (cRight.getType().canCastImplicit(cLeft.getType(), environment)) {
            type = cLeft.getType();
        }
        else if (cLeft.getType().canCastImplicit(cRight.getType(), environment)) {
            type = cRight.getType();
        }
        else {
            environment.error(this.getPosition(), "These types could not be unified: " + cLeft.getType() + " and " + cRight.getType());
            type = ZenType.ANY;
        }
        return new ExpressionOrOr(this.getPosition(), cLeft.cast(this.getPosition(), environment, type), cRight.cast(this.getPosition(), environment, type));
    }
}
