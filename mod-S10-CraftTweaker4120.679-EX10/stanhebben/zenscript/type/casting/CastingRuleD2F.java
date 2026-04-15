// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class CastingRuleD2F extends BaseCastingRule
{
    public CastingRuleD2F(final ICastingRule baseRule) {
        super(baseRule);
    }
    
    @Override
    public void compileInner(final IEnvironmentMethod method) {
        method.getOutput().d2f();
    }
    
    @Override
    public ZenType getInnerInputType() {
        return ZenType.DOUBLE;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.FLOAT;
    }
}
