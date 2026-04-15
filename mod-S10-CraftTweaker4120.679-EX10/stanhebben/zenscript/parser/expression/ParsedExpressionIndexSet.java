// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;

public class ParsedExpressionIndexSet extends ParsedExpression
{
    private final ParsedExpression value;
    private final ParsedExpression index;
    private final ParsedExpression setValue;
    
    public ParsedExpressionIndexSet(final ZenPosition position, final ParsedExpression value, final ParsedExpression index, final ParsedExpression setValue) {
        super(position);
        this.value = value;
        this.index = index;
        this.setValue = setValue;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        final Expression cValue = this.value.compile(environment, null).eval(environment);
        final Expression cIndex = this.index.compile(environment, null).eval(environment);
        final Expression cSetValue = this.setValue.compile(environment, null).eval(environment);
        return cValue.getType().trinary(this.getPosition(), environment, cValue, cIndex, cSetValue, OperatorType.INDEXSET);
    }
}
