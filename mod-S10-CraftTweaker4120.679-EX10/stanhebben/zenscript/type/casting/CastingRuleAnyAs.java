// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.value.IAny;
import org.objectweb.asm.Type;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.ZenType;

public class CastingRuleAnyAs implements ICastingRule
{
    private final ZenType type;
    
    public CastingRuleAnyAs(final ZenType type) {
        this.type = type;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        method.getOutput().constant(Type.getType(this.type.toJavaClass()));
        method.getOutput().invokeInterface(IAny.class, "as", Class.class, Object.class);
    }
    
    @Override
    public ZenType getInputType() {
        return ZenType.ANY;
    }
    
    @Override
    public ZenType getResultingType() {
        return this.type;
    }
}
