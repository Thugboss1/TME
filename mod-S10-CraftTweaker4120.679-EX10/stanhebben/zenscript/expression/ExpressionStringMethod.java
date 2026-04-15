// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.expression;

import java.util.HashMap;
import stanhebben.zenscript.symbols.IZenSymbol;
import stanhebben.zenscript.util.StringUtil;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import java.util.Iterator;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.natives.JavaMethod;
import java.lang.reflect.Method;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.natives.IJavaMethod;
import java.util.List;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.natives.ZenNativeMember;
import java.util.Map;
import stanhebben.zenscript.expression.partial.IPartialExpression;

public class ExpressionStringMethod implements IPartialExpression
{
    private static final Map<String, ZenNativeMember> members;
    private static boolean initialised;
    private final ZenPosition position;
    private final Expression source;
    private final String methodName;
    private final List<IJavaMethod> methods;
    
    public ExpressionStringMethod(final ZenPosition position, final Expression expression, final String method) {
        this.position = position;
        this.source = expression;
        this.methodName = method;
        this.methods = ExpressionStringMethod.members.get(method).getMethods();
    }
    
    public static boolean hasMethod(final String name, final ITypeRegistry typeRegistry) {
        if (!ExpressionStringMethod.initialised) {
            initialise(typeRegistry);
        }
        return ExpressionStringMethod.members.containsKey(name);
    }
    
    private static boolean checkMethod(final Method method) {
        for (final Class<?> parameter : method.getParameterTypes()) {
            if (parameter.isAssignableFrom(Character.TYPE) || parameter.isAssignableFrom(char[].class)) {
                return false;
            }
        }
        return !method.getReturnType().isAssignableFrom(Character.TYPE) && !method.getReturnType().isAssignableFrom(char[].class) && (method.getModifiers() & 0x8) == 0x0;
    }
    
    private static void initialise(final ITypeRegistry typeRegistry) {
        for (final Method method : String.class.getMethods()) {
            if (checkMethod(method)) {
                final String methodName = method.getName();
                ExpressionStringMethod.members.putIfAbsent(methodName, new ZenNativeMember());
                ExpressionStringMethod.members.get(methodName).addMethod(new JavaMethod(method, typeRegistry));
            }
        }
        ExpressionStringMethod.initialised = true;
    }
    
    @Override
    public ZenType getType() {
        return ZenType.ANY;
    }
    
    @Override
    public ZenType toType(final IEnvironmentGlobal environment) {
        return ZenType.ANY;
    }
    
    @Override
    public Expression eval(final IEnvironmentGlobal environment) {
        for (final IJavaMethod method : this.methods) {
            if (method.accepts(0)) {
                return new ExpressionCallVirtual(this.position, environment, method, this.source.eval(environment), new Expression[0]);
            }
        }
        environment.error(this.position, "Cannot evaluate a StringMethod");
        return new ExpressionInvalid(this.position);
    }
    
    @Override
    public Expression assign(final ZenPosition position, final IEnvironmentGlobal environment, final Expression other) {
        environment.error(position, "Cannot assign to a String method");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "Cannot get the member of a String method");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentMethod environment, final Expression... values) {
        final IJavaMethod method = JavaMethod.select(false, this.methods, environment, values);
        if (method == null) {
            environment.error(position, StringUtil.methodMatchingError(this.methods, values));
            return new ExpressionInvalid(position);
        }
        return new ExpressionCallVirtual(position, environment, method, this.source.eval(environment), values);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return JavaMethod.predict(ExpressionStringMethod.members.get(this.methodName).getMethods(), numArguments);
    }
    
    @Override
    public IZenSymbol toSymbol() {
        throw new UnsupportedOperationException("Cannot get a symbol from a String method");
    }
    
    static {
        members = new HashMap<String, ZenNativeMember>();
        ExpressionStringMethod.initialised = false;
    }
}
