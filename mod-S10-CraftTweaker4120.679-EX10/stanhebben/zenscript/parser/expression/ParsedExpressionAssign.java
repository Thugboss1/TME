// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedExpressionAssign extends ParsedExpression
{
    private final ParsedExpression left;
    private final ParsedExpression right;
    
    public ParsedExpressionAssign(final ZenPosition position, final ParsedExpression left, final ParsedExpression right) {
        super(position);
        this.left = left;
        this.right = right;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        final IPartialExpression cLeft = this.left.compile(environment, predictedType);
        return cLeft.assign(this.getPosition(), environment, this.right.compile(environment, cLeft.getType()).eval(environment));
    }
}
