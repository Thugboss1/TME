// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class CastingRuleD2L extends BaseCastingRule
{
    public CastingRuleD2L(final ICastingRule baseRule) {
        super(baseRule);
    }
    
    @Override
    public void compileInner(final IEnvironmentMethod method) {
        method.getOutput().d2l();
    }
    
    @Override
    public ZenType getInnerInputType() {
        return ZenType.DOUBLE;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.LONG;
    }
}
