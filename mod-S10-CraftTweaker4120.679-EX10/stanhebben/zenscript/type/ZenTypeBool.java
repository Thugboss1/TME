// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.TypeExpansion;
import org.objectweb.asm.Label;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.value.IAny;
import stanhebben.zenscript.util.MethodOutput;
import org.objectweb.asm.ClassVisitor;
import stanhebben.zenscript.expression.ExpressionBool;
import stanhebben.zenscript.util.IAnyDefinition;
import stanhebben.zenscript.util.AnyClassWriter;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.expression.ExpressionArithmeticCompare;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionArithmeticBinary;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.ExpressionArithmeticUnary;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.ZenPosition;
import org.objectweb.asm.Type;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingRuleStaticMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public class ZenTypeBool extends ZenType
{
    private static final String ANY_NAME = "any/AnyBool";
    private static final String ANY_NAME_2 = "any.AnyBool";
    private static final String ANY_NAME_DESC = "Lany/AnyBool;";
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeBool.STRING, new CastingRuleStaticMethod(ZenTypeBool.BOOL_TOSTRING_STATIC));
        rules.registerCastingRule(ZenTypeBool.BOOLOBJECT, new CastingRuleStaticMethod(ZenTypeBool.BOOL_VALUEOF));
        rules.registerCastingRule(ZenTypeBool.ANY, new CastingRuleStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeBool.ANY, ZenTypeBool.BOOL)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public boolean canCastExplicit(final ZenType type, final IEnvironmentGlobal environment) {
        return this.canCastImplicit(type, environment);
    }
    
    @Override
    public Class toJavaClass() {
        return Boolean.TYPE;
    }
    
    @Override
    public Type toASMType() {
        return Type.BOOLEAN_TYPE;
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        return new ExpressionArithmeticUnary(position, operator, value);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, Expression right, final OperatorType operator) {
        if (operator == OperatorType.CAT) {
            return ZenTypeBool.STRING.binary(position, environment, left.cast(position, environment, ZenTypeBool.STRING), right.cast(position, environment, ZenTypeBool.STRING), OperatorType.CAT);
        }
        if (!right.getType().canCastImplicit(ZenTypeBool.BOOL, environment)) {
            environment.error(right.getPosition(), "not a valid bool value");
            return new ExpressionInvalid(position, ZenTypeBool.BOOL);
        }
        switch (operator) {
            case AND:
            case OR:
            case XOR: {
                if (right.getType() != ZenTypeBool.BOOL) {
                    right = right.cast(position, environment, ZenTypeBool.BOOL);
                }
                return new ExpressionArithmeticBinary(position, operator, left, right);
            }
            default: {
                environment.error(position, "unsupported bool operator: " + operator);
                return new ExpressionInvalid(position, ZenTypeBool.BOOL);
            }
        }
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        environment.error(position, "operation not supported on a bool value");
        return new ExpressionInvalid(position, ZenTypeBool.BOOL);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        if (type == CompareType.EQ || type == CompareType.NE) {
            return new ExpressionArithmeticCompare(position, type, left, right);
        }
        environment.error(position, "such comparison not supported on a bool");
        return new ExpressionInvalid(position, ZenTypeBool.BOOL);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "cannot call a boolean value");
        return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        final IPartialExpression result = this.memberExpansion(position, environment, value.eval(environment), name);
        if (result == null) {
            environment.error(position, "bool value has no members");
            return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
        }
        return result;
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "bool type has no static members");
        return new ExpressionInvalid(position, ZenTypeAny.INSTANCE);
    }
    
    @Override
    public String getSignature() {
        return "Z";
    }
    
    @Override
    public boolean isPointer() {
        return false;
    }
    
    @Override
    public String getName() {
        return "bool";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        if (!environment.containsClass("any.AnyBool")) {
            environment.putClass("any.AnyBool", new byte[0]);
            environment.putClass("any.AnyBool", AnyClassWriter.construct(new AnyDefinitionBool(environment), "any/AnyBool", Type.BOOLEAN_TYPE));
        }
        return "any/AnyBool";
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionBool(position, false);
    }
    
    private class AnyDefinitionBool implements IAnyDefinition
    {
        private final IEnvironmentGlobal environment;
        
        public AnyDefinitionBool(final IEnvironmentGlobal environment) {
            this.environment = environment;
        }
        
        @Override
        public void defineMembers(final ClassVisitor output) {
            output.visitField(25, "TRUE", "Lany/AnyBool;", (String)null, (Object)null);
            output.visitField(25, "FALSE", "Lany/AnyBool;", (String)null, (Object)null);
            output.visitField(2, "value", "Z", (String)null, (Object)null);
            final MethodOutput clinit = new MethodOutput(output, 9, "<clinit>", "()V", null, null);
            clinit.start();
            clinit.newObject("any/AnyBool");
            clinit.dup();
            clinit.iConst0();
            clinit.invokeSpecial("any/AnyBool", "<init>", "(Z)V");
            clinit.putStaticField("any/AnyBool", "FALSE", "Lany/AnyBool;");
            clinit.newObject("any/AnyBool");
            clinit.dup();
            clinit.iConst1();
            clinit.invokeSpecial("any/AnyBool", "<init>", "(Z)V");
            clinit.putStaticField("any/AnyBool", "TRUE", "Lany/AnyBool;");
            clinit.returnType(Type.VOID_TYPE);
            clinit.end();
            final MethodOutput valueOf = new MethodOutput(output, 9, "valueOf", "(Z)" + ZenTypeUtil.signature(IAny.class), null, null);
            final Label lblFalse = new Label();
            valueOf.start();
            valueOf.load(Type.BOOLEAN_TYPE, 0);
            valueOf.ifEQ(lblFalse);
            valueOf.getStaticField("any/AnyBool", "TRUE", "Lany/AnyBool;");
            valueOf.returnObject();
            valueOf.label(lblFalse);
            valueOf.getStaticField("any/AnyBool", "FALSE", "Lany/AnyBool;");
            valueOf.returnObject();
            valueOf.end();
            final MethodOutput constructor = new MethodOutput(output, 1, "<init>", "(Z)V", null, null);
            constructor.start();
            constructor.loadObject(0);
            constructor.invokeSpecial(ZenTypeUtil.internal(Object.class), "<init>", "()V");
            constructor.loadObject(0);
            constructor.load(Type.BOOLEAN_TYPE, 1);
            constructor.putField("any/AnyBool", "value", "Z");
            constructor.returnType(Type.VOID_TYPE);
            constructor.end();
        }
        
        @Override
        public void defineStaticCanCastImplicit(final MethodOutput output) {
            final Label lblCan = new Label();
            output.constant(Type.BOOLEAN_TYPE);
            output.loadObject(0);
            output.ifACmpEq(lblCan);
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeBool.this.getName());
            if (expansion != null) {
                expansion.compileAnyCanCastImplicit(ZenType.BOOL, output, this.environment, 0);
            }
            output.iConst0();
            output.returnInt();
            output.label(lblCan);
            output.iConst1();
            output.returnInt();
        }
        
        @Override
        public void defineStaticAs(final MethodOutput output) {
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeBool.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.BOOL, output, this.environment, 0, 1);
            }
            AnyClassWriter.throwCastException(output, "bool", 1);
        }
        
        @Override
        public void defineNot(final MethodOutput output) {
            this.getValue(output);
            output.iNot();
            this.valueOf(output);
            output.returnObject();
        }
        
        @Override
        public void defineNeg(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "negate");
        }
        
        @Override
        public void defineAdd(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "+");
        }
        
        @Override
        public void defineSub(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "-");
        }
        
        @Override
        public void defineCat(final MethodOutput output) {
            output.newObject(StringBuilder.class);
            output.dup();
            output.invokeSpecial(ZenTypeUtil.internal(StringBuilder.class), "<init>", "()V");
            this.getValue(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, Boolean.TYPE);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASSTRING.invokeVirtual(output);
            output.invokeVirtual(StringBuilder.class, "append", StringBuilder.class, String.class);
            output.invokeVirtual(StringBuilder.class, "toString", String.class, new Class[0]);
            output.invokeStatic(ZenType.STRING.getAnyClassName(this.environment), "valueOf", "(Ljava/lang/String;)" + ZenTypeUtil.signature(IAny.class));
            output.returnObject();
        }
        
        @Override
        public void defineMul(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "*");
        }
        
        @Override
        public void defineDiv(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "/");
        }
        
        @Override
        public void defineMod(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "%");
        }
        
        @Override
        public void defineAnd(final MethodOutput output) {
            output.newObject("any/AnyBool");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASBOOL.invokeVirtual(output);
            output.iAnd();
            this.valueOf(output);
            output.returnObject();
        }
        
        @Override
        public void defineOr(final MethodOutput output) {
            output.newObject("any/AnyBool");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASBOOL.invokeVirtual(output);
            output.iOr();
            this.valueOf(output);
            output.returnObject();
        }
        
        @Override
        public void defineXor(final MethodOutput output) {
            output.newObject("any/AnyBool");
            output.dup();
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASBYTE.invokeVirtual(output);
            output.iXor();
            this.valueOf(output);
            output.returnObject();
        }
        
        @Override
        public void defineRange(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "range");
        }
        
        @Override
        public void defineCompareTo(final MethodOutput output) {
            this.getValue(output);
            output.loadObject(1);
            AnyClassWriter.METHOD_ASBOOL.invokeVirtual(output);
            output.iSub();
            output.returnInt();
        }
        
        @Override
        public void defineContains(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "in");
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
            AnyClassWriter.throwUnsupportedException(output, "bool", "get []");
        }
        
        @Override
        public void defineIndexSet(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "set []");
        }
        
        @Override
        public void defineCall(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "call");
        }
        
        @Override
        public void defineAsBool(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "any/AnyBool", "bool");
        }
        
        @Override
        public void defineAsByte(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "bool", "byte");
        }
        
        @Override
        public void defineAsShort(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "bool", "short");
        }
        
        @Override
        public void defineAsInt(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "bool", "int");
        }
        
        @Override
        public void defineAsLong(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "bool", "long");
        }
        
        @Override
        public void defineAsFloat(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "bool", "float");
        }
        
        @Override
        public void defineAsDouble(final MethodOutput output) {
            AnyClassWriter.throwCastException(output, "bool", "double");
        }
        
        @Override
        public void defineAsString(final MethodOutput output) {
            this.getValue(output);
            output.invokeStatic(Boolean.class, "toString", String.class, Boolean.TYPE);
            output.returnObject();
        }
        
        @Override
        public void defineAs(final MethodOutput output) {
            final int localValue = output.local(Type.BYTE_TYPE);
            this.getValue(output);
            output.store(Type.BYTE_TYPE, localValue);
            final TypeExpansion expansion = this.environment.getExpansion(ZenTypeBool.this.getName());
            if (expansion != null) {
                expansion.compileAnyCast(ZenType.BYTE, output, this.environment, localValue, 1);
            }
            AnyClassWriter.throwCastException(output, "bool", 1);
        }
        
        @Override
        public void defineIs(final MethodOutput output) {
            final Label lblEq = new Label();
            output.loadObject(1);
            output.constant(Type.BOOLEAN_TYPE);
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
            AnyClassWriter.throwUnsupportedException(output, "bool", "iterator");
        }
        
        @Override
        public void defineIteratorMulti(final MethodOutput output) {
            AnyClassWriter.throwUnsupportedException(output, "bool", "iterator");
        }
        
        @Override
        public void defineEquals(final MethodOutput output) {
            final Label lblEqual = new Label();
            output.loadObject(0);
            output.loadObject(1);
            output.ifACmpEq(lblEqual);
            output.iConst0();
            output.returnInt();
            output.label(lblEqual);
            output.iConst1();
            output.returnInt();
        }
        
        @Override
        public void defineHashCode(final MethodOutput output) {
            output.invokeSpecial("java/lang/Object", "hashCode", "()I");
        }
        
        private void getValue(final MethodOutput output) {
            output.loadObject(0);
            output.getField("any/AnyBool", "value", "Z");
        }
        
        private void valueOf(final MethodOutput output) {
            output.invokeStatic("any/AnyBool", "valueOf", "(Z)" + ZenTypeUtil.signature(IAny.class));
        }
    }
}
