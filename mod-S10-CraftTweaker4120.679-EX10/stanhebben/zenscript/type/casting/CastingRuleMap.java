// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenTypeAssociative;

public class CastingRuleMap implements ICastingRule
{
    private final ICastingRule keyRule;
    private final ICastingRule valueRule;
    private final ZenTypeAssociative fromType;
    private final ZenTypeAssociative toType;
    
    public CastingRuleMap(final ICastingRule keyRule, final ICastingRule valueRule, final ZenTypeAssociative fromType, final ZenTypeAssociative toType) {
        this.keyRule = keyRule;
        this.valueRule = valueRule;
        this.fromType = fromType;
        this.toType = toType;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        throw new UnsupportedOperationException("Not supported yet.");
    }
    
    @Override
    public ZenType getInputType() {
        return this.fromType;
    }
    
    @Override
    public ZenType getResultingType() {
        return this.toType;
    }
}
