// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.natives;

import java.util.Collections;
import stanhebben.zenscript.dump.types.DumpIJavaMethod;
import stanhebben.zenscript.dump.IDumpable;
import java.util.List;
import org.objectweb.asm.Label;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingRuleVirtualMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.dump.IDumpConvertable;

public class ZenNativeCaster implements IDumpConvertable
{
    private final IJavaMethod method;
    
    public ZenNativeCaster(final IJavaMethod method) {
        this.method = method;
    }
    
    public ZenType getReturnType() {
        return this.method.getReturnType();
    }
    
    public void constructCastingRule(final ICastingRuleDelegate rules) {
        final ZenType type = this.getReturnType();
        rules.registerCastingRule(type, new CastingRuleVirtualMethod(this.method));
    }
    
    public void compile(final MethodOutput output) {
        if (this.method.isStatic()) {
            this.method.invokeStatic(output);
        }
        else {
            this.method.invokeVirtual(output);
        }
    }
    
    public void compileAnyCanCastImplicit(final ZenType type, final MethodOutput output, final IEnvironmentGlobal environment, final int localClass) {
        final String casterAny = this.method.getReturnType().getAnyClassName(environment);
        if (casterAny == null) {
            return;
        }
        final Label skip = new Label();
        output.loadObject(localClass);
        output.invokeStatic(casterAny, "rtCanCastImplicit", "(Ljava/lang/Class;)Z");
        output.ifEQ(skip);
        output.iConst1();
        output.returnInt();
        output.label(skip);
    }
    
    public void compileAnyCast(final ZenType type, final MethodOutput output, final IEnvironmentGlobal environment, final int localValue, final int localClass) {
        final Label skip = new Label();
        output.loadObject(localClass);
        output.constant(this.method.getReturnType().toASMType());
        output.ifACmpNe(skip);
        output.load(type.toASMType(), localValue);
        this.compile(output);
        output.returnType(this.method.getReturnType().toASMType());
        output.label(skip);
        final String casterAny = this.method.getReturnType().getAnyClassName(environment);
        if (casterAny == null) {
            return;
        }
        final Label skip2 = new Label();
        output.loadObject(localClass);
        output.invokeStatic(casterAny, "rtCanCastImplicit", "(Ljava/lang/Class;)Z");
        output.ifEQ(skip2);
        output.load(type.toASMType(), localValue);
        this.compile(output);
        output.returnType(this.method.getReturnType().toASMType());
        output.label(skip2);
    }
    
    @Override
    public List<? extends IDumpable> asDumpedObject() {
        return Collections.singletonList(new DumpIJavaMethod(this.method));
    }
}
