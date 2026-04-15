// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.expression.ExpressionNull;
import stanhebben.zenscript.expression.ExpressionCompareGeneric;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionCallVirtual;
import stanhebben.zenscript.util.AnyClassWriter;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.ZenTypeUtil;
import org.objectweb.asm.Type;
import stanhebben.zenscript.value.IAny;
import stanhebben.zenscript.type.casting.CastingAnyString;
import stanhebben.zenscript.type.casting.CastingAnyDouble;
import stanhebben.zenscript.type.casting.CastingAnyFloat;
import stanhebben.zenscript.type.casting.CastingAnyLong;
import stanhebben.zenscript.type.casting.CastingAnyInt;
import stanhebben.zenscript.type.casting.CastingAnyShort;
import stanhebben.zenscript.type.casting.CastingAnyByte;
import stanhebben.zenscript.type.casting.CastingRuleNullableStaticMethod;
import stanhebben.zenscript.type.casting.CastingAnyBool;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.type.casting.CastingRuleAnyAs;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;

public class ZenTypeAny extends ZenType
{
    public static final ZenTypeAny INSTANCE;
    
    private ZenTypeAny() {
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        environment.error(position, "any values not yet supported");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "any values not yet supported");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public ICastingRule getCastingRule(final ZenType type, final IEnvironmentGlobal environment) {
        final ICastingRule base = super.getCastingRule(type, environment);
        if (base == null) {
            return new CastingRuleAnyAs(type);
        }
        return base;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeAny.BOOL, CastingAnyBool.INSTANCE);
        rules.registerCastingRule(ZenTypeAny.BOOLOBJECT, new CastingRuleNullableStaticMethod(ZenTypeAny.BOOL_VALUEOF, CastingAnyBool.INSTANCE));
        rules.registerCastingRule(ZenTypeAny.BYTE, CastingAnyByte.INSTANCE);
        rules.registerCastingRule(ZenTypeAny.BYTEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeAny.BYTE_VALUEOF, CastingAnyByte.INSTANCE));
        rules.registerCastingRule(ZenTypeAny.SHORT, CastingAnyShort.INSTANCE);
        rules.registerCastingRule(ZenTypeAny.SHORTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeAny.SHORT_VALUEOF, CastingAnyShort.INSTANCE));
        rules.registerCastingRule(ZenTypeAny.INT, CastingAnyInt.INSTANCE);
        rules.registerCastingRule(ZenTypeAny.INTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeAny.INT_VALUEOF, CastingAnyInt.INSTANCE));
        rules.registerCastingRule(ZenTypeAny.LONG, CastingAnyLong.INSTANCE);
        rules.registerCastingRule(ZenTypeAny.LONGOBJECT, new CastingRuleNullableStaticMethod(ZenTypeAny.LONG_VALUEOF, CastingAnyLong.INSTANCE));
        rules.registerCastingRule(ZenTypeAny.FLOAT, CastingAnyFloat.INSTANCE);
        rules.registerCastingRule(ZenTypeAny.FLOATOBJECT, new CastingRuleNullableStaticMethod(ZenTypeAny.FLOAT_VALUEOF, CastingAnyFloat.INSTANCE));
        rules.registerCastingRule(ZenTypeAny.DOUBLE, CastingAnyDouble.INSTANCE);
        rules.registerCastingRule(ZenTypeAny.DOUBLEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeAny.DOUBLE_VALUEOF, CastingAnyDouble.INSTANCE));
        rules.registerCastingRule(ZenTypeAny.STRING, CastingAnyString.INSTANCE);
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public boolean canCastExplicit(final ZenType type, final IEnvironmentGlobal environment) {
        return true;
    }
    
    @Override
    public Class toJavaClass() {
        return IAny.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)IAny.class);
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(IAny.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        switch (operator) {
            case NEG: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_NEG, value, new Expression[0]);
            }
            case NOT: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_NOT, value, new Expression[0]);
            }
            default: {
                return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
            }
        }
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        switch (operator) {
            case ADD: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_ADD, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case CAT: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_CAT, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case SUB: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_SUB, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case MUL: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_MUL, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case DIV: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_DIV, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case MOD: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_MOD, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case AND: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_AND, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case OR: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_OR, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case XOR: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_XOR, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case CONTAINS: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_CONTAINS, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case INDEXGET: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_INDEXGET, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case RANGE: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_RANGE, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case COMPARE: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_COMPARETO, left, new Expression[] { right.cast(position, environment, ZenTypeAny.ANY) });
            }
            case MEMBERGETTER: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_MEMBERGET, left, new Expression[] { right.cast(position, environment, ZenTypeAny.STRING) });
            }
            default: {
                return new ExpressionInvalid(position, ZenTypeAny.ANY);
            }
        }
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        switch (operator) {
            case INDEXSET: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_INDEXSET, first, new Expression[] { second.cast(position, environment, ZenTypeAny.ANY), third.cast(position, environment, ZenTypeAny.ANY) });
            }
            case MEMBERSETTER: {
                return new ExpressionCallVirtual(position, environment, AnyClassWriter.METHOD_MEMBERSET, first, new Expression[] { second.cast(position, environment, ZenTypeAny.STRING), third.cast(position, environment, ZenTypeAny.ANY) });
            }
            default: {
                return new ExpressionInvalid(position, ZenTypeAny.ANY);
            }
        }
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        final Expression comparator = new ExpressionCallVirtual(position, environment, JavaMethod.get(environment, IAny.class, "compareTo", IAny.class), left, new Expression[] { right });
        return new ExpressionCompareGeneric(position, comparator, type);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return new ExpressionCallVirtual(position, environment, JavaMethod.get(environment, IAny.class, "call", IAny[].class), receiver, arguments);
    }
    
    @Override
    public ZenType[] predictCallTypes(final int numArguments) {
        final ZenType[] result = new ZenType[numArguments];
        for (int i = 0; i < result.length; ++i) {
            result[i] = ZenTypeAny.ANY;
        }
        return result;
    }
    
    @Override
    public String getName() {
        return "any";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        throw new UnsupportedOperationException("Cannot get any class name from the any type. That's like trying to stuff a freezer into a freezer.");
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeAny();
    }
}
