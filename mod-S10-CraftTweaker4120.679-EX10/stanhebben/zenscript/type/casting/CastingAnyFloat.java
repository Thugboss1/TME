// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.value.IAny;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class CastingAnyFloat implements ICastingRule
{
    public static final CastingAnyFloat INSTANCE;
    
    private CastingAnyFloat() {
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        method.getOutput().invokeInterface(IAny.class, "asFloat", Float.TYPE, new Class[0]);
    }
    
    @Override
    public ZenType getInputType() {
        return ZenType.ANY;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.FLOAT;
    }
    
    static {
        INSTANCE = new CastingAnyFloat();
    }
}
