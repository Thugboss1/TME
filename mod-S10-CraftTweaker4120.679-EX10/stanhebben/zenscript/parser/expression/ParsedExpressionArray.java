// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.parser.expression;

import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.expression.ExpressionAs;
import stanhebben.zenscript.expression.ExpressionArray;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenTypeArrayBasic;
import stanhebben.zenscript.type.ZenTypeArray;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.util.ZenPosition;
import java.util.List;

public class ParsedExpressionArray extends ParsedExpression
{
    private final List<ParsedExpression> contents;
    
    public ParsedExpressionArray(final ZenPosition position, final List<ParsedExpression> contents) {
        super(position);
        this.contents = contents;
    }
    
    @Override
    public IPartialExpression compile(final IEnvironmentMethod environment, final ZenType predictedType) {
        ZenType predictedBaseType = null;
        ZenTypeArrayBasic arrayType = ZenType.ANYARRAY;
        ICastingRule castingRule = null;
        if (predictedType instanceof ZenTypeArray) {
            predictedBaseType = ((ZenTypeArray)predictedType).getBaseType();
            if (predictedType instanceof ZenTypeArrayBasic) {
                arrayType = (ZenTypeArrayBasic)predictedType;
            }
        }
        else {
            castingRule = ZenType.ANYARRAY.getCastingRule(predictedType, environment);
            if (castingRule != null) {
                if (castingRule.getInputType() instanceof ZenTypeArray) {
                    predictedBaseType = ((ZenTypeArray)castingRule.getInputType()).getBaseType();
                    if (castingRule.getInputType() instanceof ZenTypeArrayBasic) {
                        arrayType = (ZenTypeArrayBasic)castingRule.getInputType();
                    }
                }
                else {
                    environment.error(this.getPosition(), "Invalid caster - any[] caster but input type is not an array");
                    castingRule = null;
                }
            }
        }
        final Expression[] cContents = new Expression[this.contents.size()];
        for (int i = 0; i < this.contents.size(); ++i) {
            cContents[i] = this.contents.get(i).compile(environment, predictedBaseType).eval(environment);
        }
        final Expression result = new ExpressionArray(this.getPosition(), arrayType, cContents);
        if (castingRule != null) {
            return new ExpressionAs(this.getPosition(), result, castingRule);
        }
        return result;
    }
    
    @Override
    public Expression compileKey(final IEnvironmentMethod environment, final ZenType predictedType) {
        if (this.contents.size() == 1 && this.contents.get(0) instanceof ParsedExpressionVariable) {
            return this.contents.get(0).compile(environment, predictedType).eval(environment);
        }
        return this.compile(environment, predictedType).eval(environment);
    }
}
