// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.value.IAny;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class CastingAnyByte implements ICastingRule
{
    public static final CastingAnyByte INSTANCE;
    
    private CastingAnyByte() {
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        method.getOutput().invokeInterface(IAny.class, "asByte", Byte.TYPE, new Class[0]);
    }
    
    @Override
    public ZenType getInputType() {
        return ZenType.ANY;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.BYTE;
    }
    
    static {
        INSTANCE = new CastingAnyByte();
    }
}
