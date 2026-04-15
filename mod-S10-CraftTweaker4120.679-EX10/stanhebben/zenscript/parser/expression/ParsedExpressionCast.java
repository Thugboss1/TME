// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ParsedExpressionCast extends ParsedExpression
{
    private final ParsedExpression value;
    private final ZenType type;
    
    public ParsedExpressionCast(final ZenPosition position, final ParsedExpression value, final ZenType type) {
        super(position);
        this.value = value;
        this.type = type;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        return this.value.compile(environment, this.type).eval(environment).cast(this.getPosition(), environment, this.type);
    }
}
