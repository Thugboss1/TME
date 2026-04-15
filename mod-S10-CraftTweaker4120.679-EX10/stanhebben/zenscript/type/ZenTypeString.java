// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.TypeExpansion;
import org.objectweb.asm.Label;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.value.IAny;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.expression.ExpressionNull;
import stanhebben.zenscript.util.IAnyDefinition;
import stanhebben.zenscript.util.AnyClassWriter;
import stanhebben.zenscript.expression.ExpressionCompareGeneric;
import stanhebben.zenscript.expression.ExpressionCallVirtual;
import stanhebben.zenscript.annotations.CompareType;
import java.util.List;
import stanhebben.zenscript.expression.ExpressionStringContains;
import stanhebben.zenscript.expression.ExpressionStringIndex;
import java.util.ArrayList;
import stanhebben.zenscript.expression.ExpressionStringConcat;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.compiler.ITypeRegistry;
import stanhebben.zenscript.expression.ExpressionStringMethod;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.type.casting.CastingRuleNullableStaticMethod;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingRuleStaticMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import org.objectweb.asm.Type;

public class ZenTypeString extends ZenType
{
    public static final ZenTypeString INSTANCE;
    private static final String ANY_NAME = "any/AnyString";
    private static final String ANY_NAME_2 = "any.AnyString";
    private final Type type;
    
    private ZenTypeString() {
        this.type = Type.getType((Class)String.class);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeString.BOOL, new CastingRuleStaticMethod(ZenTypeString.PARSE_BOOL));
        rules.registerCastingRule(ZenTypeString.BOOLOBJECT, new CastingRuleNullableStaticMethod(ZenTypeString.PARSE_BOOL_OBJECT));
        rules.registerCastingRule(ZenTypeString.BYTE, new CastingRuleStaticMethod(ZenTypeString.PARSE_BYTE));
        rules.registerCastingRule(ZenTypeString.BYTEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeString.PARSE_BYTE_OBJECT));
        rules.registerCastingRule(ZenTypeString.SHORT, new CastingRuleStaticMethod(ZenTypeString.PARSE_SHORT));
        rules.registerCastingRule(ZenTypeString.SHORTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeString.PARSE_SHORT_OBJECT));
        rules.registerCastingRule(ZenTypeString.INT, new CastingRuleStaticMethod(ZenTypeString.PARSE_INT));
        rules.registerCastingRule(ZenTypeString.INTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeString.PARSE_INT_OBJECT));
        rules.registerCastingRule(ZenTypeString.LONG, new CastingRuleStaticMethod(ZenTypeString.PARSE_LONG));
        rules.registerCastingRule(ZenTypeString.LONGOBJECT, new CastingRuleNullableStaticMethod(ZenTypeString.PARSE_LONG_OBJECT));
        rules.registerCastingRule(ZenTypeString.FLOAT, new CastingRuleStaticMethod(ZenTypeString.PARSE_FLOAT));
        rules.registerCastingRule(ZenTypeString.FLOATOBJECT, new CastingRuleNullableStaticMethod(ZenTypeString.PARSE_FLOAT_OBJECT));
        rules.registerCastingRule(ZenTypeString.DOUBLE, new CastingRuleStaticMethod(ZenTypeString.PARSE_DOUBLE));
        rules.registerCastingRule(ZenTypeString.DOUBLEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeString.PARSE_DOUBLE_OBJECT));
        rules.registerCastingRule(ZenTypeString.ANY, new CastingRuleNullableStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeString.ANY, ZenTypeString.STRING)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Type toASMType() {
        return this.type;
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        if (ExpressionStringMethod.hasMethod(name, environment.getEnvironment().getTypeRegistry())) {
            return new ExpressionStringMethod(position, value.eval(environment), name);
        }
        final IPartialExpression result = this.memberExpansion(position, environment, value.eval(environment), name);
        if (result == null) {
            environment.error(position, "string value has no such member: " + name);
            return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
        }
        return result;
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return null;
    }
    
    @Override
    public String getSignature() {
        return "Ljava/lang/String;";
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        final Expression result = this.unaryExpansion(position, environment, value, operator);
        if (result == null) {
            environment.error(position, "operator not supported on a string");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        if (operator == OperatorType.CAT || operator == OperatorType.ADD) {
            if (left instanceof ExpressionStringConcat) {
                ((ExpressionStringConcat)left).add(right.cast(position, environment, this));
                return left;
            }
            if (right.getType().canCastImplicit(ZenTypeString.STRING, environment)) {
                final List<Expression> values = new ArrayList<Expression>();
                values.add(left);
                values.add(right.cast(position, environment, this));
                return new ExpressionStringConcat(position, values);
            }
            final Expression expanded = this.binaryExpansion(position, environment, left, right, operator);
            if (expanded == null) {
                environment.error(position, "cannot add " + right.getType().getName() + " to a string");
                return new ExpressionInvalid(position, this);
            }
            return expanded;
        }
        else {
            if (operator == OperatorType.INDEXGET) {
                return new ExpressionStringIndex(position, left, right.cast(position, environment, ZenTypeString.INT));
            }
            if (operator == OperatorType.CONTAINS) {
                return new ExpressionStringContains(position, left, right.cast(position, environment, ZenTypeString.STRING));
            }
            final Expression result = this.binaryExpansion(position, environment, left, right, operator);
            if (result == null) {
                environment.error(position, "operator not supported on strings");
                return new ExpressionInvalid(position, this);
            }
            return result;
        }
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        final Expression result = this.trinaryExpansion(position, environment, first, second, third, operator);
        if (result == null) {
            environment.error(position, "operator not supported on strings");
            return new ExpressionInvalid(position, this);
        }
        return result;
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        if (right.getType().canCastImplicit(ZenTypeString.STRING, environment)) {
            return new ExpressionCompareGeneric(position, new ExpressionCallVirtual(position, environment, ZenTypeString.STRING_COMPARETO, left, new Expression[] { right.cast(position, environment, ZenTypeString.STRING) }), type);
        }
        final Expression result = this.binaryExpansion(position, environment, left, right, OperatorType.COMPARE);
        if (result == null) {
            environment.error(position, "cannot compare strings");
            return new ExpressionInvalid(position, ZenTypeString.BOOL);
        }
        return new ExpressionCompareGeneric(position, result, type);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "Cannot call a string value");
        return new ExpressionInvalid(position, ZenTypeString.INSTANCE);
    }
    
    @Override
    public Class toJavaClass() {
        return String.class;
    }
    
    @Override
    public String getName() {
        return "string";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        if (!environment.containsClass("any.AnyString")) {
            environment.putClass("any.AnyString", new byte[0]);
            environment.putClass("any.AnyString", AnyClassWriter.construct(new AnyDefinitionString(environment), "any/AnyString", this.type));
        }
        return "any/AnyString";
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeString();
    }
    
    private class AnyDefinitionString implements IAnyDefinition
    {
        private final IEnvironmentGlobal environment;
        
        private AnyDefinitionString(final IEnvironmentGlobal environment) {
            this.environment = environment;
        }
        
        @Override
        public void defineMembers(final ClassVisitor output) {
            output.visitField(2, "value", "Ljava/lang/String;", (String)null, (Object)null);
            final MethodOutput valueOf = new MethodOutput(output, 9, "valueOf", "(Ljava/lang/String;)" + ZenTypeUtil.signature(IAny.class), null, null);
            valueOf.start();
            valueOf.newObject("any/AnyString");
            valueOf.dup();
            valueOf.loadObject(0);
            valueOf.construct("any/AnyString", "Ljava/lang/String;");
            valueOf.returnObject();
            valueOf.end();
            final MethodOutput constructor = new MethodOutput(output, 1, "<init>", "(Ljava/lang/String;)V", null, null);
            constructor.start();
            constructor.loadObject(0);
            constructor.invokeSpecial(ZenTypeUtil.internal(Object.class), "<init>", "()V");
            constructor.loadObject(0);
            constructor.load(ZenTypeString.this.type, 1);
            constructor.putField("any/AnyString", "value", "Ljava/lang/String;");
            constructor.returnType(Type.VOID_TYPE);
            constructor.end();
        }
        
        @Override
        public void defineStaticCanCastImplicit(final MethodOutput output) {
            final Label lblOthers = new Label();
            output.constant(ZenTypeString.this.type);
            output.loadObject(0);
            output.ifACmpNe(lblOthers);
            output.iConst1();
            output.returnInt();
            output.label(lblOthers);
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeString.this.getName());
            if (expansion != null) {
                expansion.compileAnyCanCastImplicit(ZenType.STRING, output, this.environment, 0);
            }
            output.iConst0();
            output.returnInt();
        }
        
        @Override
        public void defineStaticAs(final MethodOutput output) {
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeString.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.STRING, output, this.environment, 0, 1);
            }
            AnyClassWriter.throwCastException(output, "string", 1);
        }
        
        @Override
        public void defineNot(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "not");
        }
        
        @Override
        public void defineNeg(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "negate");
        }
        
        @Override
        public void defineAdd(final MethodOutput output) {
            this.defineCat(output);
        }
        
        @Override
        public void defineSub(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "-");
        }
        
        @Override
        public void defineCat(final MethodOutput output) {
            output.newObject(StringBuilder.class);
            output.dup();
            output.invokeSpecial(ZenTypeUtil.internal(StringBuilder.class), "<init>", "()V");
            this.getValue(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, String.class);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASSTRING.invokeVirtual(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, String.class);
            output.invokeVirtual(StringBuilder.class, "toString", String.class, new Class[0]);
            output.invokeStatic("any/AnyString", "valueOf", "(Ljava/lang/String;)" + ZenTypeUtil.signature(IAny.class));
            output.returnObject();
        }
        
        @Override
        public void defineMul(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "*");
        }
        
        @Override
        public void defineDiv(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "/");
        }
        
        @Override
        public void defineMod(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "*");
        }
        
        @Override
        public void defineAnd(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "&");
        }
        
        @Override
        public void defineOr(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "|");
        }
        
        @Override
        public void defineXor(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "^");
        }
        
        @Override
        public void defineRange(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "..");
        }
        
        @Override
        public void defineCompareTo(final MethodOutput output) {
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASSTRING.invokeVirtual(output);
            output.invokeVirtual(String.class, "compareTo", Integer.TYPE, String.class);
            output.returnInt();
        }
        
        @Override
        public void defineContains(final MethodOutput output) {
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASSTRING.invokeVirtual(output);
            output.invokeVirtual(String.class, "contains", Boolean.TYPE, CharSequence.class);
            output.returnInt();
        }
        
        @Override
        public void defineMemberGet(final MethodOutput output) {
            output.aConstNull();
            output.returnObject();
        }
        
        @Override
        public void defineMemberSet(final MethodOutput output) {
            output.returnType(Type.VOID_TYPE);
        }
        
        @Override
        public void defineMemberCall(final MethodOutput output) {
            output.aConstNull();
            output.returnObject();
        }
        
        @Override
        public void defineIndexGet(final MethodOutput output) {
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.dup();
            output.iConst1();
            output.iAdd();
            output.invokeVirtual(String.class, "substring", String.class, Integer.TYPE, Integer.TYPE);
            output.invokeStatic("any/AnyString", "valueOf", "(Ljava/lang/String;)" + ZenTypeUtil.signature(IAny.class));
            output.returnObject();
        }
        
        @Override
        public void defineIndexSet(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "[]=");
        }
        
        @Override
        public void defineCall(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "call");
        }
        
        @Override
        public void defineAsBool(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Boolean.class, "parseBoolean", Boolean.TYPE, String.class);
            output.returnInt();
        }
        
        @Override
        public void defineAsByte(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Byte.class, "parseByte", Byte.TYPE, String.class);
            output.returnInt();
        }
        
        @Override
        public void defineAsShort(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Short.class, "parseShort", Short.TYPE, String.class);
            output.returnInt();
        }
        
        @Override
        public void defineAsInt(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Integer.class, "parseInt", Integer.TYPE, String.class);
            output.returnInt();
        }
        
        @Override
        public void defineAsLong(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Long.class, "parseLong", Long.TYPE, String.class);
            output.returnType(Type.LONG_TYPE);
        }
        
        @Override
        public void defineAsFloat(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Float.class, "parseFloat", Float.TYPE, String.class);
            output.returnType(Type.FLOAT_TYPE);
        }
        
        @Override
        public void defineAsDouble(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Double.class, "parseDouble", Double.TYPE, String.class);
            output.returnType(Type.DOUBLE_TYPE);
        }
        
        @Override
        public void defineAsString(final MethodOutput output) {
            this.getValue(output);
            output.returnObject();
        }
        
        @Override
        public void defineAs(final MethodOutput output) {
            final int localValue = output.local(ZenTypeString.this.type);
            this.getValue(output);
            output.store(ZenTypeString.this.type, localValue);
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeString.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.STRING, output, this.environment, localValue, 1);
            }
            AnyClassWriter.throwCastException(output, "string", 1);
        }
        
        @Override
        public void defineIs(final MethodOutput output) {
            final Label lblEq = new Label();
            output.loadObject(1);
            output.constant(ZenTypeString.this.type);
            output.ifACmpEq(lblEq);
            output.iConst0();
            output.returnInt();
            output.label(lblEq);
            output.iConst1();
            output.returnInt();
        }
        
        @Override
        public void defineGetNumberType(final MethodOutput output) {
            output.iConst0();
            output.returnInt();
        }
        
        @Override
        public void defineIteratorSingle(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "iterator");
        }
        
        @Override
        public void defineIteratorMulti(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "string", "iterator");
        }
        
        private void getValue(final MethodOutput output) {
            output.loadObject(0);
            output.getField("any/AnyString", "value", "Ljava/lang/String;");
        }
        
        @Override
        public void defineEquals(final MethodOutput output) {
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASSTRING.invokeVirtual(output);
            output.invokeVirtual(String.class, "equals", Boolean.TYPE, Object.class);
            output.returnInt();
        }
        
        @Override
        public void defineHashCode(final MethodOutput output) {
            this.getValue(output);
            output.invokeVirtual(String.class, "hashCode", Integer.TYPE, new Class[0]);
            output.returnInt();
        }
    }
}
