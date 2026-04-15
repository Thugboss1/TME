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
import stanhebben.zenscript.expression.ExpressionInt;
import stanhebben.zenscript.util.IAnyDefinition;
import stanhebben.zenscript.util.AnyClassWriter;
import stanhebben.zenscript.expression.ExpressionArithmeticCompare;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionArithmeticBinary;
import stanhebben.zenscript.expression.ExpressionIntegerRange;
import stanhebben.zenscript.expression.ExpressionArithmeticUnary;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import org.objectweb.asm.Type;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.type.casting.CastingRuleI2D;
import stanhebben.zenscript.type.casting.CastingRuleI2F;
import stanhebben.zenscript.type.casting.CastingRuleI2L;
import stanhebben.zenscript.type.casting.CastingRuleI2S;
import stanhebben.zenscript.type.casting.CastingRuleStaticMethod;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingRuleI2B;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class ZenTypeInt extends ZenType
{
    public static final ZenTypeInt INSTANCE;
    private static final String ANY_NAME = "any/AnyInt";
    private static final String ANY_NAME_2 = "any.AnyInt";
    
    private ZenTypeInt() {
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeInt.BYTE, new CastingRuleI2B(null));
        rules.registerCastingRule(ZenTypeInt.BYTEOBJECT, new CastingRuleStaticMethod(ZenTypeInt.BYTE_VALUEOF));
        rules.registerCastingRule(ZenTypeInt.SHORT, new CastingRuleI2S(null));
        rules.registerCastingRule(ZenTypeInt.SHORTOBJECT, new CastingRuleStaticMethod(ZenTypeInt.SHORT_VALUEOF));
        rules.registerCastingRule(ZenTypeInt.INTOBJECT, new CastingRuleStaticMethod(ZenTypeInt.INT_VALUEOF));
        rules.registerCastingRule(ZenTypeInt.LONG, new CastingRuleI2L(null));
        rules.registerCastingRule(ZenTypeInt.LONGOBJECT, new CastingRuleStaticMethod(ZenTypeInt.LONG_VALUEOF, new CastingRuleI2L(null)));
        rules.registerCastingRule(ZenTypeInt.FLOAT, new CastingRuleI2F(null));
        rules.registerCastingRule(ZenTypeInt.FLOATOBJECT, new CastingRuleStaticMethod(ZenTypeInt.FLOAT_VALUEOF, new CastingRuleI2F(null)));
        rules.registerCastingRule(ZenTypeInt.DOUBLE, new CastingRuleI2D(null));
        rules.registerCastingRule(ZenTypeInt.DOUBLEOBJECT, new CastingRuleStaticMethod(ZenTypeInt.DOUBLE_VALUEOF, new CastingRuleI2D(null)));
        rules.registerCastingRule(ZenTypeInt.STRING, new CastingRuleStaticMethod(ZenTypeInt.INT_TOSTRING_STATIC));
        rules.registerCastingRule(ZenTypeInt.ANY, new CastingRuleStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeInt.ANY, ZenTypeInt.INT)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Type toASMType() {
        return Type.INT_TYPE;
    }
    
    @Override
    public int getNumberType() {
        return 3;
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        final IPartialExpression result = this.memberExpansion(position, environment, value.eval(environment), name);
        if (result == null) {
            environment.error(position, "int value has no members");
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
        return "I";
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
            return ZenTypeInt.STRING.binary(position, environment, left.cast(position, environment, ZenTypeInt.STRING), right.cast(position, environment, ZenTypeInt.STRING), OperatorType.CAT);
        }
        if (operator == OperatorType.RANGE) {
            return new ExpressionIntegerRange(position, left, right.cast(position, environment, ZenTypeInt.INT));
        }
        return new ExpressionArithmeticBinary(position, operator, left, right.cast(position, environment, this));
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        environment.error(position, "int doesn't support this operation");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return new ExpressionArithmeticCompare(position, type, left, right.cast(position, environment, this));
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "cannot call integer values");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Class toJavaClass() {
        return Integer.TYPE;
    }
    
    @Override
    public String getName() {
        return "int";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        if (!environment.containsClass("any.AnyInt")) {
            environment.putClass("any.AnyInt", new byte[0]);
            environment.putClass("any.AnyInt", AnyClassWriter.construct(new AnyDefinitionInt(environment), "any/AnyInt", Type.INT_TYPE));
        }
        return "any/AnyInt";
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionInt(position, 0L, ZenTypeInt.INT);
    }
    
    static {
        INSTANCE = new ZenTypeInt();
    }
    
    private class AnyDefinitionInt implements IAnyDefinition
    {
        private final IEnvironmentGlobal environment;
        
        public AnyDefinitionInt(final IEnvironmentGlobal environment) {
            this.environment = environment;
        }
        
        @Override
        public void defineMembers(final ClassVisitor output) {
            output.visitField(2, "value", "I", (String)null, (Object)null);
            final MethodOutput valueOf = new MethodOutput(output, 9, "valueOf", "(I)" + ZenTypeUtil.signature(IAny.class), null, null);
            valueOf.start();
            valueOf.newObject("any/AnyInt");
            valueOf.dup();
            valueOf.load(Type.INT_TYPE, 0);
            valueOf.construct("any/AnyInt", "I");
            valueOf.returnObject();
            valueOf.end();
            final MethodOutput constructor = new MethodOutput(output, 1, "<init>", "(I)V", null, null);
            constructor.start();
            constructor.loadObject(0);
            constructor.invokeSpecial(ZenTypeUtil.internal(Object.class), "<init>", "()V");
            constructor.loadObject(0);
            constructor.load(Type.INT_TYPE, 1);
            constructor.putField("any/AnyInt", "value", "I");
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
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeInt.this.getName());
            if (expansion != null) {
                expansion.compileAnyCanCastImplicit(ZenType.INT, output, this.environment, 0);
            }
            output.iConst0();
            output.returnInt();
            output.label(lblCan);
            output.iConst1();
            output.returnInt();
        }
        
        @Override
        public void defineStaticAs(final MethodOutput output) {
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeInt.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.INT, output, this.environment, 0, 1);
            }
            AnyClassWriter.throwCastException(output, "int", 1);
        }
        
        @Override
        public void defineNot(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.iNot();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineNeg(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.iNeg();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineAdd(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.iAdd();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineSub(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.iSub();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineCat(final MethodOutput output) {
            output.newObject(StringBuilder.class);
            output.dup();
            output.invokeSpecial(ZenTypeUtil.internal(StringBuilder.class), "<init>", "()V");
            this.getValue(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, Integer.TYPE);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASSTRING.invokeVirtual(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, String.class);
            output.invokeVirtual(StringBuilder.class, "toString", String.class, new Class[0]);
            output.invokeStatic(ZenType.STRING.getAnyClassName(this.environment), "valueOf", "(Ljava/lang/String;)" + ZenTypeUtil.signature(IAny.class));
            output.returnObject();
        }
        
        @Override
        public void defineMul(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.iMul();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineDiv(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.iDiv();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineMod(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.iRem();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineAnd(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.iAnd();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineOr(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.iOr();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineXor(final MethodOutput output) {
            output.newObject("any/AnyInt");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.iXor();
            output.invokeSpecial("any/AnyInt", "<init>", "(I)V");
            output.returnObject();
        }
        
        @Override
        public void defineRange(final MethodOutput output) {
            output.aConstNull();
            output.returnObject();
        }
        
        @Override
        public void defineCompareTo(final MethodOutput output) {
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.iSub();
            output.returnInt();
        }
        
        @Override
        public void defineContains(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "int", "in");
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
            AnyClassWriter.throwUnsupportedException(output, "int", "get []");
        }
        
        @Override
        public void defineIndexSet(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "int", "set []");
        }
        
        @Override
        public void defineCall(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "int", "call");
        }
        
        @Override
        public void defineAsBool(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "any/AnyInt", "bool");
        }
        
        @Override
        public void defineAsByte(final MethodOutput output) {
            this.getValue(output);
            output.i2b();
            output.returnType(Type.BYTE_TYPE);
        }
        
        @Override
        public void defineAsShort(final MethodOutput output) {
            this.getValue(output);
            output.i2s();
            output.returnType(Type.SHORT_TYPE);
        }
        
        @Override
        public void defineAsInt(final MethodOutput output) {
            this.getValue(output);
            output.returnType(Type.INT_TYPE);
        }
        
        @Override
        public void defineAsLong(final MethodOutput output) {
            this.getValue(output);
            output.i2l();
            output.returnType(Type.LONG_TYPE);
        }
        
        @Override
        public void defineAsFloat(final MethodOutput output) {
            this.getValue(output);
            output.i2f();
            output.returnType(Type.FLOAT_TYPE);
        }
        
        @Override
        public void defineAsDouble(final MethodOutput output) {
            this.getValue(output);
            output.i2d();
            output.returnType(Type.DOUBLE_TYPE);
        }
        
        @Override
        public void defineAsString(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Integer.class, "toString", String.class, Integer.TYPE);
            output.returnObject();
        }
        
        @Override
        public void defineAs(final MethodOutput output) {
            final int localValue = output.local(Type.INT_TYPE);
            this.getValue(output);
            output.store(Type.INT_TYPE, localValue);
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeInt.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.INT, output, this.environment, localValue, 1);
            }
            AnyClassWriter.throwCastException(output, "int", 1);
        }
        
        @Override
        public void defineIs(final MethodOutput output) {
            final Label lblEq = new Label();
            output.loadObject(1);
            output.constant(Type.INT_TYPE);
            output.ifACmpEq(lblEq);
            output.iConst0();
            output.returnInt();
            output.label(lblEq);
            output.iConst1();
            output.returnInt();
        }
        
        @Override
        public void defineGetNumberType(final MethodOutput output) {
            output.constant(3);
            output.returnInt();
        }
        
        @Override
        public void defineIteratorSingle(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "int", "iterator");
        }
        
        @Override
        public void defineIteratorMulti(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "int", "iterator");
        }
        
        private void getValue(final MethodOutput output) {
            output.loadObject(0);
            output.getField("any/AnyInt", "value", "I");
        }
        
        @Override
        public void defineEquals(final MethodOutput output) {
            final Label lblNope = new Label();
            output.loadObject(1);
            output.instanceOf("stanhebben/zenscript/value/IAny");
            output.ifEQ(lblNope);
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASINT.invokeVirtual(output);
            output.ifICmpNE(lblNope);
            output.iConst1();
            output.returnInt();
            output.label(lblNope);
            output.iConst0();
            output.returnInt();
        }
        
        @Override
        public void defineHashCode(final MethodOutput output) {
            this.getValue(output);
            output.returnInt();
        }
    }
}
