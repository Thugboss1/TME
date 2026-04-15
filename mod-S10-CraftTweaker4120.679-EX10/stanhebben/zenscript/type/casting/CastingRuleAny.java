// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.value.IAny;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;

public class CastingRuleAny implements ICastingRule
{
    private final ZenType toType;
    
    public CastingRuleAny(final ZenType toType) {
        this.toType = toType;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        method.getOutput().constant(this.toType);
        method.getOutput().invokeInterface(IAny.class, "as", Class.class, Object.class);
    }
    
    @Override
    public ZenType getInputType() {
        return ZenType.ANY;
    }
    
    @Override
    public ZenType getResultingType() {
        return this.toType;
    }
}
