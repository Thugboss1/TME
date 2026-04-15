// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.expression.ExpressionAs;
import stanhebben.zenscript.expression.ExpressionMap;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenTypeAssociative;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import java.util.List;

public class ParsedExpressionMap extends ParsedExpression
{
    private final List<ParsedExpression> keys;
    private final List<ParsedExpression> values;
    
    public ParsedExpressionMap(final ZenPosition position, final List<ParsedExpression> keys, final List<ParsedExpression> values) {
        super(position);
        this.keys = keys;
        this.values = values;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        ZenType predictedKeyType = null;
        ZenType predictedValueType = null;
        ICastingRule castingRule = null;
        ZenTypeAssociative mapType = ZenType.ANYMAP;
        if (predictedType instanceof ZenTypeAssociative) {
            final ZenTypeAssociative inputType = (ZenTypeAssociative)predictedType;
            predictedKeyType = inputType.getKeyType();
            predictedValueType = inputType.getValueType();
            mapType = inputType;
        }
        else {
            castingRule = ZenType.ANYMAP.getCastingRule(predictedType, environment);
            if (castingRule != null) {
                if (castingRule.getInputType() instanceof ZenTypeAssociative) {
                    final ZenTypeAssociative inputType = (ZenTypeAssociative)castingRule.getInputType();
                    predictedKeyType = inputType.getKeyType();
                    predictedValueType = inputType.getValueType();
                    mapType = inputType;
                }
                else {
                    environment.error(this.getPosition(), "Caster found for any[any] but its input is not an associative array");
                }
            }
        }
        final Expression[] cKeys = new Expression[this.keys.size()];
        final Expression[] cValues = new Expression[this.values.size()];
        for (int i = 0; i < this.keys.size(); ++i) {
            cKeys[i] = this.keys.get(i).compileKey(environment, predictedKeyType);
            cValues[i] = this.values.get(i).compile(environment, predictedValueType).eval(environment);
        }
        final Expression result = new ExpressionMap(this.getPosition(), cKeys, cValues, mapType);
        if (castingRule != null) {
            return new ExpressionAs(this.getPosition(), result, castingRule);
        }
        return result;
    }
}
