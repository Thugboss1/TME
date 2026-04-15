// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.expression.ExpressionConditional;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedExpressionConditional extends ParsedExpression
{
    private final ParsedExpression condition;
    private final ParsedExpression ifThen;
    private final ParsedExpression ifElse;
    
    public ParsedExpressionConditional(final ZenPosition position, final ParsedExpression condition, final ParsedExpression ifThen, final ParsedExpression ifElse) {
        super(position);
        this.condition = condition;
        this.ifThen = ifThen;
        this.ifElse = ifElse;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        return new ExpressionConditional(this.getPosition(), this.condition.compile(environment, ZenType.BOOL).eval(environment), this.ifThen.compile(environment, predictedType).eval(environment), this.ifElse.compile(environment, predictedType).eval(environment));
    }
}
