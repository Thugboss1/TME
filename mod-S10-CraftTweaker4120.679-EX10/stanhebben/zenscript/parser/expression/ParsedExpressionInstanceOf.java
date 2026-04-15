// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.expression.ExpressionInstanceOf;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;

public class ParsedExpressionInstanceOf extends ParsedExpression
{
    private final ParsedExpression base;
    private final ZenType type;
    
    public ParsedExpressionInstanceOf(final ZenPosition position, final ParsedExpression base, final ZenType type) {
        super(position);
        this.base = base;
        this.type = type;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        final IPartialExpression ex = this.base.compile(environment, null);
        return new ExpressionInstanceOf(this.getPosition(), ex.eval(environment), this.type);
    }
}
