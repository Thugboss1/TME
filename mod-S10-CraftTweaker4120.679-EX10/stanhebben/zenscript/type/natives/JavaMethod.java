// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.natives;

import stanhebben.zenscript.util.MethodOutput;
import java.lang.reflect.Parameter;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.ExpressionFloat;
import stanhebben.zenscript.expression.ExpressionBool;
import stanhebben.zenscript.expression.ExpressionInt;
import java.lang.reflect.Type;
import stanhebben.zenscript.expression.ExpressionGetZenClassDefaultParameter;
import stanhebben.zenscript.definitions.zenclasses.ParsedZenClassMethod;
import stanhebben.zenscript.expression.ExpressionArray;
import stanhebben.zenscript.type.ZenTypeArrayBasic;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenTypeArray;
import java.util.Iterator;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.util.List;
import java.lang.annotation.Annotation;
import stanhebben.zenscript.annotations.Optional;
import stanhebben.zenscript.annotations.ReturnsSelf;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.ZenType;
import java.lang.reflect.Method;

public class JavaMethod implements IJavaMethod
{
    public static final int PRIORITY_INVALID = -1;
    public static final int PRIORITY_LOW = 1;
    public static final int PRIORITY_MEDIUM = 2;
    public static final int PRIORITY_HIGH = 3;
    private final Method method;
    public final boolean returnsSelf;
    private final ZenType[] parameterTypes;
    private final boolean[] optional;
    private final ZenType returnType;
    
    public JavaMethod(final Method method, final ITypeRegistry types) {
        this.method = method;
        this.returnsSelf = (method.getDeclaredAnnotationsByType(ReturnsSelf.class).length != 0);
        this.returnType = types.getType(method.getGenericReturnType());
        this.parameterTypes = new ZenType[method.getParameterTypes().length];
        this.optional = new boolean[this.parameterTypes.length];
        for (int i = 0; i < this.parameterTypes.length; ++i) {
            this.parameterTypes[i] = types.getType(method.getGenericParameterTypes()[i]);
            this.optional[i] = false;
            for (final Annotation annotation : method.getParameterAnnotations()[i]) {
                if (annotation instanceof Optional) {
                    this.optional[i] = true;
                }
            }
        }
        boolean lastOptional = false;
        for (final boolean optional : this.optional) {
            if (lastOptional && !optional) {
                throw new IllegalArgumentException("All optionals need to be placed at the end of the method declaration: " + method.toGenericString());
            }
            lastOptional = optional;
        }
    }
    
    public static IJavaMethod get(final ITypeRegistry types, final Class cls, final String name, final Class... parameterTypes) {
        try {
            final Method method = cls.getMethod(name, (Class[])parameterTypes);
            if (method == null) {
                throw new RuntimeException("method " + name + " not found in class " + cls.getName());
            }
            return new JavaMethod(method, types);
        }
        catch (final NoSuchMethodException ex) {
            throw new RuntimeException("method " + name + " not found in class " + cls.getName(), ex);
        }
        catch (final SecurityException ex2) {
            throw new RuntimeException("method retrieval not permitted", ex2);
        }
    }
    
    public static IJavaMethod getStatic(final String owner, final String name, final ZenType returnType, final ZenType... arguments) {
        return new JavaMethodGenerated(true, false, false, owner, name, returnType, arguments, new boolean[arguments.length]);
    }
    
    public static IJavaMethod get(final ITypeRegistry types, final Method method) {
        return new JavaMethod(method, types);
    }
    
    public static IJavaMethod select(final boolean doStatic, final List<IJavaMethod> methods, final IEnvironmentGlobal environment, final Expression... arguments) {
        int bestPriority = -1;
        IJavaMethod bestMethod = null;
        boolean isValid = false;
        for (final IJavaMethod method : methods) {
            if (method.isStatic() != doStatic) {
                continue;
            }
            final int priority = method.getPriority(environment, arguments);
            if (priority == bestPriority) {
                isValid = false;
            }
            else {
                if (priority <= bestPriority) {
                    continue;
                }
                isValid = true;
                bestMethod = method;
                bestPriority = priority;
            }
        }
        return isValid ? bestMethod : null;
    }
    
    public static ZenType[] predict(final List<IJavaMethod> methods, final int numArguments) {
        final ZenType[] results = new ZenType[numArguments];
        final boolean[] ambiguous = new boolean[numArguments];
        for (final IJavaMethod method : methods) {
            if (method.accepts(numArguments)) {
                final ZenType[] parameterTypes = method.getParameterTypes();
                for (int i = 0; i < numArguments; ++i) {
                    if (i >= parameterTypes.length - 1 && method.isVarargs()) {
                        if (numArguments == parameterTypes.length) {
                            ambiguous[i] = true;
                        }
                        else if (numArguments > parameterTypes.length) {
                            if (results[i] != null) {
                                ambiguous[i] = true;
                            }
                            else {
                                results[i] = ((ZenTypeArray)parameterTypes[parameterTypes.length - 1]).getBaseType();
                            }
                        }
                    }
                    else if (results[i] != null) {
                        ambiguous[i] = true;
                    }
                    else {
                        results[i] = parameterTypes[i];
                    }
                }
            }
        }
        for (int j = 0; j < results.length; ++j) {
            if (ambiguous[j]) {
                results[j] = null;
            }
        }
        return results;
    }
    
    public static Expression[] rematch(final ZenPosition position, final IJavaMethod method, final IEnvironmentGlobal environment, final Expression... arguments) {
        final ZenType[] parameterTypes = method.getParameterTypes();
        if (arguments.length == 0 && parameterTypes.length == 0) {
            return arguments;
        }
        final Expression[] result = new Expression[method.getParameterTypes().length];
        for (int i = arguments.length; i < method.getParameterTypes().length; ++i) {
            result[i] = parameterTypes[i].defaultValue(position);
        }
        int doUntil = parameterTypes.length;
        if (method.isVarargs()) {
            doUntil = parameterTypes.length - 1;
            final ZenType paramType = parameterTypes[parameterTypes.length - 1];
            final ZenType baseType = ((ZenTypeArray)paramType).getBaseType();
            if (arguments.length == parameterTypes.length) {
                final ZenType argType = arguments[arguments.length - 1].getType();
                if (argType.equals(paramType)) {
                    result[arguments.length - 1] = arguments[arguments.length - 1];
                }
                else if (argType.equals(baseType)) {
                    result[arguments.length - 1] = new ExpressionArray(position, (ZenTypeArrayBasic)paramType, new Expression[] { arguments[arguments.length - 1] });
                }
                else if (argType.canCastImplicit(paramType, environment)) {
                    result[arguments.length - 1] = arguments[arguments.length - 1].cast(position, environment, paramType);
                }
                else {
                    result[arguments.length - 1] = new ExpressionArray(position, (ZenTypeArrayBasic)paramType, new Expression[] { arguments[arguments.length - 1] }).cast(position, environment, paramType);
                }
            }
            else if (arguments.length > parameterTypes.length) {
                final int offset = parameterTypes.length - 1;
                final Expression[] values = new Expression[arguments.length - offset];
                for (int j = 0; j < values.length; ++j) {
                    values[j] = arguments[offset + j].cast(position, environment, baseType);
                }
                result[offset] = new ExpressionArray(position, (ZenTypeArrayBasic)paramType, values);
            }
        }
        for (int k = arguments.length; k < doUntil; ++k) {
            if (method instanceof JavaMethod) {
                final JavaMethod javaMethod = (JavaMethod)method;
                result[k] = getOptionalValue(position, javaMethod, k, environment);
            }
            else if (method instanceof ParsedZenClassMethod.ZenClassMethod) {
                final ParsedZenClassMethod.ZenClassMethod zenClassMethod = (ParsedZenClassMethod.ZenClassMethod)method;
                result[k] = new ExpressionGetZenClassDefaultParameter(position, zenClassMethod, k);
            }
            else {
                result[k] = parameterTypes[k].defaultValue(position);
            }
        }
        for (int k = 0; k < Math.min(arguments.length, doUntil); ++k) {
            result[k] = arguments[k].cast(position, environment, parameterTypes[k]);
        }
        return result;
    }
    
    private static Expression getOptionalValue(final ZenPosition position, final JavaMethod javaMethod, final int parameterNr, final IEnvironmentGlobal environment) {
        final Parameter parameter = javaMethod.getMethod().getParameters()[parameterNr];
        final Optional optional = parameter.getAnnotation(Optional.class);
        if (optional == null) {
            return javaMethod.getParameterTypes()[parameterNr].defaultValue(position);
        }
        final Class<?> parameterType = parameter.getType();
        if (parameterType.isPrimitive()) {
            final Class<?> clazz = parameter.getType();
            if (clazz == Integer.TYPE || clazz == Short.TYPE || clazz == Long.TYPE || clazz == Byte.TYPE) {
                return new ExpressionInt(position, optional.valueLong(), environment.getType(clazz));
            }
            if (clazz == Boolean.TYPE) {
                return new ExpressionBool(position, optional.valueBoolean());
            }
            if (clazz == Float.TYPE || clazz == Double.TYPE) {
                return new ExpressionFloat(position, optional.valueDouble(), environment.getType(clazz));
            }
            environment.error(position, "Optional Annotation Error, not a known primitive: " + clazz);
            return new ExpressionInvalid(position);
        }
        else {
            final Class<?> methodClass = optional.methodClass();
            if (methodClass == Optional.class) {
                return (parameterType == String.class && !optional.value().isEmpty()) ? new ExpressionString(position, optional.value()) : javaMethod.getParameterTypes()[parameterNr].defaultValue(position);
            }
            try {
                final Method method = methodClass.getMethod(optional.methodName(), String.class);
                if (!parameterType.isAssignableFrom(method.getReturnType())) {
                    environment.error(position, "Optional Annotation Error, cannot assign " + parameterType + " from " + method);
                    return new ExpressionInvalid(position);
                }
                return new ExpressionCallStatic(position, environment, new JavaMethod(method, environment.getEnvironment().getTypeRegistry()), new Expression[] { new ExpressionString(position, optional.value()) });
            }
            catch (final NoSuchMethodException ignored) {
                environment.error(position, "Optional Annotation Error, cannot find method " + optional.methodName());
                return new ExpressionInvalid(position);
            }
        }
    }
    
    @Override
    public boolean isStatic() {
        return (this.method.getModifiers() & 0x8) > 0;
    }
    
    @Override
    public boolean isVarargs() {
        return this.method.isVarArgs();
    }
    
    @Override
    public ZenType getReturnType() {
        return this.returnType;
    }
    
    @Override
    public ZenType[] getParameterTypes() {
        return this.parameterTypes;
    }
    
    public Class getOwner() {
        return this.method.getDeclaringClass();
    }
    
    public Method getMethod() {
        return this.method;
    }
    
    @Override
    public boolean accepts(final IEnvironmentGlobal environment, final Expression... arguments) {
        return this.getPriority(environment, arguments) > 0;
    }
    
    @Override
    public boolean accepts(final int numArguments) {
        if (numArguments > this.parameterTypes.length) {
            return this.method.isVarArgs();
        }
        if (numArguments == this.parameterTypes.length) {
            return true;
        }
        for (int i = numArguments; i < this.parameterTypes.length; ++i) {
            if (!this.optional[i]) {
                return false;
            }
        }
        return true;
    }
    
    @Override
    public int getPriority(final IEnvironmentGlobal environment, final Expression... arguments) {
        int result = 3;
        if (arguments.length > this.parameterTypes.length) {
            if (!this.method.isVarArgs()) {
                return -1;
            }
            final ZenType arrayType = this.parameterTypes[this.method.getParameterTypes().length - 1];
            final ZenType baseType = ((ZenTypeArray)arrayType).getBaseType();
            for (int i = this.parameterTypes.length - 1; i < arguments.length; ++i) {
                final ZenType argType = arguments[i].getType();
                if (!argType.equals(baseType)) {
                    if (!argType.canCastImplicit(baseType, environment)) {
                        return -1;
                    }
                    result = Math.min(result, 1);
                }
            }
        }
        else if (arguments.length < this.parameterTypes.length) {
            result = 2;
            for (int checkUntil = this.parameterTypes.length, j = arguments.length; j < checkUntil; ++j) {
                if (!this.optional[j]) {
                    return -1;
                }
            }
        }
        int checkUntil = arguments.length;
        if (this.method.isVarArgs()) {
            checkUntil = this.parameterTypes.length - 1;
        }
        if (arguments.length == this.parameterTypes.length && this.method.isVarArgs()) {
            final ZenType arrayType2 = this.parameterTypes[this.method.getParameterTypes().length - 1];
            final ZenType baseType2 = ((ZenTypeArray)arrayType2).getBaseType();
            final ZenType argType = arguments[arguments.length - 1].getType();
            if (!argType.equals(arrayType2)) {
                if (!argType.equals(baseType2)) {
                    if (argType.canCastImplicit(arrayType2, environment)) {
                        result = Math.min(result, 1);
                    }
                    else {
                        if (!argType.canCastImplicit(baseType2, environment)) {
                            return -1;
                        }
                        result = Math.min(result, 1);
                    }
                }
            }
            checkUntil = arguments.length - 1;
        }
        for (int j = 0; j < checkUntil; ++j) {
            final ZenType argType2 = arguments[j].getType();
            final ZenType paramType = this.parameterTypes[j];
            if (!argType2.equals(paramType)) {
                if (!argType2.canCastImplicit(paramType, environment)) {
                    return -1;
                }
                result = Math.min(result, 1);
            }
        }
        return result;
    }
    
    @Override
    public void invokeVirtual(final MethodOutput output) {
        if (this.isStatic()) {
            throw new UnsupportedOperationException("Method is static");
        }
        if (this.method.getDeclaringClass().isInterface()) {
            output.invokeInterface(this.method.getDeclaringClass(), this.method.getName(), this.method.getReturnType(), (Class[])this.method.getParameterTypes());
        }
        else {
            output.invokeVirtual(this.method.getDeclaringClass(), this.method.getName(), this.method.getReturnType(), (Class[])this.method.getParameterTypes());
        }
    }
    
    @Override
    public void invokeStatic(final MethodOutput output) {
        if (!this.isStatic()) {
            throw new UnsupportedOperationException("Method is not static");
        }
        output.invokeStatic(this.method.getDeclaringClass(), this.method.getName(), this.method.getReturnType(), (Class[])this.method.getParameterTypes());
    }
    
    @Override
    public String toString() {
        return "JavaMethod: " + this.method.toString();
    }
    
    @Override
    public String getErrorDescription() {
        final StringBuilder builder = new StringBuilder();
        builder.append("\n").append(this.method.getName()).append("(");
        for (int i = 0; i < this.parameterTypes.length; ++i) {
            final ZenType type = this.parameterTypes[i];
            for (int i2 = 0; i2 < this.method.getParameterAnnotations()[i].length; ++i2) {
                final Annotation an = this.method.getParameterAnnotations()[i][i2];
                builder.append("§a").append(an.annotationType().getSimpleName()).append(" ");
            }
            builder.append("§r").append(type.toString()).append(", ");
        }
        final int length = builder.length();
        builder.delete(length - 2, length);
        builder.append(")");
        return builder.toString();
    }
}
