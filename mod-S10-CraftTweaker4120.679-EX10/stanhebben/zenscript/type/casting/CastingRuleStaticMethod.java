// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class CastingRuleStaticMethod implements ICastingRule
{
    private final IJavaMethod method;
    private final ICastingRule base;
    
    public CastingRuleStaticMethod(final IJavaMethod method) {
        this.method = method;
        this.base = null;
    }
    
    public CastingRuleStaticMethod(final IJavaMethod method, final ICastingRule base) {
        this.method = method;
        this.base = base;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        if (this.base != null) {
            this.base.compile(method);
        }
        this.method.invokeStatic(method.getOutput());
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
