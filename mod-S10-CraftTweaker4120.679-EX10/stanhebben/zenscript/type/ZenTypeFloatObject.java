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

public class ZenTypeFloatObject extends ZenType
{
    public static final ZenTypeFloatObject INSTANCE;
    
    private ZenTypeFloatObject() {
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        return ZenTypeFloatObject.FLOAT.unary(position, environment, value.cast(position, environment, ZenTypeFloatObject.FLOAT), operator);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        return ZenTypeFloatObject.FLOAT.binary(position, environment, left.cast(position, environment, ZenTypeFloatObject.FLOAT), right, operator);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        return ZenTypeFloatObject.FLOAT.trinary(position, environment, first.cast(position, environment, ZenTypeFloatObject.FLOAT), second, third, operator);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return ZenTypeFloatObject.FLOAT.compare(position, environment, left.cast(position, environment, ZenTypeFloatObject.FLOAT), right, type);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        return ZenTypeFloatObject.FLOAT.getMember(position, environment, value.eval(environment).cast(position, environment, ZenTypeFloatObject.FLOAT), name);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return ZenTypeFloatObject.FLOAT.getStaticMember(position, environment, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return ZenTypeFloatObject.FLOAT.call(position, environment, receiver.cast(position, environment, ZenTypeFloatObject.FLOAT), arguments);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return ZenTypeFloatObject.FLOAT.makeIterator(numValues, methodOutput);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeFloatObject.BYTE, new CastingRuleVirtualMethod(ZenTypeFloatObject.BYTE_VALUE));
        rules.registerCastingRule(ZenTypeFloatObject.BYTEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeFloatObject.BYTE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeFloatObject.BYTE_VALUE)));
        rules.registerCastingRule(ZenTypeFloatObject.SHORT, new CastingRuleVirtualMethod(ZenTypeFloatObject.SHORT_VALUE));
        rules.registerCastingRule(ZenTypeFloatObject.SHORTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeFloatObject.SHORT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeFloatObject.SHORT_VALUE)));
        rules.registerCastingRule(ZenTypeFloatObject.INT, new CastingRuleVirtualMethod(ZenTypeFloatObject.INT_VALUE));
        rules.registerCastingRule(ZenTypeFloatObject.INTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeFloatObject.INT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeFloatObject.INT_VALUE)));
        rules.registerCastingRule(ZenTypeFloatObject.LONG, new CastingRuleVirtualMethod(ZenTypeFloatObject.LONG_VALUE));
        rules.registerCastingRule(ZenTypeFloatObject.LONGOBJECT, new CastingRuleNullableStaticMethod(ZenTypeFloatObject.LONG_VALUEOF, new CastingRuleVirtualMethod(ZenTypeFloatObject.LONG_VALUE)));
        rules.registerCastingRule(ZenTypeFloatObject.FLOAT, new CastingRuleVirtualMethod(ZenTypeFloatObject.FLOAT_VALUE));
        rules.registerCastingRule(ZenTypeFloatObject.FLOATOBJECT, new CastingRuleNullableStaticMethod(ZenTypeFloatObject.FLOAT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeFloatObject.FLOAT_VALUE)));
        rules.registerCastingRule(ZenTypeFloatObject.DOUBLE, new CastingRuleVirtualMethod(ZenTypeFloatObject.DOUBLE_VALUE));
        rules.registerCastingRule(ZenTypeFloatObject.DOUBLEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeFloatObject.DOUBLE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeFloatObject.DOUBLE_VALUE)));
        rules.registerCastingRule(ZenTypeFloatObject.STRING, new CastingRuleNullableVirtualMethod(ZenTypeFloatObject.FLOATOBJECT, ZenTypeFloatObject.FLOAT_TOSTRING));
        rules.registerCastingRule(ZenTypeFloatObject.ANY, new CastingRuleNullableStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeFloatObject.ANY, ZenTypeFloatObject.FLOAT), new CastingRuleVirtualMethod(ZenTypeFloatObject.FLOAT_VALUE)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Class toJavaClass() {
        return Float.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)Float.class);
    }
    
    @Override
    public int getNumberType() {
        return 5;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(Float.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return "float?";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        return ZenTypeFloatObject.FLOAT.getAnyClassName(environment);
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeFloatObject();
    }
}
