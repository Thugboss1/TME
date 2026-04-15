// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.expression.ExpressionNull;
import stanhebben.zenscript.util.ZenTypeUtil;
import org.objectweb.asm.Type;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.type.casting.CastingRuleNullableVirtualMethod;
import stanhebben.zenscript.type.casting.CastingRuleNullableStaticMethod;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.casting.CastingRuleVirtualMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;

public class ZenTypeByteObject extends ZenType
{
    public static final ZenTypeByteObject INSTANCE;
    
    private ZenTypeByteObject() {
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        return ZenTypeByteObject.BYTE.unary(position, environment, value.cast(position, environment, ZenTypeByteObject.BYTE), operator);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        return ZenTypeByteObject.BYTE.binary(position, environment, left.cast(position, environment, ZenTypeByteObject.BYTE), right, operator);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        return ZenTypeByteObject.BYTE.trinary(position, environment, first.cast(position, environment, ZenTypeByteObject.BYTE), second, third, operator);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return ZenTypeByteObject.BYTE.compare(position, environment, left.cast(position, environment, ZenTypeByteObject.BYTE), right, type);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        return ZenTypeByteObject.BYTE.getMember(position, environment, value.eval(environment).cast(position, environment, ZenTypeByteObject.BYTE), name);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return ZenTypeByteObject.BYTE.getStaticMember(position, environment, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return ZenTypeByteObject.BYTE.call(position, environment, receiver.cast(position, environment, ZenTypeByteObject.BYTE), arguments);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return ZenTypeByteObject.BYTE.makeIterator(numValues, methodOutput);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeByteObject.BYTE, new CastingRuleVirtualMethod(ZenTypeByteObject.BYTE_VALUE));
        rules.registerCastingRule(ZenTypeByteObject.SHORT, new CastingRuleVirtualMethod(ZenTypeByteObject.SHORT_VALUE));
        rules.registerCastingRule(ZenTypeByteObject.SHORTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeByteObject.SHORT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeByteObject.SHORT_VALUE)));
        rules.registerCastingRule(ZenTypeByteObject.INT, new CastingRuleVirtualMethod(ZenTypeByteObject.INT_VALUE));
        rules.registerCastingRule(ZenTypeByteObject.INTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeByteObject.INT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeByteObject.INT_VALUE)));
        rules.registerCastingRule(ZenTypeByteObject.LONG, new CastingRuleVirtualMethod(ZenTypeByteObject.LONG_VALUE));
        rules.registerCastingRule(ZenTypeByteObject.LONGOBJECT, new CastingRuleNullableStaticMethod(ZenTypeByteObject.LONG_VALUEOF, new CastingRuleVirtualMethod(ZenTypeByteObject.LONG_VALUE)));
        rules.registerCastingRule(ZenTypeByteObject.FLOAT, new CastingRuleVirtualMethod(ZenTypeByteObject.FLOAT_VALUE));
        rules.registerCastingRule(ZenTypeByteObject.FLOATOBJECT, new CastingRuleNullableStaticMethod(ZenTypeByteObject.FLOAT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeByteObject.FLOAT_VALUE)));
        rules.registerCastingRule(ZenTypeByteObject.DOUBLE, new CastingRuleVirtualMethod(ZenTypeByteObject.DOUBLE_VALUE));
        rules.registerCastingRule(ZenTypeByteObject.DOUBLEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeByteObject.DOUBLE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeByteObject.DOUBLE_VALUE)));
        rules.registerCastingRule(ZenTypeByteObject.STRING, new CastingRuleNullableVirtualMethod(ZenTypeByteObject.BYTEOBJECT, ZenTypeByteObject.BYTE_TOSTRING));
        rules.registerCastingRule(ZenTypeByteObject.ANY, new CastingRuleNullableStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeByteObject.ANY, ZenTypeByteObject.BYTE), new CastingRuleVirtualMethod(ZenTypeByteObject.BYTE_VALUE)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Class toJavaClass() {
        return Byte.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)Byte.class);
    }
    
    @Override
    public int getNumberType() {
        return 1;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(Byte.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return "byte?";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        return ZenTypeByteObject.BYTE.getAnyClassName(environment);
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeByteObject();
    }
}
