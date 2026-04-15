// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class CastingAnyString implements ICastingRule
{
    public static final CastingAnyString INSTANCE;
    
    private CastingAnyString() {
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        method.getOutput().invokeVirtual(Object.class, "toString", String.class, new Class[0]);
    }
    
    @Override
    public ZenType getInputType() {
        return ZenType.ANY;
    }
    
    @Override
    public ZenType getResultingType() {
        return ZenType.STRING;
    }
    
    static {
        INSTANCE = new CastingAnyString();
    }
}
