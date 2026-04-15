// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript;

import stanhebben.zenscript.compiler.IEnvironmentMethod;
import org.objectweb.asm.Type;
import org.objectweb.asm.Label;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.expression.ExpressionCallStatic;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.ZenType;
import java.util.Iterator;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.lang.reflect.Field;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.Locale;
import stanhebben.zenscript.annotations.ZenProperty;
import stanhebben.zenscript.annotations.ZenMethodStatic;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.annotations.ZenCaster;
import stanhebben.zenscript.compiler.ITypeRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import stanhebben.zenscript.type.natives.ZenNativeOperator;
import stanhebben.zenscript.type.expand.ZenExpandCaster;
import java.util.List;
import stanhebben.zenscript.type.expand.ZenExpandMember;
import java.util.Map;

public class TypeExpansion
{
    private final String type;
    private final Map<String, ZenExpandMember> members;
    private final Map<String, ZenExpandMember> staticMembers;
    private final List<ZenExpandCaster> casters;
    private final List<ZenNativeOperator> trinaryOperators;
    private final List<ZenNativeOperator> binaryOperators;
    private final List<ZenNativeOperator> unaryOperators;
    
    public TypeExpansion(final String type) {
        this.type = type;
        this.members = new HashMap<String, ZenExpandMember>();
        this.staticMembers = new HashMap<String, ZenExpandMember>();
        this.casters = new ArrayList<ZenExpandCaster>();
        this.trinaryOperators = new ArrayList<ZenNativeOperator>();
        this.binaryOperators = new ArrayList<ZenNativeOperator>();
        this.unaryOperators = new ArrayList<ZenNativeOperator>();
    }
    
    public void expand(final Class<?> cls, final ITypeRegistry types) {
        for (final Method method : cls.getMethods()) {
            String methodName = method.getName();
            for (final Annotation annotation : method.getAnnotations()) {
                if (annotation instanceof ZenCaster) {
                    this.checkStatic(method);
                    this.casters.add(new ZenExpandCaster(new JavaMethod(method, types)));
                }
                else if (annotation instanceof ZenGetter) {
                    this.checkStatic(method);
                    final ZenGetter getterAnnotation = (ZenGetter)annotation;
                    final String name = (getterAnnotation.value().length() == 0) ? method.getName() : getterAnnotation.value();
                    this.checkGetter(method, cls);
                    if (!this.members.containsKey(name)) {
                        this.members.put(name, new ZenExpandMember(this.type, name));
                    }
                    this.members.get(name).setGetter(new JavaMethod(method, types));
                }
                else if (annotation instanceof ZenSetter) {
                    this.checkStatic(method);
                    final ZenSetter setterAnnotation = (ZenSetter)annotation;
                    this.checkSetter(method, cls);
                    final String name = (setterAnnotation.value().length() == 0) ? method.getName() : setterAnnotation.value();
                    if (!this.members.containsKey(name)) {
                        this.members.put(name, new ZenExpandMember(this.type, name));
                    }
                    this.members.get(name).setSetter(new JavaMethod(method, types));
                }
                else if (annotation instanceof ZenOperator) {
                    this.checkStatic(method);
                    final ZenOperator operatorAnnotation = (ZenOperator)annotation;
                    switch (operatorAnnotation.value()) {
                        case NEG:
                        case NOT: {
                            if (method.getParameterTypes().length != 1) {
                                break;
                            }
                            this.unaryOperators.add(new ZenNativeOperator(operatorAnnotation.value(), new JavaMethod(method, types)));
                            break;
                        }
                        case ADD:
                        case SUB:
                        case CAT:
                        case MUL:
                        case DIV:
                        case MOD:
                        case AND:
                        case OR:
                        case XOR:
                        case INDEXGET:
                        case RANGE:
                        case CONTAINS:
                        case COMPARE: {
                            if (method.getParameterTypes().length != 2) {
                                throw new RuntimeException("Binary operator expansion needs a static method with 2 arguments - " + cls.getName() + "." + method.getName());
                            }
                            this.binaryOperators.add(new ZenNativeOperator(operatorAnnotation.value(), new JavaMethod(method, types)));
                            break;
                        }
                        case INDEXSET: {
                            if (method.getParameterTypes().length != 3) {
                                break;
                            }
                            this.trinaryOperators.add(new ZenNativeOperator(operatorAnnotation.value(), new JavaMethod(method, types)));
                            break;
                        }
                    }
                }
                else if (annotation instanceof ZenMethod) {
                    this.checkStatic(method);
                    final ZenMethod methodAnnotation = (ZenMethod)annotation;
                    if (methodAnnotation.value().length() > 0) {
                        methodName = methodAnnotation.value();
                    }
                    if (!this.members.containsKey(methodName)) {
                        this.members.put(methodName, new ZenExpandMember(this.type, methodName));
                    }
                    this.members.get(methodName).addMethod(new JavaMethod(method, types));
                }
                else if (annotation instanceof ZenMethodStatic) {
                    this.checkStatic(method);
                    final ZenMethodStatic methodAnnotation2 = (ZenMethodStatic)annotation;
                    if (methodAnnotation2.value().length() > 0) {
                        methodName = methodAnnotation2.value();
                    }
                    if (!this.staticMembers.containsKey(methodName)) {
                        this.staticMembers.put(methodName, new ZenExpandMember(this.type, methodName));
                    }
                    this.staticMembers.get(methodName).addMethod(new JavaMethod(method, types));
                }
            }
        }
        for (final Field field : cls.getFields()) {
            for (final Annotation annotation2 : field.getAnnotations()) {
                if (annotation2 instanceof ZenProperty) {
                    final ZenProperty zenProperty = (ZenProperty)annotation2;
                    String propertyName = zenProperty.value();
                    if (propertyName.isEmpty()) {
                        propertyName = field.getName();
                    }
                    final String methodEnding = propertyName.substring(0, 1).toUpperCase(Locale.US) + propertyName.substring(1);
                    String getterName = zenProperty.getter();
                    if (getterName.isEmpty()) {
                        if (field.getType().equals(Boolean.class) || field.getType().equals(Boolean.TYPE)) {
                            getterName = "is" + methodEnding;
                        }
                        else {
                            getterName = "get" + methodEnding;
                        }
                    }
                    String setterName = zenProperty.setter();
                    if (setterName.isEmpty()) {
                        setterName = "set" + methodEnding;
                    }
                    this.members.putIfAbsent(propertyName, new ZenExpandMember(this.type, propertyName));
                    try {
                        final Method getterMethod = cls.getMethod(getterName, (Class<?>[])new Class[0]);
                        this.checkGetter(getterMethod, cls);
                        this.members.get(propertyName).setGetter(new JavaMethod(getterMethod, types));
                    }
                    catch (final NoSuchMethodException e) {
                        throw new RuntimeException("Couldn't find getter for property " + propertyName + " on " + cls.getName());
                    }
                    try {
                        final Method setterMethod = cls.getMethod(setterName, field.getType());
                        this.checkSetter(setterMethod, cls);
                        this.members.get(propertyName).setSetter(new JavaMethod(setterMethod, types));
                    }
                    catch (final NoSuchMethodException e) {
                        throw new RuntimeException("Couldn't find setter for property " + propertyName + " on " + cls.getName());
                    }
                }
            }
        }
    }
    
    private void checkGetter(final Method method, final Class cls) {
        if (method.getReturnType().equals(Void.TYPE)) {
            throw new RuntimeException("ZenGetter needs a non Void returntype - " + cls.getName() + "." + method.getName());
        }
        if (method.getParameterCount() != 1) {
            throw new RuntimeException("ZenGetters in Expansions must have exactly one parameter - " + cls.getName() + "." + method.getName());
        }
    }
    
    private void checkSetter(final Method method, final Class cls) {
        if (method.getParameterCount() != 2) {
            throw new RuntimeException("ZenSetter in Expansions must have exactly two parameters - " + cls.getName() + "." + method.getName());
        }
        if (!method.getReturnType().equals(Void.TYPE)) {
            throw new RuntimeException("ZenSetter must have a void return type");
        }
    }
    
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules) {
        for (final ZenExpandCaster caster : this.casters) {
            caster.constructCastingRules(environment, rules);
        }
    }
    
    public ZenExpandCaster getCaster(final ZenType type, final IEnvironmentGlobal environment) {
        for (final ZenExpandCaster caster : this.casters) {
            if (caster.getTarget().equals(type)) {
                return caster;
            }
        }
        for (final ZenExpandCaster caster : this.casters) {
            if (caster.getTarget().canCastImplicit(type, environment)) {
                return caster;
            }
        }
        return null;
    }
    
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        for (final ZenNativeOperator op : this.unaryOperators) {
            if (op.getOperator() == operator) {
                return new ExpressionCallStatic(position, environment, op.getMethod(), new Expression[] { value });
            }
        }
        return null;
    }
    
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        for (final ZenNativeOperator op : this.binaryOperators) {
            if (op.getOperator() == operator) {
                return new ExpressionCallStatic(position, environment, op.getMethod(), new Expression[] { left, right });
            }
        }
        return null;
    }
    
    public Expression ternary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        for (final ZenNativeOperator op : this.trinaryOperators) {
            if (op.getOperator() == operator) {
                return new ExpressionCallStatic(position, environment, op.getMethod(), new Expression[] { first, second, third });
            }
        }
        return null;
    }
    
    public IPartialExpression instanceMember(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final String member) {
        if (this.members.containsKey(member)) {
            return this.members.get(member).instance(position, environment, value);
        }
        return null;
    }
    
    public IPartialExpression staticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String member) {
        if (this.staticMembers.containsKey(member)) {
            return this.staticMembers.get(member).instance(position, environment);
        }
        return null;
    }
    
    public void compileAnyCast(final ZenType type, final MethodOutput output, final IEnvironmentGlobal environment, final int localValue, final int localClass) {
        if (type == null) {
            throw new IllegalArgumentException("type cannot be null");
        }
        final Type asmType = type.toASMType();
        if (asmType == null) {
            throw new RuntimeException("type has no asm type");
        }
        for (final ZenExpandCaster caster : this.casters) {
            final Label skip = new Label();
            output.loadObject(localClass);
            output.constant(caster.getTarget().toASMType());
            output.ifACmpNe(skip);
            output.load(asmType, localValue);
            caster.compile(output);
            output.returnType(caster.getTarget().toASMType());
            output.label(skip);
        }
        for (final ZenExpandCaster caster : this.casters) {
            final String casterAny = caster.getTarget().getAnyClassName(environment);
            if (casterAny == null) {
                continue;
            }
            final Label skip2 = new Label();
            output.loadObject(localClass);
            output.invokeStatic(casterAny, "rtCanCastImplicit", "(Ljava/lang/Class;)Z");
            output.ifEQ(skip2);
            output.load(type.toASMType(), localValue);
            caster.compile(output);
            output.loadObject(localClass);
            output.invokeStatic(casterAny, "rtAs", "(" + caster.getTarget().getSignature() + "Ljava/lang/Class;)Ljava/lang/Object;");
            output.returnType(caster.getTarget().toASMType());
            output.label(skip2);
        }
    }
    
    public void compileAnyCanCastImplicit(final ZenType type, final MethodOutput output, final IEnvironmentGlobal environment, final int localClass) {
        for (final ZenExpandCaster caster : this.casters) {
            final Label skip = new Label();
            output.loadObject(localClass);
            output.constant(caster.getTarget().toASMType());
            output.ifACmpNe(skip);
            output.iConst1();
            output.returnInt();
            output.label(skip);
        }
        for (final ZenExpandCaster caster : this.casters) {
            final String casterAny = caster.getTarget().getAnyClassName(environment);
            if (casterAny == null) {
                continue;
            }
            final Label skip2 = new Label();
            output.loadObject(localClass);
            output.invokeStatic(casterAny, "rtCanCastImplicit", "(Ljava/lang/Class;)Z");
            output.ifEQ(skip2);
            output.iConst1();
            output.returnInt();
            output.label(skip2);
        }
    }
    
    public boolean compileAnyUnary(final MethodOutput output, final OperatorType type, final IEnvironmentMethod environment) {
        for (final ZenNativeOperator operator : this.unaryOperators) {
            if (operator.getOperator() == type) {
                final ZenType returnType = operator.getMethod().getReturnType();
                output.loadObject(0);
                operator.getMethod().invokeStatic(output);
                output.invokeStatic(returnType.getAnyClassName(environment), "valueOf", "(" + returnType.getSignature() + ")" + ZenType.ANY.getSignature());
                output.returnObject();
                return true;
            }
        }
        return false;
    }
    
    private void checkStatic(final Method method) {
        if ((method.getModifiers() & 0x8) == 0x0) {
            throw new RuntimeException("Expansion method " + method.getName() + " must be static");
        }
    }
}
