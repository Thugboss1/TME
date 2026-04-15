// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class CastingRuleL2I extends BaseCastingRule
{
    public CastingRuleL2I(final ICastingRule baseRule) {
        super(baseRule);
    }
    
    @Override
    public void compileInner(final IEnvironmentMethod method) {
        method.getOutput().l2i();
    }
    
    @Override
    public ZenType getInnerInputType() {
        return ZenType.LONG;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.INT;
    }
}
