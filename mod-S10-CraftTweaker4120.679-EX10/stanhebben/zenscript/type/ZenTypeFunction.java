// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.expression.ExpressionNull;
import java.util.Arrays;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import java.lang.reflect.Type;
import java.lang.reflect.Method;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import java.util.HashMap;
import stanhebben.zenscript.definitions.ParsedFunctionArgument;
import java.util.List;
import stanhebben.zenscript.type.casting.CastingRuleMatchedFunction;
import java.util.Map;
import stanhebben.zenscript.parser.expression.ParsedExpression;

public class ZenTypeFunction extends ZenType
{
    protected final ZenType returnType;
    protected final ZenType[] argumentTypes;
    protected final ParsedExpression[] defaultExpressions;
    private final String name;
    protected final Map<ZenType, CastingRuleMatchedFunction> implementedInterfaces;
    
    public ZenTypeFunction(final ZenType returnType, final List<ParsedFunctionArgument> arguments) {
        this.implementedInterfaces = new HashMap<ZenType, CastingRuleMatchedFunction>();
        this.returnType = returnType;
        this.argumentTypes = new ZenType[arguments.size()];
        this.defaultExpressions = new ParsedExpression[arguments.size()];
        for (int i = 0; i < this.argumentTypes.length; ++i) {
            final ParsedFunctionArgument argument = arguments.get(i);
            this.argumentTypes[i] = argument.getType();
            this.defaultExpressions[i] = argument.getDefaultExpression();
        }
        final StringBuilder nameBuilder = new StringBuilder();
        nameBuilder.append("function(");
        boolean first = true;
        for (final ZenType type : this.argumentTypes) {
            if (first) {
                first = false;
            }
            else {
                nameBuilder.append(',');
            }
            nameBuilder.append(type.getName());
        }
        nameBuilder.append(returnType.getName());
        this.name = nameBuilder.toString();
    }
    
    public ZenTypeFunction(final ZenType returnType, final ZenType[] argumentTypes) {
        this.implementedInterfaces = new HashMap<ZenType, CastingRuleMatchedFunction>();
        this.returnType = returnType;
        this.argumentTypes = argumentTypes;
        this.defaultExpressions = new ParsedExpression[argumentTypes.length];
        final StringBuilder nameBuilder = new StringBuilder();
        nameBuilder.append("function(");
        boolean first = true;
        for (final ZenType type : argumentTypes) {
            if (first) {
                first = false;
            }
            else {
                nameBuilder.append(',');
            }
            nameBuilder.append(type.getName());
        }
        nameBuilder.append(')');
        nameBuilder.append(returnType.getName());
        this.name = nameBuilder.toString();
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal global) {
        throw new UnsupportedOperationException("functions cannot yet be used as any value");
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        environment.error(position, "Functions have no members");
        return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "Functions have no static members");
        return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public ICastingRule getCastingRule(final ZenType type, final IEnvironmentGlobal environment) {
        if (this.implementedInterfaces.containsKey(type)) {
            return this.implementedInterfaces.get(type);
        }
        final Class<?> cls = type.toJavaClass();
        System.out.println("Can cast this function to " + cls.getName() + "?");
        final Method method = ZenTypeUtil.findFunctionalInterfaceMethod(cls);
        if (method == null) {
            return null;
        }
        final ZenType methodReturnType = environment.getType(method.getGenericReturnType());
        ICastingRule returnCastingRule = null;
        if (!this.returnType.equals(methodReturnType)) {
            returnCastingRule = this.returnType.getCastingRule(environment.getType(method.getGenericReturnType()), environment);
            if (returnCastingRule == null) {
                System.out.println("Return types don't match");
                return null;
            }
        }
        final Type[] methodParameters = method.getGenericParameterTypes();
        if (methodParameters.length < this.argumentTypes.length) {
            System.out.println("Argument count doesn't match");
            return null;
        }
        final ICastingRule[] argumentCastingRules = new ICastingRule[this.argumentTypes.length];
        for (int i = 0; i < argumentCastingRules.length; ++i) {
            final ZenType argumentType = environment.getType(methodParameters[i]);
            if (!argumentType.equals(this.argumentTypes[i])) {
                argumentCastingRules[i] = argumentType.getCastingRule(this.argumentTypes[i], environment);
                if (argumentCastingRules[i] == null) {
                    System.out.println("Argument " + i + " doesn't match");
                    System.out.println("Cannot cast " + argumentType.getName() + " to " + this.argumentTypes[i].getName());
                    return null;
                }
            }
        }
        final CastingRuleMatchedFunction castingRule = new CastingRuleMatchedFunction(this, type, returnCastingRule, argumentCastingRules);
        this.implementedInterfaces.put(type, castingRule);
        System.out.println("Can cast this function");
        return castingRule;
    }
    
    @Override
    public org.objectweb.asm.Type toASMType() {
        return org.objectweb.asm.Type.getType((Class)Object.class);
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return "Ljava/lang/Object;";
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        environment.error(position, "cannot apply operators on a function");
        return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        environment.error(position, "cannot apply operators on a function");
        return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        environment.error(position, "cannot apply operators on a function");
        return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        environment.error(position, "cannot apply operators on a function");
        return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return null;
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        return Arrays.copyOf(this.argumentTypes, numArguments);
    }
    
    @Override
    public Class toJavaClass() {
        return null;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    public ZenType getReturnType() {
        return this.returnType;
    }
    
    public ZenType[] getArgumentTypes() {
        return this.argumentTypes;
    }
    
    @Override
    public String getNameForInterfaceSignature() {
        return ZenTypeFunctionCallable.makeInterfaceName(this.returnType, this.argumentTypes);
    }
}
