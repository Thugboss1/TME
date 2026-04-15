// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class CastingRuleI2D extends BaseCastingRule
{
    public CastingRuleI2D(final ICastingRule baseRule) {
        super(baseRule);
    }
    
    @Override
    public void compileInner(final IEnvironmentMethod method) {
        method.getOutput().i2d();
    }
    
    @Override
    public ZenType getInnerInputType() {
        return ZenType.INT;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.DOUBLE;
    }
}
