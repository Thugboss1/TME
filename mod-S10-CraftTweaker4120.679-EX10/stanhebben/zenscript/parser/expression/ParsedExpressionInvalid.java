// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedExpressionInvalid extends ParsedExpression
{
    public ParsedExpressionInvalid(final ZenPosition position) {
        super(position);
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        return new ExpressionInvalid(this.getPosition(), (predictedType == null) ? ZenType.ANY : predictedType);
    }
}
