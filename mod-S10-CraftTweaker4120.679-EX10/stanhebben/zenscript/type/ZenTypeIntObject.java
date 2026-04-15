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

public class ZenTypeIntObject extends ZenType
{
    public static final ZenTypeIntObject INSTANCE;
    
    private ZenTypeIntObject() {
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        return ZenTypeIntObject.INT.unary(position, environment, value.cast(position, environment, ZenTypeIntObject.INT), operator);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        return ZenTypeIntObject.INT.binary(position, environment, left.cast(position, environment, ZenTypeIntObject.INT), right, operator);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        return ZenTypeIntObject.INT.trinary(position, environment, first.cast(position, environment, ZenTypeIntObject.INT), second, third, operator);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return ZenTypeIntObject.INT.compare(position, environment, left.cast(position, environment, ZenTypeIntObject.INT), right, type);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        return ZenTypeIntObject.INT.getMember(position, environment, value.eval(environment).cast(position, environment, ZenTypeIntObject.INT), name);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return ZenTypeIntObject.INT.getStaticMember(position, environment, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return ZenTypeIntObject.INT.call(position, environment, receiver.cast(position, environment, ZenTypeIntObject.INT), arguments);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return ZenTypeIntObject.INT.makeIterator(numValues, methodOutput);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeIntObject.BYTE, new CastingRuleVirtualMethod(ZenTypeIntObject.BYTE_VALUE));
        rules.registerCastingRule(ZenTypeIntObject.BYTEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeIntObject.BYTE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeIntObject.BYTE_VALUE)));
        rules.registerCastingRule(ZenTypeIntObject.SHORT, new CastingRuleVirtualMethod(ZenTypeIntObject.SHORT_VALUE));
        rules.registerCastingRule(ZenTypeIntObject.SHORTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeIntObject.SHORT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeIntObject.SHORT_VALUE)));
        rules.registerCastingRule(ZenTypeIntObject.INT, new CastingRuleVirtualMethod(ZenTypeIntObject.INT_VALUE));
        rules.registerCastingRule(ZenTypeIntObject.INTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeIntObject.INT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeIntObject.INT_VALUE)));
        rules.registerCastingRule(ZenTypeIntObject.LONG, new CastingRuleVirtualMethod(ZenTypeIntObject.LONG_VALUE));
        rules.registerCastingRule(ZenTypeIntObject.LONGOBJECT, new CastingRuleNullableStaticMethod(ZenTypeIntObject.LONG_VALUEOF, new CastingRuleVirtualMethod(ZenTypeIntObject.LONG_VALUE)));
        rules.registerCastingRule(ZenTypeIntObject.FLOAT, new CastingRuleVirtualMethod(ZenTypeIntObject.FLOAT_VALUE));
        rules.registerCastingRule(ZenTypeIntObject.FLOATOBJECT, new CastingRuleNullableStaticMethod(ZenTypeIntObject.FLOAT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeIntObject.FLOAT_VALUE)));
        rules.registerCastingRule(ZenTypeIntObject.DOUBLE, new CastingRuleVirtualMethod(ZenTypeIntObject.DOUBLE_VALUE));
        rules.registerCastingRule(ZenTypeIntObject.DOUBLEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeIntObject.DOUBLE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeIntObject.DOUBLE_VALUE)));
        rules.registerCastingRule(ZenTypeIntObject.STRING, new CastingRuleNullableVirtualMethod(ZenTypeIntObject.INTOBJECT, ZenTypeIntObject.INT_TOSTRING));
        rules.registerCastingRule(ZenTypeIntObject.ANY, new CastingRuleNullableStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeIntObject.ANY, ZenTypeIntObject.INT), new CastingRuleVirtualMethod(ZenTypeIntObject.DOUBLE_VALUE)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Class toJavaClass() {
        return Integer.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)Integer.class);
    }
    
    @Override
    public int getNumberType() {
        return 3;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(Integer.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return "int?";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        return ZenTypeIntObject.INT.getAnyClassName(environment);
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeIntObject();
    }
}
