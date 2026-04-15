// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedExpressionVariable extends ParsedExpression
{
    private final String name;
    
    public ParsedExpressionVariable(final ZenPosition position, final String name) {
        super(position);
        this.name = name;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        final IPartialExpression result = environment.getValue(this.name, this.getPosition());
        if (result != null) {
            return result;
        }
        if (predictedType == null) {
            environment.error(this.getPosition(), "could not find " + this.name);
            return new ExpressionInvalid(this.getPosition());
        }
        final IPartialExpression member = predictedType.getStaticMember(this.getPosition(), environment, this.name);
        if (member == null || member.getType().getCastingRule(predictedType, environment) == null) {
            environment.error(this.getPosition(), "could not find " + this.name);
            return new ExpressionInvalid(this.getPosition());
        }
        return member;
    }
    
    @Override
    public Expression compileKey(final IEnvironmentMethod environment, final ZenType predictedType) {
        return new ExpressionString(this.getPosition(), this.name);
    }
}
