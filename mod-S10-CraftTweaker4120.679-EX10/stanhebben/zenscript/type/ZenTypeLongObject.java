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

public class ZenTypeLongObject extends ZenType
{
    public static final ZenTypeLongObject INSTANCE;
    
    private ZenTypeLongObject() {
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        return ZenTypeLongObject.LONG.unary(position, environment, value.cast(position, environment, ZenTypeLongObject.LONG), operator);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        return ZenTypeLongObject.LONG.binary(position, environment, left.cast(position, environment, ZenTypeLongObject.LONG), right, operator);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        return ZenTypeLongObject.LONG.trinary(position, environment, first.cast(position, environment, ZenTypeLongObject.LONG), second, third, operator);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return ZenTypeLongObject.LONG.compare(position, environment, left.cast(position, environment, ZenTypeLongObject.LONG), right, type);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        return ZenTypeLongObject.LONG.getMember(position, environment, value.eval(environment).cast(position, environment, ZenTypeLongObject.LONG), name);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return ZenTypeLongObject.LONG.getStaticMember(position, environment, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return ZenTypeLongObject.LONG.call(position, environment, receiver.cast(position, environment, ZenTypeLongObject.LONG), arguments);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return ZenTypeLongObject.LONG.makeIterator(numValues, methodOutput);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeLongObject.BYTE, new CastingRuleVirtualMethod(ZenTypeLongObject.BYTE_VALUE));
        rules.registerCastingRule(ZenTypeLongObject.BYTEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeLongObject.BYTE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeLongObject.BYTE_VALUE)));
        rules.registerCastingRule(ZenTypeLongObject.SHORT, new CastingRuleVirtualMethod(ZenTypeLongObject.SHORT_VALUE));
        rules.registerCastingRule(ZenTypeLongObject.SHORTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeLongObject.SHORT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeLongObject.SHORT_VALUE)));
        rules.registerCastingRule(ZenTypeLongObject.INT, new CastingRuleVirtualMethod(ZenTypeLongObject.INT_VALUE));
        rules.registerCastingRule(ZenTypeLongObject.INTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeLongObject.INT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeLongObject.INT_VALUE)));
        rules.registerCastingRule(ZenTypeLongObject.LONG, new CastingRuleVirtualMethod(ZenTypeLongObject.LONG_VALUE));
        rules.registerCastingRule(ZenTypeLongObject.LONGOBJECT, new CastingRuleNullableStaticMethod(ZenTypeLongObject.LONG_VALUEOF, new CastingRuleVirtualMethod(ZenTypeLongObject.LONG_VALUE)));
        rules.registerCastingRule(ZenTypeLongObject.FLOAT, new CastingRuleVirtualMethod(ZenTypeLongObject.FLOAT_VALUE));
        rules.registerCastingRule(ZenTypeLongObject.FLOATOBJECT, new CastingRuleNullableStaticMethod(ZenTypeLongObject.FLOAT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeLongObject.FLOAT_VALUE)));
        rules.registerCastingRule(ZenTypeLongObject.DOUBLE, new CastingRuleVirtualMethod(ZenTypeLongObject.DOUBLE_VALUE));
        rules.registerCastingRule(ZenTypeLongObject.DOUBLEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeLongObject.DOUBLE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeLongObject.DOUBLE_VALUE)));
        rules.registerCastingRule(ZenTypeLongObject.STRING, new CastingRuleNullableVirtualMethod(ZenTypeLongObject.LONGOBJECT, ZenTypeLongObject.LONG_TOSTRING));
        rules.registerCastingRule(ZenTypeLongObject.ANY, new CastingRuleNullableStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeLongObject.ANY, ZenTypeLongObject.LONG), new CastingRuleVirtualMethod(ZenTypeLongObject.LONG_VALUE)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Class toJavaClass() {
        return Long.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)Long.class);
    }
    
    @Override
    public int getNumberType() {
        return 4;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(Long.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return "long?";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        return ZenTypeLongObject.LONG.getAnyClassName(environment);
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeLongObject();
    }
}
