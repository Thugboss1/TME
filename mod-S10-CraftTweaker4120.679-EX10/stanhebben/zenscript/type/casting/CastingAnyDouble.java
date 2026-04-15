// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.value.IAny;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class CastingAnyDouble implements ICastingRule
{
    public static final CastingAnyDouble INSTANCE;
    
    private CastingAnyDouble() {
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        method.getOutput().invokeInterface(IAny.class, "asDouble", Double.TYPE, new Class[0]);
    }
    
    @Override
    public ZenType getInputType() {
        return ZenType.ANY;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.DOUBLE;
    }
    
    static {
        INSTANCE = new CastingAnyDouble();
    }
}
