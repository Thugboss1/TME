// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.expression.partial.IPartialExpression;

public class ParsedExpressionValue extends ParsedExpression
{
    private final IPartialExpression value;
    
    public ParsedExpressionValue(final ZenPosition position, final IPartialExpression value) {
        super(position);
        if (value == null) {
            throw new IllegalArgumentException("value cannot be null");
        }
        this.value = value;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        return this.value;
    }
}
