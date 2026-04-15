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

public class ParsedExpressionUnary extends ParsedExpression
{
    private final ParsedExpression value;
    private final OperatorType operator;
    
    public ParsedExpressionUnary(final ZenPosition position, final ParsedExpression value, final OperatorType operator) {
        super(position);
        this.value = value;
        this.operator = operator;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        final Expression cValue = this.value.compile(environment, predictedType).eval(environment);
        return cValue.getType().unary(this.getPosition(), environment, cValue, this.operator);
    }
}
