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

public class ZenTypeShortObject extends ZenType
{
    public static final ZenTypeShortObject INSTANCE;
    
    private ZenTypeShortObject() {
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        return ZenTypeShortObject.SHORT.unary(position, environment, value.cast(position, environment, ZenTypeShortObject.SHORT), operator);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        return ZenTypeShortObject.SHORT.binary(position, environment, left.cast(position, environment, ZenTypeShortObject.SHORT), right, operator);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        return ZenTypeShortObject.SHORT.trinary(position, environment, first.cast(position, environment, ZenTypeShortObject.SHORT), second, third, operator);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return ZenTypeShortObject.SHORT.compare(position, environment, left.cast(position, environment, ZenTypeShortObject.SHORT), right, type);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        return ZenTypeShortObject.SHORT.getMember(position, environment, value.eval(environment).cast(position, environment, ZenTypeShortObject.SHORT), name);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return ZenTypeShortObject.SHORT.getStaticMember(position, environment, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return ZenTypeShortObject.SHORT.call(position, environment, receiver.cast(position, environment, ZenTypeShortObject.SHORT), arguments);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod environment) {
        return ZenTypeShortObject.SHORT.makeIterator(numValues, environment);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeShortObject.BYTE, new CastingRuleVirtualMethod(ZenTypeShortObject.BYTE_VALUE));
        rules.registerCastingRule(ZenTypeShortObject.BYTEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeShortObject.BYTE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeShortObject.BYTE_VALUE)));
        rules.registerCastingRule(ZenTypeShortObject.SHORT, new CastingRuleVirtualMethod(ZenTypeShortObject.SHORT_VALUE));
        rules.registerCastingRule(ZenTypeShortObject.SHORTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeShortObject.SHORT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeShortObject.SHORT_VALUE)));
        rules.registerCastingRule(ZenTypeShortObject.INT, new CastingRuleVirtualMethod(ZenTypeShortObject.INT_VALUE));
        rules.registerCastingRule(ZenTypeShortObject.INTOBJECT, new CastingRuleNullableStaticMethod(ZenTypeShortObject.INT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeShortObject.INT_VALUE)));
        rules.registerCastingRule(ZenTypeShortObject.LONG, new CastingRuleVirtualMethod(ZenTypeShortObject.LONG_VALUE));
        rules.registerCastingRule(ZenTypeShortObject.LONGOBJECT, new CastingRuleNullableStaticMethod(ZenTypeShortObject.LONG_VALUEOF, new CastingRuleVirtualMethod(ZenTypeShortObject.LONG_VALUE)));
        rules.registerCastingRule(ZenTypeShortObject.FLOAT, new CastingRuleVirtualMethod(ZenTypeShortObject.FLOAT_VALUE));
        rules.registerCastingRule(ZenTypeShortObject.FLOATOBJECT, new CastingRuleNullableStaticMethod(ZenTypeShortObject.FLOAT_VALUEOF, new CastingRuleVirtualMethod(ZenTypeShortObject.FLOAT_VALUE)));
        rules.registerCastingRule(ZenTypeShortObject.DOUBLE, new CastingRuleVirtualMethod(ZenTypeShortObject.DOUBLE_VALUE));
        rules.registerCastingRule(ZenTypeShortObject.DOUBLEOBJECT, new CastingRuleNullableStaticMethod(ZenTypeShortObject.DOUBLE_VALUEOF, new CastingRuleVirtualMethod(ZenTypeShortObject.DOUBLE_VALUE)));
        rules.registerCastingRule(ZenTypeShortObject.STRING, new CastingRuleNullableVirtualMethod(ZenTypeShortObject.SHORTOBJECT, ZenTypeShortObject.SHORT_TOSTRING));
        rules.registerCastingRule(ZenTypeShortObject.ANY, new CastingRuleNullableStaticMethod(JavaMethod.getStatic(this.getAnyClassName(environment), "valueOf", ZenTypeShortObject.ANY, ZenTypeShortObject.SHORT), new CastingRuleVirtualMethod(ZenTypeShortObject.SHORT_VALUE)));
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public Class toJavaClass() {
        return Short.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)Short.class);
    }
    
    @Override
    public int getNumberType() {
        return 2;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(Short.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return "short?";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        return ZenTypeShortObject.SHORT.getAnyClassName(environment);
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeShortObject();
    }
}
