// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.util.MethodOutput;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.type.ZenType;

public class CastingRuleNullableVirtualMethod implements ICastingRule
{
    private final ZenType type;
    private final IJavaMethod method;
    
    public CastingRuleNullableVirtualMethod(final ZenType type, final IJavaMethod method) {
        this.type = type;
        this.method = method;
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
        this.method.invokeVirtual(method.getOutput());
        output.label(lblAfter);
    }
    
    @Override
    public ZenType getInputType() {
        return this.type;
    }
    
    @Override
    public ZenType getResultingType() {
        return this.method.getReturnType();
    }
}
