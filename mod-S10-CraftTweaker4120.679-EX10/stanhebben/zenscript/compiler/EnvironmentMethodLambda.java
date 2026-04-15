// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.compiler;

import stanhebben.zenscript.type.expand.ZenExpandMember;
import stanhebben.zenscript.type.natives.ZenNativeMember;
import stanhebben.zenscript.expression.partial.ExpressionJavaStaticField;
import stanhebben.zenscript.expression.partial.PartialZSClass;
import stanhebben.zenscript.expression.partial.PartialType;
import stanhebben.zenscript.expression.partial.PartialStaticMethod;
import stanhebben.zenscript.expression.partial.PartialStaticGetter;
import stanhebben.zenscript.expression.partial.PartialStaticGenerated;
import stanhebben.zenscript.expression.partial.PartialScriptReference;
import stanhebben.zenscript.expression.partial.PartialPackage;
import stanhebben.zenscript.expression.partial.PartialJavaClass;
import stanhebben.zenscript.expression.partial.PartialGlobalValue;
import stanhebben.zenscript.type.ZenType;
import java.util.Iterator;
import org.objectweb.asm.ClassVisitor;
import java.util.StringJoiner;
import org.objectweb.asm.ClassWriter;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.util.ZenPosition;
import java.util.ArrayList;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.symbols.SymbolCaptured;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import java.util.List;

public class EnvironmentMethodLambda extends EnvironmentMethod
{
    private static final List<Class<? extends IPartialExpression>> nonCapturedExpressions;
    private final List<SymbolCaptured> capturedVariables;
    private final String clsName;
    
    public EnvironmentMethodLambda(final MethodOutput output, final IEnvironmentClass environment, final String clsName) {
        super(output, environment);
        this.clsName = clsName;
        this.capturedVariables = new ArrayList<SymbolCaptured>(0);
    }
    
    @Override
    public IPartialExpression getValue(final String name, final ZenPosition position) {
        if (this.local.containsKey(name)) {
            return this.local.get(name).instance(position);
        }
        final IPartialExpression value = this.environment.getValue(name, position);
        if (value == null) {
            return null;
        }
        if (EnvironmentMethodLambda.nonCapturedExpressions.stream().anyMatch(c -> c.isInstance(value))) {
            return value;
        }
        final SymbolCaptured capture = new SymbolCaptured(value.eval(this.environment), name, this.clsName);
        this.capturedVariables.add(capture);
        this.local.put(name, capture);
        return capture.instance(position);
    }
    
    public List<SymbolCaptured> getCapturedVariables() {
        return this.capturedVariables;
    }
    
    public void createConstructor(final ClassWriter cw) {
        final StringJoiner sj = new StringJoiner("", "(", ")V");
        for (final SymbolCaptured value : this.capturedVariables) {
            cw.visitField(18, value.getFieldName(), value.getType().toASMType().getDescriptor(), (String)null, (Object)null).visitEnd();
            sj.add(value.getType().toASMType().getDescriptor());
        }
        final MethodOutput constructor = new MethodOutput((ClassVisitor)cw, 1, "<init>", sj.toString(), null, null);
        constructor.start();
        constructor.loadObject(0);
        constructor.invokeSpecial("java/lang/Object", "<init>", "()V");
        int i = 1;
        int j = 0;
        for (final SymbolCaptured capturedVariable : this.capturedVariables) {
            final ZenType type = capturedVariable.getType();
            constructor.loadObject(0);
            constructor.load(type.toASMType(), i + j);
            if (type.isLarge()) {
                ++j;
            }
            constructor.putField(this.clsName, capturedVariable.getFieldName(), capturedVariable.getType().toASMType().getDescriptor());
            ++i;
        }
        constructor.ret();
        constructor.end();
    }
    
    static {
        (nonCapturedExpressions = new ArrayList<Class<? extends IPartialExpression>>()).add(PartialGlobalValue.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(PartialJavaClass.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(PartialPackage.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(PartialScriptReference.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(PartialStaticGenerated.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(PartialStaticGetter.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(PartialStaticMethod.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(PartialType.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(PartialZSClass.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(ExpressionJavaStaticField.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(ZenNativeMember.StaticGetValue.class);
        EnvironmentMethodLambda.nonCapturedExpressions.add(ZenExpandMember.StaticGetValue.class);
    }
}
