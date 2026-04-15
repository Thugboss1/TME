// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.util.ZenTypeUtil;
import java.util.Collections;
import stanhebben.zenscript.dump.types.DumpZenType;
import java.util.Objects;
import stanhebben.zenscript.type.expand.ZenExpandCaster;
import stanhebben.zenscript.TypeExpansion;
import org.objectweb.asm.Type;
import stanhebben.zenscript.type.casting.CastingRuleDelegateMap;
import java.util.HashMap;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.ZenPosition;
import java.util.List;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.parser.Token;
import stanhebben.zenscript.parser.ParseException;
import java.util.ArrayList;
import java.io.IOException;
import stanhebben.zenscript.ZenParsedFile;
import stanhebben.zenscript.ZenTokener;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.type.casting.ICastingRule;
import java.util.Map;
import stanhebben.zenscript.type.natives.IJavaMethod;
import stanhebben.zenscript.dump.IDumpConvertable;

public abstract class ZenType implements IDumpConvertable
{
    public static final ZenTypeAny ANY;
    public static final ZenTypeBool BOOL;
    public static final ZenTypeBoolObject BOOLOBJECT;
    public static final ZenTypeByte BYTE;
    public static final ZenTypeByteObject BYTEOBJECT;
    public static final ZenTypeShort SHORT;
    public static final ZenTypeShortObject SHORTOBJECT;
    public static final ZenTypeInt INT;
    public static final ZenTypeIntObject INTOBJECT;
    public static final ZenTypeLong LONG;
    public static final ZenTypeLongObject LONGOBJECT;
    public static final ZenTypeFloat FLOAT;
    public static final ZenTypeFloatObject FLOATOBJECT;
    public static final ZenTypeDouble DOUBLE;
    public static final ZenTypeDoubleObject DOUBLEOBJECT;
    public static final ZenTypeString STRING;
    public static final ZenTypeVoid VOID;
    public static final ZenTypeNull NULL;
    public static final ZenTypeIntRange INTRANGE;
    public static final ZenTypeArrayBasic ANYARRAY;
    public static final ZenTypeAssociative ANYMAP;
    public static final int NUM_BYTE = 1;
    public static final int NUM_SHORT = 2;
    public static final int NUM_INT = 3;
    public static final int NUM_LONG = 4;
    public static final int NUM_FLOAT = 5;
    public static final int NUM_DOUBLE = 6;
    protected static final IJavaMethod BOOL_VALUEOF;
    protected static final IJavaMethod BYTE_VALUEOF;
    protected static final IJavaMethod SHORT_VALUEOF;
    protected static final IJavaMethod INT_VALUEOF;
    protected static final IJavaMethod LONG_VALUEOF;
    protected static final IJavaMethod FLOAT_VALUEOF;
    protected static final IJavaMethod DOUBLE_VALUEOF;
    protected static final IJavaMethod BOOL_VALUE;
    protected static final IJavaMethod BYTE_VALUE;
    protected static final IJavaMethod SHORT_VALUE;
    protected static final IJavaMethod INT_VALUE;
    protected static final IJavaMethod LONG_VALUE;
    protected static final IJavaMethod FLOAT_VALUE;
    protected static final IJavaMethod DOUBLE_VALUE;
    protected static final IJavaMethod BOOL_TOSTRING_STATIC;
    protected static final IJavaMethod BYTE_TOSTRING_STATIC;
    protected static final IJavaMethod SHORT_TOSTRING_STATIC;
    protected static final IJavaMethod INT_TOSTRING_STATIC;
    protected static final IJavaMethod LONG_TOSTRING_STATIC;
    protected static final IJavaMethod FLOAT_TOSTRING_STATIC;
    protected static final IJavaMethod DOUBLE_TOSTRING_STATIC;
    protected static final IJavaMethod BOOL_TOSTRING;
    protected static final IJavaMethod BYTE_TOSTRING;
    protected static final IJavaMethod SHORT_TOSTRING;
    protected static final IJavaMethod INT_TOSTRING;
    protected static final IJavaMethod LONG_TOSTRING;
    protected static final IJavaMethod FLOAT_TOSTRING;
    protected static final IJavaMethod DOUBLE_TOSTRING;
    protected static final IJavaMethod PARSE_BOOL;
    protected static final IJavaMethod PARSE_BYTE;
    protected static final IJavaMethod PARSE_SHORT;
    protected static final IJavaMethod PARSE_INT;
    protected static final IJavaMethod PARSE_LONG;
    protected static final IJavaMethod PARSE_FLOAT;
    protected static final IJavaMethod PARSE_DOUBLE;
    protected static final IJavaMethod PARSE_BOOL_OBJECT;
    protected static final IJavaMethod PARSE_BYTE_OBJECT;
    protected static final IJavaMethod PARSE_SHORT_OBJECT;
    protected static final IJavaMethod PARSE_INT_OBJECT;
    protected static final IJavaMethod PARSE_LONG_OBJECT;
    protected static final IJavaMethod PARSE_FLOAT_OBJECT;
    protected static final IJavaMethod PARSE_DOUBLE_OBJECT;
    protected static final IJavaMethod STRING_COMPARETO;
    private Map<ZenType, ICastingRule> castingRules;
    
    public ZenType() {
        this.castingRules = null;
    }
    
    public static ZenType parse(final String type, final IEnvironmentGlobal environment) {
        try {
            final String fileName = "Internal_ZenTypeParse";
            final ZenTokener parser = new ZenTokener(type, environment.getEnvironment(), "Internal_ZenTypeParse", false);
            parser.setFile(new ZenParsedFile("Internal_ZenTypeParse", "Internal_ZenTypeParse", new ZenTokener("", environment.getEnvironment(), "Internal_ZenTypeParse", false), environment));
            return read(parser, environment);
        }
        catch (final IOException ex) {
            return null;
        }
    }
    
    public static ZenType read(final ZenTokener parser, final IEnvironmentGlobal environment) {
        final Token next = parser.next();
        ZenType base = null;
        switch (next.getType()) {
            case 99: {
                base = ZenType.ANY;
                break;
            }
            case 110: {
                base = ZenType.VOID;
                break;
            }
            case 100: {
                base = ZenType.BOOL;
                break;
            }
            case 101: {
                base = ZenType.BYTE;
                break;
            }
            case 102: {
                base = ZenType.SHORT;
                break;
            }
            case 103: {
                base = ZenType.INT;
                break;
            }
            case 104: {
                base = ZenType.LONG;
                break;
            }
            case 105: {
                base = ZenType.FLOAT;
                break;
            }
            case 106: {
                base = ZenType.DOUBLE;
                break;
            }
            case 107: {
                base = ZenType.STRING;
                break;
            }
            case 1: {
                base = ZenType.ANY;
                final StringBuilder typeName = new StringBuilder();
                typeName.append(next.getValue());
                IPartialExpression partial = environment.getValue(next.getValue(), next.getPosition());
                if (partial == null) {
                    environment.error(next.getPosition(), "could not find type " + (Object)typeName);
                    break;
                }
                while (parser.optional(10) != null) {
                    typeName.append('.');
                    final Token member = parser.required(1, "identifier expected");
                    typeName.append(member.getValue());
                    partial = partial.getMember(member.getPosition(), environment, member.getValue());
                    if (partial == null) {
                        environment.error(member.getPosition(), "could not find type " + (Object)typeName);
                        break;
                    }
                }
                if (partial != null) {
                    base = partial.toType(environment);
                    break;
                }
                break;
            }
            case 108: {
                final List<ZenType> argumentTypes = new ArrayList<ZenType>();
                parser.required(30, "( required");
                if (parser.optional(31) == null) {
                    argumentTypes.add(read(parser, environment));
                    while (parser.optional(11) != null) {
                        argumentTypes.add(read(parser, environment));
                    }
                    parser.required(31, ") required");
                }
                final ZenType returnType = read(parser, environment);
                base = new ZenTypeFunctionCallable(returnType, argumentTypes.toArray(new ZenType[0]), environment.makeClassNameWithMiddleName(next.getPosition().getFile().getClassName()));
                ((ZenTypeFunctionCallable)base).writeInterfaceClass(environment);
                break;
            }
            case 7: {
                base = new ZenTypeArrayList(read(parser, environment));
                parser.required(8, "] expected");
                break;
            }
            default: {
                throw new ParseException(next, "Unknown type: " + next.getValue());
            }
        }
        while (parser.optional(7) != null) {
            if (parser.optional(8) == null) {
                base = new ZenTypeAssociative(base, read(parser, environment));
                parser.required(8, "] expected");
            }
            else {
                base = new ZenTypeArrayBasic(base);
            }
        }
        return base;
    }
    
    public abstract Expression unary(final ZenPosition p0, final IEnvironmentGlobal p1, final Expression p2, final OperatorType p3);
    
    public abstract Expression binary(final ZenPosition p0, final IEnvironmentGlobal p1, final Expression p2, final Expression p3, final OperatorType p4);
    
    public abstract Expression trinary(final ZenPosition p0, final IEnvironmentGlobal p1, final Expression p2, final Expression p3, final Expression p4, final OperatorType p5);
    
    public abstract Expression compare(final ZenPosition p0, final IEnvironmentGlobal p1, final Expression p2, final Expression p3, final CompareType p4);
    
    public abstract IPartialExpression getMember(final ZenPosition p0, final IEnvironmentGlobal p1, final IPartialExpression p2, final String p3);
    
    public abstract IPartialExpression getStaticMember(final ZenPosition p0, final IEnvironmentGlobal p1, final String p2);
    
    public abstract Expression call(final ZenPosition p0, final IEnvironmentGlobal p1, final Expression p2, final Expression... p3);
    
    public ZenType[] predictCallTypes(final int numArguments) {
        return new ZenType[numArguments];
    }
    
    public abstract void constructCastingRules(final IEnvironmentGlobal p0, final ICastingRuleDelegate p1, final boolean p2);
    
    public abstract IZenIterator makeIterator(final int p0, final IEnvironmentMethod p1);
    
    public ICastingRule getCastingRule(final ZenType type, final IEnvironmentGlobal environment) {
        if (this.castingRules == null) {
            this.castingRules = new HashMap<ZenType, ICastingRule>();
            this.constructCastingRules(environment, new CastingRuleDelegateMap(this, this.castingRules), true);
        }
        return this.castingRules.get(type);
    }
    
    public final boolean canCastImplicit(final ZenType type, final IEnvironmentGlobal environment) {
        return this.equals(type) || this.getCastingRule(type, environment) != null || (type.toJavaClass() != null && this.toJavaClass() != null && type.toJavaClass().isAssignableFrom(this.toJavaClass()));
    }
    
    public boolean canCastExplicit(final ZenType type, final IEnvironmentGlobal environment) {
        return this.canCastImplicit(type, environment);
    }
    
    public abstract Class toJavaClass();
    
    public abstract Type toASMType();
    
    public abstract int getNumberType();
    
    public abstract String getSignature();
    
    public abstract boolean isPointer();
    
    public final void compileCast(final ZenPosition position, final IEnvironmentMethod environment, final ZenType type) {
        if (this.equals(type)) {
            return;
        }
        final ICastingRule castingRule = this.getCastingRule(type, environment);
        if (castingRule != null) {
            castingRule.compile(environment);
            return;
        }
        throw new RuntimeException("Cannot cast " + this.getName() + " to " + type.getName());
    }
    
    public abstract String getAnyClassName(final IEnvironmentGlobal p0);
    
    public abstract String getName();
    
    public abstract Expression defaultValue(final ZenPosition p0);
    
    public boolean isLarge() {
        return false;
    }
    
    @Override
    public String toString() {
        return this.getName();
    }
    
    protected Expression unaryExpansion(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        final TypeExpansion expansion = environment.getExpansion(this.getName());
        if (expansion != null) {
            return expansion.unary(position, environment, value, operator);
        }
        return null;
    }
    
    protected Expression binaryExpansion(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        final TypeExpansion expansion = environment.getExpansion(this.getName());
        if (expansion != null) {
            return expansion.binary(position, environment, left, right, operator);
        }
        return null;
    }
    
    protected Expression trinaryExpansion(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        final TypeExpansion expansion = environment.getExpansion(this.getName());
        if (expansion != null) {
            return expansion.ternary(position, environment, first, second, third, operator);
        }
        return null;
    }
    
    protected IPartialExpression memberExpansion(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final String member) {
        final TypeExpansion expansion = environment.getExpansion(this.getName());
        if (expansion != null) {
            return expansion.instanceMember(position, environment, value, member);
        }
        return null;
    }
    
    protected IPartialExpression staticMemberExpansion(final ZenPosition position, final IEnvironmentGlobal environment, final String member) {
        final TypeExpansion expansion = environment.getExpansion(this.getName());
        if (expansion != null) {
            return expansion.staticMember(position, environment, member);
        }
        return null;
    }
    
    protected void constructExpansionCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules) {
        final TypeExpansion expansion = environment.getExpansion(this.getName());
        if (expansion != null) {
            expansion.constructCastingRules(environment, rules);
        }
    }
    
    protected Expression castExpansion(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final ZenType toType) {
        final TypeExpansion expansion = environment.getExpansion(this.getName());
        if (expansion != null) {
            final ZenExpandCaster caster = expansion.getCaster(toType, environment);
            if (caster != null) {
                return caster.cast(position, environment, value);
            }
        }
        return null;
    }
    
    protected boolean canCastExpansion(final IEnvironmentGlobal environment, final ZenType toType) {
        final String name = this.getName();
        final TypeExpansion expansion = environment.getExpansion(name);
        if (expansion != null) {
            final ZenExpandCaster caster = expansion.getCaster(toType, environment);
            return caster != null;
        }
        return false;
    }
    
    protected boolean compileCastExpansion(final ZenPosition position, final IEnvironmentMethod environment, final ZenType toType) {
        final TypeExpansion expansion = environment.getExpansion(this.getName());
        if (expansion != null) {
            final ZenExpandCaster caster = expansion.getCaster(toType, environment);
            if (caster != null) {
                caster.compile(environment.getOutput());
                return true;
            }
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        return this.getName().hashCode();
    }
    
    @Override
    public boolean equals(final Object other) {
        return other != null && other instanceof ZenType && (Objects.equals(this.getName(), ((ZenType)other).getName()) || Objects.equals(this.toJavaClass(), ((ZenType)other).toJavaClass()));
    }
    
    @Override
    public List<DumpZenType> asDumpedObject() {
        return Collections.singletonList(new DumpZenType(this.toJavaClass(), this.getName()));
    }
    
    public String getNameForInterfaceSignature() {
        return this.getName().replace('.', '_').replace(']', '_').replace('[', '_').replaceAll("\\?", "Object");
    }
    
    static {
        ANY = ZenTypeAny.INSTANCE;
        BOOL = new ZenTypeBool();
        BOOLOBJECT = ZenTypeBoolObject.INSTANCE;
        BYTE = ZenTypeByte.INSTANCE;
        BYTEOBJECT = ZenTypeByteObject.INSTANCE;
        SHORT = ZenTypeShort.INSTANCE;
        SHORTOBJECT = ZenTypeShortObject.INSTANCE;
        INT = ZenTypeInt.INSTANCE;
        INTOBJECT = ZenTypeIntObject.INSTANCE;
        LONG = ZenTypeLong.INSTANCE;
        LONGOBJECT = ZenTypeLongObject.INSTANCE;
        FLOAT = ZenTypeFloat.INSTANCE;
        FLOATOBJECT = ZenTypeFloatObject.INSTANCE;
        DOUBLE = ZenTypeDouble.INSTANCE;
        DOUBLEOBJECT = ZenTypeDoubleObject.INSTANCE;
        STRING = ZenTypeString.INSTANCE;
        VOID = ZenTypeVoid.INSTANCE;
        NULL = ZenTypeNull.INSTANCE;
        INTRANGE = ZenTypeIntRange.INSTANCE;
        ANYARRAY = new ZenTypeArrayBasic(ZenType.ANY);
        ANYMAP = new ZenTypeAssociative(ZenType.ANY, ZenType.ANY);
        BOOL_VALUEOF = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Boolean.class, "valueOf", Boolean.TYPE);
        BYTE_VALUEOF = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Byte.class, "valueOf", Byte.TYPE);
        SHORT_VALUEOF = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Short.class, "valueOf", Short.TYPE);
        INT_VALUEOF = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Integer.class, "valueOf", Integer.TYPE);
        LONG_VALUEOF = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Long.class, "valueOf", Long.TYPE);
        FLOAT_VALUEOF = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Float.class, "valueOf", Float.TYPE);
        DOUBLE_VALUEOF = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Double.class, "valueOf", Double.TYPE);
        BOOL_VALUE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Boolean.class, "booleanValue", new Class[0]);
        BYTE_VALUE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Number.class, "byteValue", new Class[0]);
        SHORT_VALUE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Number.class, "shortValue", new Class[0]);
        INT_VALUE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Number.class, "intValue", new Class[0]);
        LONG_VALUE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Number.class, "longValue", new Class[0]);
        FLOAT_VALUE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Number.class, "floatValue", new Class[0]);
        DOUBLE_VALUE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Number.class, "doubleValue", new Class[0]);
        BOOL_TOSTRING_STATIC = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Boolean.class, "toString", Boolean.TYPE);
        BYTE_TOSTRING_STATIC = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Byte.class, "toString", Byte.TYPE);
        SHORT_TOSTRING_STATIC = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Short.class, "toString", Short.TYPE);
        INT_TOSTRING_STATIC = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Integer.class, "toString", Integer.TYPE);
        LONG_TOSTRING_STATIC = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Long.class, "toString", Long.TYPE);
        FLOAT_TOSTRING_STATIC = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Float.class, "toString", Float.TYPE);
        DOUBLE_TOSTRING_STATIC = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Double.class, "toString", Double.TYPE);
        BOOL_TOSTRING = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Boolean.class, "toString", new Class[0]);
        BYTE_TOSTRING = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Byte.class, "toString", new Class[0]);
        SHORT_TOSTRING = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Short.class, "toString", new Class[0]);
        INT_TOSTRING = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Integer.class, "toString", new Class[0]);
        LONG_TOSTRING = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Long.class, "toString", new Class[0]);
        FLOAT_TOSTRING = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Float.class, "toString", new Class[0]);
        DOUBLE_TOSTRING = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Double.class, "toString", new Class[0]);
        PARSE_BOOL = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Boolean.class, "parseBoolean", String.class);
        PARSE_BYTE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Byte.class, "parseByte", String.class);
        PARSE_SHORT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Short.class, "parseShort", String.class);
        PARSE_INT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Integer.class, "parseInt", String.class);
        PARSE_LONG = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Long.class, "parseLong", String.class);
        PARSE_FLOAT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Float.class, "parseFloat", String.class);
        PARSE_DOUBLE = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Double.class, "parseDouble", String.class);
        PARSE_BOOL_OBJECT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Boolean.class, "valueOf", String.class);
        PARSE_BYTE_OBJECT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Byte.class, "valueOf", String.class);
        PARSE_SHORT_OBJECT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Short.class, "valueOf", String.class);
        PARSE_INT_OBJECT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Integer.class, "valueOf", String.class);
        PARSE_LONG_OBJECT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Long.class, "valueOf", String.class);
        PARSE_FLOAT_OBJECT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Float.class, "valueOf", String.class);
        PARSE_DOUBLE_OBJECT = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Double.class, "valueOf", String.class);
        STRING_COMPARETO = JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, String.class, "compareTo", String.class);
    }
}
