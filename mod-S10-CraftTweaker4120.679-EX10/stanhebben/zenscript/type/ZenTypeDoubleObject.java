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

public class ZenTypeDoubleObject extends ZenType
{
    public static final ZenTypeDoubleObject INSTANCE;
    
    private ZenTypeDoubleObject() {
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        return ZenTypeDoubleObject.DOUBLE.unary(position, environment, value.cast(position, environment, ZenTypeDoubleObject.DOUBLE), operator);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        return ZenTypeDoubleObject.DOUBLE.binary(position, environment, left.cast(position, environment, ZenTypeDoubleObject.DOUBLE), right, operator);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        return ZenTypeDoubleObject.DOUBLE.trinary(position, environment, first.cast(position, environment, ZenTypeDoubleObject.DOUBLE), second, third, operator);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return ZenTypeDoubleObject.DOUBLE.compare(position, environment, left.cast(position, environment, ZenTypeDoubleObject.DOUBLE), right, type);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        return ZenTypeDoubleObject.DOUBLE.getMember(position, environment, value.eval(environment).cast(position, environment, ZenTypeDoubleObject.DOUBLE), name);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return ZenTypeDoubleObject.DOUBLE.getStaticMember(position, environment, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return ZenTypeDoubleObject.DOUBLE.call(position, environment, receiver.cast(position, environment, ZenTypeDoubleObject.DOUBLE), arguments);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return ZenTypeDoubleObject.DOUBLE.makeIterator(numValues, methodOutput);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeDoubleObject.BYTE, new CastingRuleVirtualMethod(ZenTypeDoubleObject.BYTE_VALUE));
        rules.registerCastingRule(ZenTypeDoubleObject.BYTEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeDoubleObject.BYTE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeDoubleObject.BYTE_VALUE)));
        rules.registerCastingRule(ZenTypeDoubleObject.SHORT, new CastingRuleVirtualMethod(ZenTypeDoubleObject.SHORT_VALUE));
        rules.registerCastingRule(ZenTypeDoubleObject.SHORTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeDoubleObject.SHORT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeDoubleObject.SHORT_VALUE)));
        rules.registerCastingRule(ZenTypeDoubleObject.INT, new CastingRuleVirtualMethod(ZenTypeDoubleObject.INT_VALUE));
        rules.registerCastingRule(ZenTypeDoubleObject.INTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeDoubleObject.INT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeDoubleObject.INT_VALUE)));
        rules.registerCastingRule(ZenTypeDoubleObject.LONG, new CastingRuleVirtualMethod(ZenTypeDoubleObject.LONG_VALUE));
        rules.registerCastingRule(ZenTypeDoubleObject.LONGOBJECT, new CastingRuleNullableStaticMethod(ZenTypeDoubleObject.LONG_VALUEOF, new CastingRuleVirtualMethod(ZenTypeDoubleObject.LONG_VALUE)));
        rules.registerCastingRule(ZenTypeDoubleObject.FLOAT, new CastingRuleVirtualMethod(ZenTypeDoubleObject.FLOAT_VALUE));
        rules.registerCastingRule(ZenTypeDoubleObject.FLOATOBJECT, new CastingRuleNullableStaticMethod(ZenTypeDoubleObject.FLOAT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeDoubleObject.FLOAT_VALUE)));
        rules.registerCastingRule(ZenTypeDoubleObject.DOUBLE, new CastingRuleVirtualMethod(ZenTypeDoubleObject.DOUBLE_VALUE));
        rules.registerCastingRule(ZenTypeDoubleObject.DOUBLEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeDoubleObject.DOUBLE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeDoubleObject.DOUBLE_VALUE)));
        rules.registerCastingRule(ZenTypeDoubleObject.STRING, new CastingRuleNullableVirtualMethod(ZenTypeDoubleObject.DOUBLEOBJECT, ZenTypeDoubleObject.DOUBLE_TOSTRING));
        rules.registerCastingRule(ZenTypeDoubleObject.ANY, new CastingRuleNullableStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeDoubleObject.ANY, ZenTypeDoubleObject.DOUBLE), new CastingRuleVirtualMethod(ZenTypeDoubleObject.DOUBLE_VALUE)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Class toJavaClass() {
        return Double.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)Double.class);
    }
    
    @Override
    public int getNumberType() {
        return 6;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(Double.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return "double?";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        return ZenTypeDoubleObject.DOUBLE.getAnyClassName(environment);
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeDoubleObject();
    }
}
