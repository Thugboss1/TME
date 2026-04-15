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
import stanhebben.zenscript.expression.ExpressionFloat;
import stanhebben.zenscript.util.IAnyDefinition;
import stanhebben.zenscript.util.AnyClassWriter;
import stanhebben.zenscript.expression.ExpressionArithmeticCompare;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionArithmeticBinary;
import stanhebben.zenscript.expression.ExpressionArithmeticUnary;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import org.objectweb.asm.Type;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.type.casting.CastingRuleD2F;
import stanhebben.zenscript.type.casting.CastingRuleD2L;
import stanhebben.zenscript.type.casting.CastingRuleI2S;
import stanhebben.zenscript.type.casting.CastingRuleStaticMethod;
import stanhebben.zenscript.type.casting.CastingRuleI2B;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingRuleD2I;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class ZenTypeDouble extends ZenType
{
    public static final ZenTypeDouble INSTANCE;
    private static final String ANY_NAME = "any/AnyDouble";
    private static final String ANY_NAME_2 = "any.AnyDouble";
    
    private ZenTypeDouble() {
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeDouble.BYTE, new CastingRuleI2B(new CastingRuleD2I(null)));
        rules.registerCastingRule(ZenTypeDouble.BYTEOBJECT, new CastingRuleStaticMethod(ZenTypeDouble.BYTE_VALUEOF, new CastingRuleI2B(new CastingRuleD2I(null))));
        rules.registerCastingRule(ZenTypeDouble.SHORT, new CastingRuleI2S(new CastingRuleD2I(null)));
        rules.registerCastingRule(ZenTypeDouble.SHORTOBJECT, new CastingRuleStaticMethod(ZenTypeDouble.SHORT_VALUEOF, new CastingRuleI2S(new CastingRuleD2I(null))));
        rules.registerCastingRule(ZenTypeDouble.INT, new CastingRuleD2I(null));
        rules.registerCastingRule(ZenTypeDouble.INTOBJECT, new CastingRuleStaticMethod(ZenTypeDouble.INT_VALUEOF, new CastingRuleD2I(null)));
        rules.registerCastingRule(ZenTypeDouble.LONG, new CastingRuleD2L(null));
        rules.registerCastingRule(ZenTypeDouble.LONGOBJECT, new CastingRuleStaticMethod(ZenTypeDouble.LONG_VALUEOF, new CastingRuleD2L(null)));
        rules.registerCastingRule(ZenTypeDouble.FLOAT, new CastingRuleD2F(null));
        rules.registerCastingRule(ZenTypeDouble.FLOATOBJECT, new CastingRuleStaticMethod(ZenTypeDouble.FLOAT_VALUEOF, new CastingRuleD2F(null)));
        rules.registerCastingRule(ZenTypeDouble.DOUBLEOBJECT, new CastingRuleStaticMethod(ZenTypeDouble.DOUBLE_VALUEOF));
        rules.registerCastingRule(ZenTypeDouble.STRING, new CastingRuleStaticMethod(ZenTypeDouble.DOUBLE_TOSTRING_STATIC));
        rules.registerCastingRule(ZenTypeDouble.ANY, new CastingRuleStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeDouble.ANY, ZenTypeDouble.DOUBLE)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Type toASMType() {
        return Type.DOUBLE_TYPE;
    }
    
    @Override
    public Class toJavaClass() {
        return Double.TYPE;
    }
    
    @Override
    public int getNumberType() {
        return 6;
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        final IPartialExpression result = this.memberExpansion(position, environment, value.eval(environment), name);
        if (result == null) {
            environment.error(position, "double value has no members");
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
        return "D";
    }
    
    @Override
    public boolean isPointer() {
        return false;
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        return new ExpressionArithmeticUnary(position, operator, value);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        if (operator == OperatorType.CAT) {
            return ZenTypeDouble.STRING.binary(position, environment, left.cast(position, environment, ZenTypeDouble.STRING), right.cast(position, environment, ZenTypeDouble.STRING), OperatorType.CAT);
        }
        return new ExpressionArithmeticBinary(position, operator, left, right.cast(position, environment, this));
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        environment.error(position, "double doesn't support this operation");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return new ExpressionArithmeticCompare(position, type, left, right.cast(position, environment, this));
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "cannot call a double value");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public String getName() {
        return "double";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        if (!environment.containsClass("any.AnyDouble")) {
            environment.putClass("any.AnyDouble", new byte[0]);
            environment.putClass("any.AnyDouble", AnyClassWriter.construct(new AnyDefinitionDouble(environment), "any/AnyDouble", Type.DOUBLE_TYPE));
        }
        return "any/AnyDouble";
    }
    
    @Override
    public boolean isLarge() {
        return true;
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionFloat(position, 0.0, ZenTypeDouble.DOUBLE);
    }
    
    static {
        INSTANCE = new ZenTypeDouble();
    }
    
    private class AnyDefinitionDouble implements IAnyDefinition
    {
        private final IEnvironmentGlobal environment;
        
        public AnyDefinitionDouble(final IEnvironmentGlobal environment) {
            this.environment = environment;
        }
        
        @Override
        public void defineMembers(final ClassVisitor output) {
            output.visitField(2, "value", "D", (String)null, (Object)null);
            final MethodOutput valueOf = new MethodOutput(output, 9, "valueOf", "(D)" + ZenTypeUtil.signature(IAny.class), null, null);
            valueOf.start();
            valueOf.newObject("any/AnyDouble");
            valueOf.dup();
            valueOf.load(Type.DOUBLE_TYPE, 0);
            valueOf.construct("any/AnyDouble", "D");
            valueOf.returnObject();
            valueOf.end();
            final MethodOutput constructor = new MethodOutput(output, 1, "<init>", "(D)V", null, null);
            constructor.start();
            constructor.loadObject(0);
            constructor.invokeSpecial(ZenTypeUtil.internal(Object.class), "<init>", "()V");
            constructor.loadObject(0);
            constructor.load(Type.DOUBLE_TYPE, 1);
            constructor.putField("any/AnyDouble", "value", "D");
            constructor.returnType(Type.VOID_TYPE);
            constructor.end();
        }
        
        @Override
        public void defineStaticCanCastImplicit(final MethodOutput output) {
            final Label lblCan = new Label();
            output.constant(Type.BYTE_TYPE);
            output.loadObject(0);
            output.ifACmpEq(lblCan);
            output.constant(Type.SHORT_TYPE);
            output.loadObject(0);
            output.ifACmpEq(lblCan);
            output.constant(Type.INT_TYPE);
            output.loadObject(0);
            output.ifACmpEq(lblCan);
            output.constant(Type.LONG_TYPE);
            output.loadObject(0);
            output.ifACmpEq(lblCan);
            output.constant(Type.FLOAT_TYPE);
            output.loadObject(0);
            output.ifACmpEq(lblCan);
            output.constant(Type.DOUBLE_TYPE);
            output.loadObject(0);
            output.ifACmpEq(lblCan);
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeDouble.this.getName());
            if (expansion != null) {
                expansion.compileAnyCanCastImplicit(ZenType.FLOAT, output, this.environment, 0);
            }
            output.iConst0();
            output.returnInt();
            output.label(lblCan);
            output.iConst1();
            output.returnInt();
        }
        
        @Override
        public void defineStaticAs(final MethodOutput output) {
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeDouble.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.DOUBLE, output, this.environment, 0, 1);
            }
            AnyClassWriter.throwCastException(output, "double", 1);
        }
        
        @Override
        public void defineNot(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "not");
        }
        
        @Override
        public void defineNeg(final MethodOutput output) {
            output.newObject("any/AnyDouble");
            output.dup();
            this.getValue(output);
            output.dNeg();
            output.invokeSpecial("any/AnyDouble", "<init>", "(D)V");
            output.returnObject();
        }
        
        @Override
        public void defineAdd(final MethodOutput output) {
            output.newObject("any/AnyDouble");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASDOUBLE.invokeVirtual(output);
            output.dAdd();
            output.invokeSpecial("any/AnyDouble", "<init>", "(D)V");
            output.returnObject();
        }
        
        @Override
        public void defineSub(final MethodOutput output) {
            output.newObject("any/AnyDouble");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASDOUBLE.invokeVirtual(output);
            output.dSub();
            output.invokeSpecial("any/AnyDouble", "<init>", "(D)V");
            output.returnObject();
        }
        
        @Override
        public void defineCat(final MethodOutput output) {
            output.newObject(StringBuilder.class);
            output.dup();
            output.invokeSpecial(ZenTypeUtil.internal(StringBuilder.class), "<init>", "()V");
            this.getValue(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, Double.TYPE);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASSTRING.invokeVirtual(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, String.class);
            output.invokeVirtual(StringBuilder.class, "toString", String.class, new Class[0]);
            output.invokeStatic(ZenType.STRING.getAnyClassName(this.environment), "valueOf", "(Ljava/lang/String;)" + ZenTypeUtil.signature(IAny.class));
            output.returnObject();
        }
        
        @Override
        public void defineMul(final MethodOutput output) {
            output.newObject("any/AnyDouble");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASDOUBLE.invokeVirtual(output);
            output.dMul();
            output.invokeSpecial("any/AnyDouble", "<init>", "(D)V");
            output.returnObject();
        }
        
        @Override
        public void defineDiv(final MethodOutput output) {
            output.newObject("any/AnyDouble");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASDOUBLE.invokeVirtual(output);
            output.dDiv();
            output.invokeSpecial("any/AnyDouble", "<init>", "(D)V");
            output.returnObject();
        }
        
        @Override
        public void defineMod(final MethodOutput output) {
            output.newObject("any/AnyDouble");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASDOUBLE.invokeVirtual(output);
            output.dRem();
            output.invokeSpecial("any/AnyDouble", "<init>", "(D)V");
            output.returnObject();
        }
        
        @Override
        public void defineAnd(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "and");
        }
        
        @Override
        public void defineOr(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "or");
        }
        
        @Override
        public void defineXor(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "xor");
        }
        
        @Override
        public void defineRange(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "range");
        }
        
        @Override
        public void defineCompareTo(final MethodOutput output) {
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASDOUBLE.invokeVirtual(output);
            output.invokeStatic(Float.class, "compare", Integer.TYPE, Double.TYPE, Double.TYPE);
            output.returnInt();
        }
        
        @Override
        public void defineContains(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "in");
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
            AnyClassWriter.throwUnsupportedException(output, "double", "get []");
        }
        
        @Override
        public void defineIndexSet(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "set []");
        }
        
        @Override
        public void defineCall(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "call");
        }
        
        @Override
        public void defineAsBool(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "any/AnyDouble", "bool");
        }
        
        @Override
        public void defineAsByte(final MethodOutput output) {
            this.getValue(output);
            output.d2i();
            output.i2b();
            output.returnType(Type.BYTE_TYPE);
        }
        
        @Override
        public void defineAsShort(final MethodOutput output) {
            this.getValue(output);
            output.d2i();
            output.i2s();
            output.returnType(Type.SHORT_TYPE);
        }
        
        @Override
        public void defineAsInt(final MethodOutput output) {
            this.getValue(output);
            output.d2i();
            output.returnType(Type.INT_TYPE);
        }
        
        @Override
        public void defineAsLong(final MethodOutput output) {
            this.getValue(output);
            output.d2l();
            output.returnType(Type.LONG_TYPE);
        }
        
        @Override
        public void defineAsFloat(final MethodOutput output) {
            this.getValue(output);
            output.d2f();
            output.returnType(Type.FLOAT_TYPE);
        }
        
        @Override
        public void defineAsDouble(final MethodOutput output) {
            this.getValue(output);
            output.returnType(Type.DOUBLE_TYPE);
        }
        
        @Override
        public void defineAsString(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Double.class, "toString", String.class, Double.TYPE);
            output.returnObject();
        }
        
        @Override
        public void defineAs(final MethodOutput output) {
            final int localValue = output.local(Type.DOUBLE_TYPE);
            this.getValue(output);
            output.store(Type.DOUBLE_TYPE, localValue);
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeDouble.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.DOUBLE, output, this.environment, localValue, 1);
            }
            AnyClassWriter.throwCastException(output, "double", 1);
        }
        
        @Override
        public void defineIs(final MethodOutput output) {
            final Label lblEq = new Label();
            output.loadObject(1);
            output.constant(Type.DOUBLE_TYPE);
            output.ifACmpEq(lblEq);
            output.iConst0();
            output.returnInt();
            output.label(lblEq);
            output.iConst1();
            output.returnInt();
        }
        
        @Override
        public void defineGetNumberType(final MethodOutput output) {
            output.constant(6);
            output.returnInt();
        }
        
        @Override
        public void defineIteratorSingle(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "iterator");
        }
        
        @Override
        public void defineIteratorMulti(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "double", "iterator");
        }
        
        private void getValue(final MethodOutput output) {
            output.loadObject(0);
            output.getField("any/AnyDouble", "value", "D");
        }
        
        @Override
        public void defineEquals(final MethodOutput output) {
            final Label lblNope = new Label();
            output.loadObject(1);
            output.instanceOf("stanhebben/zenscript/value/IAny");
            output.ifEQ(lblNope);
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASDOUBLE.invokeVirtual(output);
            output.dCmp();
            output.ifNE(lblNope);
            output.iConst1();
            output.returnInt();
            output.label(lblNope);
            output.iConst0();
            output.returnInt();
        }
        
        @Override
        public void defineHashCode(final MethodOutput output) {
            final int bits = output.local(Type.LONG_TYPE);
            output.invokeStatic(Double.class, "doubleToLongBits", Double.TYPE, Long.TYPE);
            output.store(Type.LONG_TYPE, bits);
            output.load(Type.LONG_TYPE, bits);
            output.l2i();
            output.load(Type.LONG_TYPE, bits);
            output.constant(32);
            output.lShr();
            output.l2i();
            output.iXor();
            output.returnInt();
        }
    }
}
