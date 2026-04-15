// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.casting.ICastingRule;

public class ExpressionAs extends Expression
{
    private final Expression value;
    private final ICastingRule castingRule;
    
    public ExpressionAs(final ZenPosition position, final Expression value, final ICastingRule castingRule) {
        super(position);
        this.value = value;
        this.castingRule = castingRule;
    }
    
    @Override
    public ZenType getType() {
        return this.castingRule.getResultingType();
    }
    
    @Override
    public void compile(final boolean result, final IEnvironmentMethod environment) {
        this.value.compile(result, environment);
        if (result) {
            this.castingRule.compile(environment);
        }
    }
}
