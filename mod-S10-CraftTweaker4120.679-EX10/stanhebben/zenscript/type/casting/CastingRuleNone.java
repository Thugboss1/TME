// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;

public class CastingRuleNone implements ICastingRule
{
    private final ZenType fromType;
    private final ZenType toType;
    
    public CastingRuleNone(final ZenType fromType, final ZenType toType) {
        this.fromType = fromType;
        this.toType = toType;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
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
