// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class CastingRuleI2B extends BaseCastingRule
{
    public CastingRuleI2B(final ICastingRule baseRule) {
        super(baseRule);
    }
    
    @Override
    public void compileInner(final IEnvironmentMethod method) {
        method.getOutput().i2b();
    }
    
    @Override
    public ZenType getInnerInputType() {
        return ZenType.INT;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.BYTE;
    }
}
