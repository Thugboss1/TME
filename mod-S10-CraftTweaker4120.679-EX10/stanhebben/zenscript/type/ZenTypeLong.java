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
import stanhebben.zenscript.expression.ExpressionArithmeticUnary;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import org.objectweb.asm.Type;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.type.casting.CastingRuleL2D;
import stanhebben.zenscript.type.casting.CastingRuleL2F;
import stanhebben.zenscript.type.casting.CastingRuleI2S;
import stanhebben.zenscript.type.casting.CastingRuleStaticMethod;
import stanhebben.zenscript.type.casting.CastingRuleI2B;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingRuleL2I;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class ZenTypeLong extends ZenType
{
    public static final ZenTypeLong INSTANCE;
    private static final String ANY_NAME = "any/AnyLong";
    private static final String ANY_NAME_2 = "any.AnyLong";
    
    private ZenTypeLong() {
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeLong.BYTE, new CastingRuleI2B(new CastingRuleL2I(null)));
        rules.registerCastingRule(ZenTypeLong.BYTEOBJECT, new CastingRuleStaticMethod(ZenTypeLong.BYTE_VALUEOF, new CastingRuleI2B(new CastingRuleL2I(null))));
        rules.registerCastingRule(ZenTypeLong.SHORT, new CastingRuleI2S(new CastingRuleL2I(null)));
        rules.registerCastingRule(ZenTypeLong.SHORTOBJECT, new CastingRuleStaticMethod(ZenTypeLong.SHORT_VALUEOF, new CastingRuleI2S(new CastingRuleL2I(null))));
        rules.registerCastingRule(ZenTypeLong.INT, new CastingRuleL2I(null));
        rules.registerCastingRule(ZenTypeLong.INTOBJECT, new CastingRuleStaticMethod(ZenTypeLong.INT_VALUEOF, new CastingRuleL2I(null)));
        rules.registerCastingRule(ZenTypeLong.LONGOBJECT, new CastingRuleStaticMethod(ZenTypeLong.LONG_VALUEOF));
        rules.registerCastingRule(ZenTypeLong.FLOAT, new CastingRuleL2F(null));
        rules.registerCastingRule(ZenTypeLong.FLOATOBJECT, new CastingRuleStaticMethod(ZenTypeLong.FLOAT_VALUEOF, new CastingRuleL2F(null)));
        rules.registerCastingRule(ZenTypeLong.DOUBLE, new CastingRuleL2D(null));
        rules.registerCastingRule(ZenTypeLong.DOUBLEOBJECT, new CastingRuleStaticMethod(ZenTypeLong.DOUBLE_VALUEOF, new CastingRuleL2D(null)));
        rules.registerCastingRule(ZenTypeLong.STRING, new CastingRuleStaticMethod(ZenTypeLong.LONG_TOSTRING_STATIC));
        rules.registerCastingRule(ZenTypeLong.ANY, new CastingRuleStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeLong.ANY, ZenTypeLong.LONG)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Type toASMType() {
        return Type.LONG_TYPE;
    }
    
    @Override
    public int getNumberType() {
        return 4;
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        final IPartialExpression result = this.memberExpansion(position, environment, value.eval(environment), name);
        if (result == null) {
            environment.error(position, "long value has no members");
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
        return "J";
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
            return ZenTypeLong.STRING.binary(position, environment, left.cast(position, environment, ZenTypeLong.STRING), right.cast(position, environment, ZenTypeLong.STRING), OperatorType.CAT);
        }
        return new ExpressionArithmeticBinary(position, operator, left, right.cast(position, environment, this));
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        environment.error(position, "long doesn't support this operation");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return new ExpressionArithmeticCompare(position, type, left, right.cast(position, environment, this));
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "cannot call a long value");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Class toJavaClass() {
        return Long.TYPE;
    }
    
    @Override
    public String getName() {
        return "long";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        if (!environment.containsClass("any.AnyLong")) {
            environment.putClass("any.AnyLong", new byte[0]);
            environment.putClass("any.AnyLong", AnyClassWriter.construct(new AnyDefinitionLong(environment), "any/AnyLong", Type.LONG_TYPE));
        }
        return "any/AnyLong";
    }
    
    @Override
    public boolean isLarge() {
        return true;
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionInt(position, 0L, ZenTypeLong.LONG);
    }
    
    static {
        INSTANCE = new ZenTypeLong();
    }
    
    private class AnyDefinitionLong implements IAnyDefinition
    {
        private final IEnvironmentGlobal environment;
        
        public AnyDefinitionLong(final IEnvironmentGlobal environment) {
            this.environment = environment;
        }
        
        @Override
        public void defineMembers(final ClassVisitor output) {
            output.visitField(2, "value", "J", (String)null, (Object)null);
            final MethodOutput valueOf = new MethodOutput(output, 9, "valueOf", "(J)" + ZenTypeUtil.signature(IAny.class), null, null);
            valueOf.start();
            valueOf.newObject("any/AnyLong");
            valueOf.dup();
            valueOf.load(Type.LONG_TYPE, 0);
            valueOf.construct("any/AnyLong", "J");
            valueOf.returnObject();
            valueOf.end();
            final MethodOutput constructor = new MethodOutput(output, 1, "<init>", "(J)V", null, null);
            constructor.start();
            constructor.loadObject(0);
            constructor.invokeSpecial(ZenTypeUtil.internal(Object.class), "<init>", "()V");
            constructor.loadObject(0);
            constructor.load(Type.LONG_TYPE, 1);
            constructor.putField("any/AnyLong", "value", "J");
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
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeLong.this.getName());
            if (expansion != null) {
                expansion.compileAnyCanCastImplicit(ZenType.LONG, output, this.environment, 0);
            }
            output.iConst0();
            output.returnInt();
            output.label(lblCan);
            output.iConst1();
            output.returnInt();
        }
        
        @Override
        public void defineStaticAs(final MethodOutput output) {
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeLong.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.LONG, output, this.environment, 0, 1);
            }
            AnyClassWriter.throwCastException(output, "long", 1);
        }
        
        @Override
        public void defineNot(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.lNot();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
            output.returnObject();
        }
        
        @Override
        public void defineNeg(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.lNeg();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
            output.returnObject();
        }
        
        @Override
        public void defineAdd(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.lAdd();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
            output.returnObject();
        }
        
        @Override
        public void defineSub(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.lSub();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
            output.returnObject();
        }
        
        @Override
        public void defineCat(final MethodOutput output) {
            output.newObject(StringBuilder.class);
            output.dup();
            output.invokeSpecial(ZenTypeUtil.internal(StringBuilder.class), "<init>", "()V");
            this.getValue(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, Long.TYPE);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASSTRING.invokeVirtual(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, String.class);
            output.invokeVirtual(StringBuilder.class, "toString", String.class, new Class[0]);
            output.invokeStatic(ZenType.STRING.getAnyClassName(this.environment), "valueOf", "(Ljava/lang/String;)" + ZenTypeUtil.signature(IAny.class));
            output.returnObject();
        }
        
        @Override
        public void defineMul(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.lMul();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
            output.returnObject();
        }
        
        @Override
        public void defineDiv(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.lDiv();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
            output.returnObject();
        }
        
        @Override
        public void defineMod(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.lRem();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
            output.returnObject();
        }
        
        @Override
        public void defineAnd(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.lAnd();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
            output.returnObject();
        }
        
        @Override
        public void defineOr(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.lOr();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
            output.returnObject();
        }
        
        @Override
        public void defineXor(final MethodOutput output) {
            output.newObject("any/AnyLong");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.lXor();
            output.invokeSpecial("any/AnyLong", "<init>", "(J)V");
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
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.invokeStatic(Long.class, "compare", Integer.TYPE, Long.TYPE, Long.TYPE);
            output.returnInt();
        }
        
        @Override
        public void defineContains(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "long", "in");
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
            AnyClassWriter.throwUnsupportedException(output, "long", "get []");
        }
        
        @Override
        public void defineIndexSet(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "long", "set []");
        }
        
        @Override
        public void defineCall(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "long", "call");
        }
        
        @Override
        public void defineAsBool(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "any/AnyLong", "bool");
        }
        
        @Override
        public void defineAsByte(final MethodOutput output) {
            this.getValue(output);
            output.l2i();
            output.i2b();
            output.returnType(Type.BYTE_TYPE);
        }
        
        @Override
        public void defineAsShort(final MethodOutput output) {
            this.getValue(output);
            output.l2i();
            output.i2s();
            output.returnType(Type.SHORT_TYPE);
        }
        
        @Override
        public void defineAsInt(final MethodOutput output) {
            this.getValue(output);
            output.l2i();
            output.returnType(Type.INT_TYPE);
        }
        
        @Override
        public void defineAsLong(final MethodOutput output) {
            this.getValue(output);
            output.returnType(Type.LONG_TYPE);
        }
        
        @Override
        public void defineAsFloat(final MethodOutput output) {
            this.getValue(output);
            output.l2f();
            output.returnType(Type.FLOAT_TYPE);
        }
        
        @Override
        public void defineAsDouble(final MethodOutput output) {
            this.getValue(output);
            output.l2d();
            output.returnType(Type.DOUBLE_TYPE);
        }
        
        @Override
        public void defineAsString(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Long.class, "toString", String.class, Long.TYPE);
            output.returnObject();
        }
        
        @Override
        public void defineAs(final MethodOutput output) {
            final int localValue = output.local(Type.LONG_TYPE);
            this.getValue(output);
            output.store(Type.LONG_TYPE, localValue);
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeLong.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.LONG, output, this.environment, localValue, 1);
            }
            AnyClassWriter.throwCastException(output, "long", 1);
        }
        
        @Override
        public void defineIs(final MethodOutput output) {
            final Label lblEq = new Label();
            output.loadObject(1);
            output.constant(Type.LONG_TYPE);
            output.ifACmpEq(lblEq);
            output.iConst0();
            output.returnInt();
            output.label(lblEq);
            output.iConst1();
            output.returnInt();
        }
        
        @Override
        public void defineGetNumberType(final MethodOutput output) {
            output.constant(4);
            output.returnInt();
        }
        
        @Override
        public void defineIteratorSingle(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "long", "iterator");
        }
        
        @Override
        public void defineIteratorMulti(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "long", "iterator");
        }
        
        private void getValue(final MethodOutput output) {
            output.loadObject(0);
            output.getField("any/AnyLong", "value", "J");
        }
        
        @Override
        public void defineEquals(final MethodOutput output) {
            final Label lblNope = new Label();
            output.loadObject(0);
            output.instanceOf("stanhebben/zenscript/value/IAny");
            output.ifEQ(lblNope);
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASLONG.invokeVirtual(output);
            output.lCmp();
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
            output.l2i();
            this.getValue(output);
            output.constant(32);
            output.lShr();
            output.l2i();
            output.iXor();
            output.returnInt();
        }
    }
}
