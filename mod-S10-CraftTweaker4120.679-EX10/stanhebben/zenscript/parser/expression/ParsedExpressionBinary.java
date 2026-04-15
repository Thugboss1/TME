// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.annotations.OperatorType;

public class ParsedExpressionBinary extends ParsedExpression
{
    private final ParsedExpression left;
    private final ParsedExpression right;
    private final OperatorType operator;
    
    public ParsedExpressionBinary(final ZenPosition position, final ParsedExpression left, final ParsedExpression right, final OperatorType operator) {
        super(position);
        this.left = left;
        this.right = right;
        this.operator = operator;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        final Expression cLeft = this.left.compile(environment, predictedType).eval(environment);
        final Expression cRight = this.right.compile(environment, predictedType).eval(environment);
        return cLeft.getType().binary(this.getPosition(), environment, cLeft, cRight, this.operator);
    }
}
