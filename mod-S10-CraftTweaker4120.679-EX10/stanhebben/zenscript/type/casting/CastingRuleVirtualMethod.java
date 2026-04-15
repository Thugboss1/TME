// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class CastingRuleVirtualMethod implements ICastingRule
{
    private final IJavaMethod method;
    
    public CastingRuleVirtualMethod(final IJavaMethod method) {
        this.method = method;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        this.method.invokeVirtual(method.getOutput());
    }
    
    @Override
    public ZenType getInputType() {
        return this.method.getParameterTypes()[0];
    }
    
    @Override
    public ZenType getResultingType() {
        return this.method.getReturnType();
    }
}
