// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.util.MethodOutput;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class CastingRuleNullableStaticMethod implements ICastingRule
{
    private final IJavaMethod method;
    private final ICastingRule base;
    
    public CastingRuleNullableStaticMethod(final IJavaMethod method) {
        this.method = method;
        this.base = null;
    }
    
    public CastingRuleNullableStaticMethod(final IJavaMethod method, final ICastingRule base) {
        this.method = method;
        this.base = base;
    }
    
    @Override
    public void compile(final IEnvironmentMethod method) {
        final MethodOutput output = method.getOutput();
        final Label lblNotNull = new Label();
        final Label lblAfter = new Label();
        output.dup();
        output.ifNonNull(lblNotNull);
        output.pop();
        output.aConstNull();
        output.goTo(lblAfter);
        output.label(lblNotNull);
        if (this.base != null) {
            this.base.compile(method);
        }
        this.method.invokeStatic(method.getOutput());
        output.label(lblAfter);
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
