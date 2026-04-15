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
import stanhebben.zenscript.annotations.CompareType;

public class ParsedExpressionCompare extends ParsedExpression
{
    private final ParsedExpression left;
    private final ParsedExpression right;
    private final CompareType type;
    
    public ParsedExpressionCompare(final ZenPosition position, final ParsedExpression left, final ParsedExpression right, final CompareType type) {
        super(position);
        this.left = left;
        this.right = right;
        this.type = type;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        final Expression cLeft = this.left.compile(environment, null).eval(environment);
        final Expression cRight = this.right.compile(environment, null).eval(environment);
        return cLeft.getType().compare(this.getPosition(), environment, cLeft, cRight, this.type);
    }
}
