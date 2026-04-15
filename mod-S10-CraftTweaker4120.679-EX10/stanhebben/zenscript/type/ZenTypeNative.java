// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Arrays;
import stanhebben.zenscript.util.AnyClassWriter;
import org.objectweb.asm.Label;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.value.IAny;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.util.IAnyDefinition;
import java.util.Collections;
import stanhebben.zenscript.dump.types.DumpZenTypeNative;
import stanhebben.zenscript.dump.types.DumpZenType;
import stanhebben.zenscript.expression.ExpressionNull;
import stanhebben.zenscript.expression.ExpressionCompareGeneric;
import stanhebben.zenscript.expression.ExpressionArithmeticUnary;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionCallVirtual;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.TypeExpansion;
import stanhebben.zenscript.type.casting.CastingRuleNullableStaticMethod;
import stanhebben.zenscript.type.casting.CastingNotNull;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingRuleNone;
import java.lang.reflect.Type;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.type.iterator.IteratorMap;
import stanhebben.zenscript.type.iterator.IteratorMapKeys;
import stanhebben.zenscript.type.iterator.IteratorList;
import stanhebben.zenscript.type.iterator.IteratorIterable;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import java.util.Iterator;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Queue;
import stanhebben.zenscript.annotations.ZenConstructor;
import stanhebben.zenscript.type.natives.ZenFieldMethod;
import java.lang.reflect.Modifier;
import java.util.Locale;
import stanhebben.zenscript.annotations.ZenProperty;
import stanhebben.zenscript.annotations.ZenMethod;
import stanhebben.zenscript.annotations.ZenOperator;
import stanhebben.zenscript.annotations.ZenMemberSetter;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.annotations.ZenMemberGetter;
import stanhebben.zenscript.annotations.ZenSetter;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.annotations.ZenGetter;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.annotations.ZenCaster;
import stanhebben.zenscript.annotations.IterableMap;
import stanhebben.zenscript.annotations.IterableList;
import stanhebben.zenscript.annotations.IterableSimple;
import stanhebben.zenscript.annotations.ZenClass;
import java.util.LinkedList;
import java.util.function.Function;
import java.util.Optional;
import stanhebben.zenscript.compiler.ITypeRegistry;
import java.util.ArrayList;
import java.util.HashMap;
import java.lang.annotation.Annotation;
import stanhebben.zenscript.type.natives.ZenNativeOperator;
import stanhebben.zenscript.type.natives.ZenNativeCaster;
import stanhebben.zenscript.type.natives.ZenNativeMember;
import java.util.Map;
import java.util.List;

public class ZenTypeNative extends ZenType
{
    private static final int ITERATOR_NONE = 0;
    private static final int ITERATOR_ITERABLE = 1;
    private static final int ITERATOR_LIST = 2;
    private static final int ITERATOR_MAP = 3;
    private final Class<?> cls;
    private final String anyName;
    private final String anyName2;
    private final List<ZenTypeNative> implementing;
    private final Map<String, ZenNativeMember> members;
    private final Map<String, ZenNativeMember> staticMembers;
    private final List<ZenNativeConstructor> constructors;
    private final List<ZenNativeCaster> casters;
    private final List<ZenNativeOperator> trinaryOperators;
    private final List<ZenNativeOperator> binaryOperators;
    private final List<ZenNativeOperator> unaryOperators;
    private int iteratorType;
    private String classPkg;
    private String className;
    private Annotation iteratorAnnotation;
    private ZenType iteratorKeyType;
    private ZenType iteratorValueType;
    
    public ZenTypeNative(final Class<?> cls) {
        this.cls = cls;
        this.members = new HashMap<String, ZenNativeMember>();
        this.staticMembers = new HashMap<String, ZenNativeMember>();
        this.casters = new ArrayList<ZenNativeCaster>();
        this.trinaryOperators = new ArrayList<ZenNativeOperator>();
        this.binaryOperators = new ArrayList<ZenNativeOperator>();
        this.unaryOperators = new ArrayList<ZenNativeOperator>();
        this.implementing = new ArrayList<ZenTypeNative>();
        this.constructors = new ArrayList<ZenNativeConstructor>();
        this.anyName2 = cls.getName() + "Any";
        this.anyName = this.anyName2.replace('.', '/');
    }
    
    public void complete(final ITypeRegistry types) {
        int iterator = 0;
        Annotation _iteratorAnnotation = null;
        String _classPkg = Optional.ofNullable(this.cls.getPackage()).map((Function<? super Package, ? extends String>)Package::getName).orElse("null").replace('/', '.');
        String _className = this.cls.getSimpleName();
        final Queue<ZenTypeNative> todo = new LinkedList<ZenTypeNative>();
        todo.add(this);
        this.addSubtypes(todo, types);
        final Annotation[] annotations;
        final Annotation[] clsAnnotations = annotations = this.cls.getAnnotations();
        for (final Annotation annotation : annotations) {
            if (annotation instanceof ZenClass) {
                final String value = ((ZenClass)annotation).value();
                final int dot = value.lastIndexOf(46);
                if (dot < 0) {
                    _classPkg = null;
                    _className = value;
                }
                else {
                    _classPkg = value.substring(0, dot);
                    _className = value.substring(dot + 1);
                }
            }
            if (annotation instanceof IterableSimple) {
                iterator = 1;
                _iteratorAnnotation = annotation;
                if (!Iterable.class.isAssignableFrom(this.cls)) {}
            }
            if (annotation instanceof IterableList) {
                iterator = 2;
                _iteratorAnnotation = annotation;
                if (!List.class.isAssignableFrom(this.cls)) {}
            }
            if (annotation instanceof IterableMap) {
                iterator = 3;
                _iteratorAnnotation = annotation;
                if (!Map.class.isAssignableFrom(this.cls)) {}
            }
        }
        for (final Method method : this.cls.getMethods()) {
            boolean isMethod = false;
            String methodName = method.getName();
            for (final Annotation annotation2 : method.getAnnotations()) {
                if (annotation2 instanceof ZenCaster) {
                    this.casters.add(new ZenNativeCaster(JavaMethod.get(types, method)));
                }
                else if (annotation2 instanceof ZenGetter) {
                    final ZenGetter getterAnnotation = (ZenGetter)annotation2;
                    this.checkGetter(method, this.cls);
                    final String name = (getterAnnotation.value().length() == 0) ? method.getName() : getterAnnotation.value();
                    if (!this.members.containsKey(name)) {
                        this.members.put(name, new ZenNativeMember());
                    }
                    final JavaMethod javaMethod = new JavaMethod(method, types);
                    this.members.get(name).setGetter(javaMethod);
                }
                else if (annotation2 instanceof ZenSetter) {
                    final ZenSetter setterAnnotation = (ZenSetter)annotation2;
                    this.checkSetter(method, this.cls);
                    final String name = (setterAnnotation.value().length() == 0) ? method.getName() : setterAnnotation.value();
                    if (!this.members.containsKey(name)) {
                        this.members.put(name, new ZenNativeMember());
                    }
                    this.members.get(name).setSetter(new JavaMethod(method, types));
                }
                else if (annotation2 instanceof ZenMemberGetter) {
                    this.binaryOperators.add(new ZenNativeOperator(OperatorType.MEMBERGETTER, new JavaMethod(method, types)));
                }
                else if (annotation2 instanceof ZenMemberSetter) {
                    this.trinaryOperators.add(new ZenNativeOperator(OperatorType.MEMBERSETTER, new JavaMethod(method, types)));
                }
                else if (annotation2 instanceof ZenOperator) {
                    final ZenOperator operatorAnnotation = (ZenOperator)annotation2;
                    switch (operatorAnnotation.value()) {
                        case NEG:
                        case NOT: {
                            if (method.getParameterTypes().length != 0) {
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
                        case COMPARE:
                        case EQUALS: {
                            if (method.getParameterTypes().length != 1) {
                                break;
                            }
                            this.binaryOperators.add(new ZenNativeOperator(operatorAnnotation.value(), new JavaMethod(method, types)));
                            break;
                        }
                        case INDEXSET: {
                            if (method.getParameterTypes().length != 2) {
                                break;
                            }
                            this.trinaryOperators.add(new ZenNativeOperator(operatorAnnotation.value(), new JavaMethod(method, types)));
                            break;
                        }
                    }
                }
                else if (annotation2 instanceof ZenMethod) {
                    isMethod = true;
                    final ZenMethod methodAnnotation = (ZenMethod)annotation2;
                    if (methodAnnotation.value().length() > 0) {
                        methodName = methodAnnotation.value();
                    }
                }
            }
            if (isMethod) {
                if ((method.getModifiers() & 0x8) > 0) {
                    if (!this.staticMembers.containsKey(methodName)) {
                        this.staticMembers.put(methodName, new ZenNativeMember());
                    }
                    this.staticMembers.get(methodName).addMethod(new JavaMethod(method, types));
                }
                else {
                    if (!this.members.containsKey(methodName)) {
                        this.members.put(methodName, new ZenNativeMember());
                    }
                    this.members.get(methodName).addMethod(new JavaMethod(method, types));
                }
            }
        }
        for (final Field field : this.cls.getFields()) {
            for (final Annotation annotation3 : field.getAnnotations()) {
                if (annotation3 instanceof ZenProperty) {
                    final ZenProperty zenProperty = (ZenProperty)annotation3;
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
                    final Map<String, ZenNativeMember> memberMap = Modifier.isStatic(field.getModifiers()) ? this.staticMembers : this.members;
                    memberMap.putIfAbsent(propertyName, new ZenNativeMember());
                    final ZenNativeMember zenNativeMember = memberMap.get(propertyName);
                    try {
                        final Method getterMethod = this.cls.getMethod(getterName, (Class<?>[])new Class[0]);
                        this.checkGetter(getterMethod, this.cls);
                        zenNativeMember.setGetter(new JavaMethod(getterMethod, types));
                    }
                    catch (final NoSuchMethodException e) {
                        final ZenFieldMethod getterMethod2 = new ZenFieldMethod(field, types, false);
                        zenNativeMember.setGetter(getterMethod2);
                        memberMap.putIfAbsent(getterName, new ZenNativeMember());
                        memberMap.get(getterName).addMethod(getterMethod2);
                    }
                    if (!Modifier.isFinal(field.getModifiers())) {
                        try {
                            final Method setterMethod = this.cls.getMethod(setterName, field.getType());
                            this.checkSetter(setterMethod, this.cls);
                            zenNativeMember.setSetter(new JavaMethod(setterMethod, types));
                        }
                        catch (final NoSuchMethodException e) {
                            final ZenFieldMethod setterMethod2 = new ZenFieldMethod(field, types, true);
                            zenNativeMember.setSetter(setterMethod2);
                            memberMap.putIfAbsent(setterName, new ZenNativeMember());
                            memberMap.get(setterName).addMethod(setterMethod2);
                        }
                    }
                }
            }
        }
        for (final Constructor constructor : this.cls.getConstructors()) {
            if (constructor.isAnnotationPresent(ZenConstructor.class)) {
                this.constructors.add(new ZenNativeConstructor(constructor));
            }
        }
        this.iteratorType = iterator;
        this.iteratorAnnotation = _iteratorAnnotation;
        this.classPkg = _classPkg;
        this.className = _className;
    }
    
    private void checkGetter(final Method method, final Class cls) {
        if (method.getReturnType().equals(Void.TYPE)) {
            throw new RuntimeException("ZenGetter needs a non Void returntype - " + cls.getName() + "." + method.getName());
        }
        if (method.getParameterCount() > 0) {
            throw new RuntimeException("ZenGetter may not have any parameters - " + cls.getName() + "." + method.getName());
        }
    }
    
    private void checkSetter(final Method method, final Class cls) {
        if (method.getParameterCount() != 1) {
            throw new RuntimeException("ZenSetter must have exactly one parameter - " + cls.getName() + "." + method.getName());
        }
        if (!method.getReturnType().equals(Void.TYPE)) {
            throw new RuntimeException("ZenSetter must have a void return type");
        }
    }
    
    public Class getNativeClass() {
        return this.cls;
    }
    
    public void completeIterators(final IEnvironmentGlobal environment) {
        if (this.iteratorAnnotation instanceof IterableSimple) {
            final IterableSimple annotation = (IterableSimple)this.iteratorAnnotation;
            this.iteratorValueType = ZenType.parse(annotation.value(), environment);
        }
        if (this.iteratorAnnotation instanceof IterableList) {
            final IterableList annotation2 = (IterableList)this.iteratorAnnotation;
            this.iteratorKeyType = ZenTypeInt.INSTANCE;
            this.iteratorValueType = ZenType.parse(annotation2.value(), environment);
        }
        if (this.iteratorAnnotation instanceof IterableMap) {
            final IterableMap annotation3 = (IterableMap)this.iteratorAnnotation;
            this.iteratorKeyType = ZenType.parse(annotation3.key(), environment);
            this.iteratorValueType = ZenType.parse(annotation3.value(), environment);
        }
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal global) {
        if (!global.containsClass(this.anyName2)) {
            global.putClass(this.anyName2, new byte[0]);
        }
        return this.anyName;
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        final ZenNativeMember member = this.members.get(name);
        if (member == null) {
            for (final ZenTypeNative type : this.implementing) {
                if (type.hasMember(name)) {
                    return type.getMember(position, environment, value, name);
                }
            }
        }
        if (member != null) {
            return member.instance(position, environment, value);
        }
        final Expression evalue = value.eval(environment);
        IPartialExpression member2 = this.memberExpansion(position, environment, evalue, name);
        if (member2 == null) {
            for (final ZenTypeNative type2 : this.implementing) {
                member2 = type2.memberExpansion(position, environment, evalue, name);
                if (member2 != null) {
                    break;
                }
            }
        }
        if (member2 != null) {
            return member2;
        }
        if (this.hasBinary(ZenTypeNative.STRING, OperatorType.MEMBERGETTER)) {
            return this.binary(position, environment, value.eval(environment), new ExpressionString(position, name), OperatorType.MEMBERGETTER);
        }
        environment.error(position, "No such member in " + this.getName() + ": " + name);
        return new ExpressionInvalid(position);
    }
    
    private boolean hasMember(final String name) {
        if (this.members.containsKey(name)) {
            return true;
        }
        for (final ZenTypeNative zenTypeNative : this.implementing) {
            if (zenTypeNative.hasStaticMember(name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        final ZenNativeMember member = this.staticMembers.get(name);
        if (member == null) {
            for (final ZenTypeNative type : this.implementing) {
                if (type.hasStaticMember(name)) {
                    return type.getStaticMember(position, environment, name);
                }
            }
        }
        if (member != null) {
            return member.instance(position, environment);
        }
        IPartialExpression member2 = this.staticMemberExpansion(position, environment, name);
        if (member2 == null) {
            for (final ZenTypeNative type2 : this.implementing) {
                member2 = type2.staticMemberExpansion(position, environment, name);
                if (member2 != null) {
                    break;
                }
            }
        }
        if (member2 == null) {
            environment.error(position, "No such static member in " + this.getName() + ": " + name);
            return new ExpressionInvalid(position);
        }
        return member2;
    }
    
    private boolean hasStaticMember(final String name) {
        if (this.staticMembers.containsKey(name)) {
            return true;
        }
        for (final ZenTypeNative zenTypeNative : this.implementing) {
            if (zenTypeNative.hasStaticMember(name)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        this.completeIterators(methodOutput);
        switch (this.iteratorType) {
            case 1: {
                if (numValues == 1) {
                    return new IteratorIterable(methodOutput.getOutput(), this.iteratorValueType);
                }
                if (numValues == 2) {
                    return new IteratorList(methodOutput.getOutput(), this.iteratorValueType);
                }
                break;
            }
            case 3: {
                if (numValues == 1) {
                    return new IteratorMapKeys(methodOutput.getOutput(), new ZenTypeAssociative(this.iteratorValueType, this.iteratorKeyType));
                }
                if (numValues == 2) {
                    return new IteratorMap(methodOutput.getOutput(), new ZenTypeAssociative(this.iteratorValueType, this.iteratorKeyType));
                }
                break;
            }
            case 2: {
                if (numValues == 1) {
                    return new IteratorIterable(methodOutput.getOutput(), this.iteratorValueType);
                }
                if (numValues == 2) {
                    return new IteratorList(methodOutput.getOutput(), this.iteratorValueType);
                }
                break;
            }
        }
        return null;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        if (this.cls.getSuperclass() != null) {
            final ZenType superType = environment.getType(this.cls.getSuperclass());
            rules.registerCastingRule(superType, new CastingRuleNone(this, superType));
            superType.constructCastingRules(environment, rules, followCasters);
        }
        for (final Class iface : this.cls.getInterfaces()) {
            final ZenType ifaceType = environment.getType(iface);
            rules.registerCastingRule(ifaceType, new CastingRuleNone(this, ifaceType));
            ifaceType.constructCastingRules(environment, rules, followCasters);
        }
        if (followCasters) {
            for (final ZenNativeCaster caster : this.casters) {
                caster.constructCastingRule(rules);
            }
            final TypeExpansion expansion = environment.getExpansion(this.getName());
            if (expansion != null) {
                expansion.constructCastingRules(environment, rules);
            }
        }
        rules.registerCastingRule(ZenTypeNative.BOOL, new CastingNotNull(this));
        rules.registerCastingRule(ZenTypeNative.ANY, new CastingRuleNullableStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeNative.ANY, this)));
    }
    
    @Override
    public boolean canCastExplicit(final ZenType type, final IEnvironmentGlobal environment) {
        return type == this || this.canCastImplicit(type, environment) || type.canCastExplicit(this, environment);
    }
    
    @Override
    public Class toJavaClass() {
        return this.cls;
    }
    
    @Override
    public org.objectweb.asm.Type toASMType() {
        return org.objectweb.asm.Type.getType((Class)this.cls);
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(this.cls);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        for (final ZenNativeOperator unaryOperator : this.unaryOperators) {
            if (unaryOperator.getOperator() == operator) {
                return new ExpressionCallVirtual(position, environment, unaryOperator.getMethod(), value, new Expression[0]);
            }
        }
        for (final ZenTypeNative parent : this.implementing) {
            if (parent.hasTernary(this, operator)) {
                return parent.unary(position, environment, value, operator);
            }
        }
        environment.error(position, "operator not supported");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        for (final ZenNativeOperator binaryOperator : this.binaryOperators) {
            if (binaryOperator.getOperator() == operator) {
                return new ExpressionCallVirtual(position, environment, binaryOperator.getMethod(), left, new Expression[] { right });
            }
        }
        for (final ZenTypeNative parent : this.implementing) {
            if (parent.hasBinary(right.getType(), operator)) {
                return parent.binary(position, environment, left, right, operator);
            }
        }
        environment.error(position, "operator not supported");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        for (final ZenNativeOperator trinaryOperator : this.trinaryOperators) {
            if (trinaryOperator.getOperator() == operator) {
                return new ExpressionCallVirtual(position, environment, trinaryOperator.getMethod(), first, new Expression[] { second, third });
            }
        }
        for (final ZenTypeNative parent : this.implementing) {
            if (parent.hasTernary(third.getType(), operator)) {
                return parent.trinary(position, environment, first, second, third, operator);
            }
        }
        environment.error(position, "operator not supported");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        if (type == CompareType.EQ || type == CompareType.NE) {
            for (final ZenNativeOperator binaryOperator : this.binaryOperators) {
                if (binaryOperator.getOperator() == OperatorType.EQUALS) {
                    final Expression result = new ExpressionCallVirtual(position, environment, binaryOperator.getMethod(), left, new Expression[] { right });
                    if (type == CompareType.EQ) {
                        return result;
                    }
                    return new ExpressionArithmeticUnary(position, OperatorType.NOT, result);
                }
            }
        }
        return new ExpressionCompareGeneric(position, this.binary(position, environment, left, right, OperatorType.COMPARE), type);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        for (final ZenNativeConstructor constructor : this.constructors) {
            if (constructor.canAccept(environment, arguments)) {
                return constructor.call(position, arguments);
            }
        }
        environment.error(position, "Could not find matching constructor with " + arguments.length + " arguments!");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return new ZenType[numArguments];
    }
    
    private boolean hasBinary(final ZenType type, final OperatorType operator) {
        for (final ZenNativeOperator binaryOperator : this.binaryOperators) {
            if (binaryOperator.getOperator() == operator) {
                return true;
            }
        }
        for (final ZenTypeNative parent : this.implementing) {
            if (parent.hasBinary(type, operator)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean hasTernary(final ZenType type, final OperatorType operator) {
        for (final ZenNativeOperator ternaryOperator : this.trinaryOperators) {
            if (ternaryOperator.getOperator() == operator) {
                return true;
            }
        }
        for (final ZenTypeNative parent : this.implementing) {
            if (parent.hasTernary(type, operator)) {
                return true;
            }
        }
        return false;
    }
    
    private boolean hasUnary(final ZenType type, final OperatorType operator) {
        for (final ZenNativeOperator unaryOperator : this.unaryOperators) {
            if (unaryOperator.getOperator() == operator) {
                return true;
            }
        }
        for (final ZenTypeNative parent : this.implementing) {
            if (parent.hasUnary(type, operator)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public String getName() {
        return this.classPkg + '.' + this.className;
    }
    
    @Override
    public String toString() {
        return "ZenTypeNative: " + this.getName();
    }
    
    public List<String> dumpTypeInfo() {
        final List<String> stringList = new ArrayList<String>();
        this.members.forEach((s, zenNativeMember) -> {
            stringList.add("Members: " + s);
            zenNativeMember.getMethods().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final IJavaMethod iJavaMethod = iterator.next();
                stringList.add("\t" + iJavaMethod.toString());
            }
            if (zenNativeMember.getGetter() != null) {
                stringList.add("Getter: " + zenNativeMember.getGetter().toString());
            }
            if (zenNativeMember.getSetter() != null) {
                stringList.add("Setter: " + zenNativeMember.getSetter().toString());
            }
            return;
        });
        this.staticMembers.forEach((s, zenNativeMember) -> {
            stringList.add("Static Members: " + s);
            zenNativeMember.getMethods().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final IJavaMethod iJavaMethod2 = iterator2.next();
                stringList.add("\t" + iJavaMethod2.toString());
            }
            if (zenNativeMember.getGetter() != null) {
                stringList.add("Static Getter: " + zenNativeMember.getGetter().toString());
            }
            if (zenNativeMember.getSetter() != null) {
                stringList.add("Static Setter: " + zenNativeMember.getSetter().toString());
            }
            return;
        });
        return stringList;
    }
    
    public Map<String, ZenNativeMember> getMembers() {
        return this.members;
    }
    
    public Map<String, ZenNativeMember> getStaticMembers() {
        return this.staticMembers;
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    private void addSubtypes(final Queue<ZenTypeNative> todo, final ITypeRegistry types) {
        while (!todo.isEmpty()) {
            final ZenTypeNative current = todo.poll();
            if (current.cls.getSuperclass() != Object.class) {
                final ZenType type = types.getType(current.cls.getSuperclass());
                if (type instanceof ZenTypeNative) {
                    todo.offer((ZenTypeNative)type);
                    this.implementing.add((ZenTypeNative)type);
                }
            }
            for (final Class iface : current.cls.getInterfaces()) {
                final ZenType type2 = types.getType(iface);
                if (type2 instanceof ZenTypeNative) {
                    todo.offer((ZenTypeNative)type2);
                    this.implementing.add((ZenTypeNative)type2);
                }
            }
        }
    }
    
    @Override
    public List<DumpZenType> asDumpedObject() {
        return (List<DumpZenType>)Collections.singletonList(new DumpZenTypeNative(this.toJavaClass(), this.getName(), this.members, this.staticMembers, this.casters, this.trinaryOperators, this.binaryOperators, this.unaryOperators));
    }
    
    @Override
    public String getNameForInterfaceSignature() {
        return this.getName().replace('.', '_');
    }
    
    private class AnyNativeDefinition implements IAnyDefinition
    {
        private final IEnvironmentGlobal environment;
        
        public AnyNativeDefinition(final IEnvironmentGlobal environment) {
            this.environment = environment;
        }
        
        @Override
        public void defineMembers(final ClassVisitor output) {
            output.visitField(2, "value", "F", (String)null, (Object)null);
            final MethodOutput valueOf = new MethodOutput(output, 9, "valueOf", "(F)" + ZenTypeUtil.signature(IAny.class), null, null);
            valueOf.start();
            valueOf.newObject(ZenTypeNative.this.anyName2);
            valueOf.dup();
            valueOf.load(ZenTypeNative.this.toASMType(), 0);
            valueOf.construct(ZenTypeNative.this.anyName2, "L" + ZenTypeNative.this.cls.getName() + ";");
            valueOf.returnObject();
            valueOf.end();
            final MethodOutput constructor = new MethodOutput(output, 1, "<init>", "(L" + ZenTypeNative.this.cls.getName() + ";)V", null, null);
            constructor.start();
            constructor.loadObject(0);
            constructor.invokeSpecial(ZenTypeUtil.internal(Object.class), "<init>", "()V");
            constructor.loadObject(0);
            constructor.load(org.objectweb.asm.Type.FLOAT_TYPE, 1);
            constructor.putField(ZenTypeNative.this.anyName2, "value", "L" + ZenTypeNative.this.cls.getName() + ";");
            constructor.returnType(org.objectweb.asm.Type.VOID_TYPE);
            constructor.end();
        }
        
        @Override
        public void defineStaticCanCastImplicit(final MethodOutput output) {
            output.constant(org.objectweb.asm.Type.getType(ZenTypeNative.this.cls));
            output.loadObject(1);
            output.invokeVirtual(Class.class, "isAssignableFrom", Boolean.TYPE, Class.class);
            final Label lblNotAssignable = new Label();
            output.ifEQ(lblNotAssignable);
            output.iConst1();
            output.returnInt();
            output.label(lblNotAssignable);
            for (final ZenNativeCaster caster : ZenTypeNative.this.casters) {
                caster.compileAnyCanCastImplicit(ZenTypeNative.this, output, this.environment, 0);
            }
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeNative.this.getName());
            if (expansion != null) {
                expansion.compileAnyCanCastImplicit(ZenTypeNative.this, output, this.environment, 0);
            }
            output.iConst0();
            output.returnInt();
        }
        
        @Override
        public void defineStaticAs(final MethodOutput output) {
            output.constant(org.objectweb.asm.Type.getType(ZenTypeNative.this.cls));
            output.loadObject(1);
            output.invokeVirtual(Class.class, "isAssignableFrom", Boolean.TYPE, Class.class);
            final Label lblNotAssignable = new Label();
            output.ifEQ(lblNotAssignable);
            output.loadObject(0);
            output.returnObject();
            output.label(lblNotAssignable);
            for (final ZenNativeCaster caster : ZenTypeNative.this.casters) {
                caster.compileAnyCast(ZenTypeNative.this, output, this.environment, 0, 1);
            }
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeNative.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenTypeNative.this, output, this.environment, 0, 1);
            }
            AnyClassWriter.throwCastException(output, "float", 1);
        }
        
        @Override
        public void defineNot(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "not");
        }
        
        @Override
        public void defineNeg(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "negate");
        }
        
        @Override
        public void defineAdd(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "+");
        }
        
        @Override
        public void defineSub(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "-");
        }
        
        @Override
        public void defineCat(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "~");
        }
        
        @Override
        public void defineMul(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "*");
        }
        
        @Override
        public void defineDiv(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "/");
        }
        
        @Override
        public void defineMod(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "%");
        }
        
        @Override
        public void defineAnd(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "&");
        }
        
        @Override
        public void defineOr(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "|");
        }
        
        @Override
        public void defineXor(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "^");
        }
        
        @Override
        public void defineRange(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "..");
        }
        
        @Override
        public void defineCompareTo(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "compare");
        }
        
        @Override
        public void defineContains(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "in");
        }
        
        @Override
        public void defineMemberGet(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "member get");
        }
        
        @Override
        public void defineMemberSet(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "member set");
        }
        
        @Override
        public void defineMemberCall(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "member call");
        }
        
        @Override
        public void defineIndexGet(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "index get");
        }
        
        @Override
        public void defineIndexSet(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "index set");
        }
        
        @Override
        public void defineCall(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "call");
        }
        
        @Override
        public void defineAsBool(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "asBool");
        }
        
        @Override
        public void defineAsByte(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "asByte");
        }
        
        @Override
        public void defineAsShort(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "asShort");
        }
        
        @Override
        public void defineAsInt(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "asInt");
        }
        
        @Override
        public void defineAsLong(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "asLong");
        }
        
        @Override
        public void defineAsFloat(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "asFloat");
        }
        
        @Override
        public void defineAsDouble(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "asDouble");
        }
        
        @Override
        public void defineAsString(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "asString");
        }
        
        @Override
        public void defineAs(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "as");
        }
        
        @Override
        public void defineIs(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "is");
        }
        
        @Override
        public void defineGetNumberType(final MethodOutput output) {
            output.iConst0();
            output.returnInt();
        }
        
        @Override
        public void defineIteratorSingle(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "iterator");
        }
        
        @Override
        public void defineIteratorMulti(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "iterator");
        }
        
        @Override
        public void defineEquals(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "equals");
        }
        
        @Override
        public void defineHashCode(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, ZenTypeNative.this.getName(), "hashCode");
        }
    }
    
    private class ZenNativeConstructor
    {
        private final Constructor<?> constructor;
        
        private ZenNativeConstructor(final Constructor<?> constructor) {
            this.constructor = constructor;
        }
        
        boolean canAccept(final IEnvironmentGlobal environment, final Expression... arguments) {
            final Class<?>[] parameters = this.constructor.getParameterTypes();
            if (arguments.length != parameters.length) {
                return false;
            }
            for (int i = 0; i < arguments.length; ++i) {
                if (!arguments[i].getType().canCastImplicit(environment.getType(parameters[i]), environment)) {
                    return false;
                }
            }
            return true;
        }
        
        public Expression call(final ZenPosition position, final Expression... arguments) {
            return new Expression(position) {
                @Override
                public void compile(final boolean result, final IEnvironmentMethod environment) {
                    environment.getOutput().newObject(ZenTypeNative.this.getNativeClass());
                    environment.getOutput().dup();
                    for (int i = 0; i < arguments.length; ++i) {
                        final Expression argument = arguments[i];
                        argument.cast(this.getPosition(), environment, environment.getType(ZenNativeConstructor.this.constructor.getParameterTypes()[i])).compile(true, environment);
                    }
                    final String signatureBuilder = Arrays.stream(ZenNativeConstructor.this.constructor.getParameterTypes()).map((Function<? super Class, ?>)org.objectweb.asm.Type::getDescriptor).collect((Collector<? super Object, ?, String>)Collectors.joining("", "(", ")V"));
                    environment.getOutput().invokeSpecial(org.objectweb.asm.Type.getInternalName((Class)ZenNativeConstructor.this.constructor.getDeclaringClass()), "<init>", signatureBuilder);
                }
                
                @Override
                public ZenType getType() {
                    return ZenTypeNative.this;
                }
            };
        }
    }
}
