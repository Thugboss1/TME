// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.expression.ExpressionNull;
import stanhebben.zenscript.util.ZenTypeUtil;
import org.objectweb.asm.Type;
import stanhebben.zenscript.type.casting.CastingRuleNullableStaticMethod;
import stanhebben.zenscript.type.natives.JavaMethod;
import stanhebben.zenscript.type.casting.CastingRuleNullableVirtualMethod;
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

public class ZenTypeBoolObject extends ZenType
{
    public static final ZenTypeBoolObject INSTANCE;
    
    private ZenTypeBoolObject() {
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        return ZenTypeBoolObject.BOOL.unary(position, environment, value.cast(position, environment, ZenType.BOOL), operator);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        return ZenTypeBoolObject.BOOL.binary(position, environment, left.cast(position, environment, ZenTypeBoolObject.BOOL), right, operator);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        return ZenTypeBoolObject.BOOL.trinary(position, environment, first.cast(position, environment, ZenTypeBoolObject.BOOL), second, third, operator);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return ZenTypeBoolObject.BOOL.compare(position, environment, left.cast(position, environment, ZenTypeBoolObject.BOOL), right, type);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        return ZenTypeBoolObject.BOOL.getMember(position, environment, value.eval(environment).cast(position, environment, ZenTypeBoolObject.BOOL), name);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        return ZenTypeBoolObject.BOOL.getStaticMember(position, environment, name);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        return ZenTypeBoolObject.BOOL.call(position, environment, receiver.cast(position, environment, ZenTypeBoolObject.BOOL), arguments);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return ZenTypeBoolObject.BOOL.makeIterator(numValues, methodOutput);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        rules.registerCastingRule(ZenTypeBoolObject.BOOL, new CastingRuleVirtualMethod(ZenTypeBoolObject.BOOL_VALUE));
        rules.registerCastingRule(ZenTypeBoolObject.STRING, new CastingRuleNullableVirtualMethod(ZenTypeBoolObject.BOOL, ZenTypeBoolObject.BOOL_TOSTRING));
        rules.registerCastingRule(ZenTypeBoolObject.ANY, new CastingRuleNullableStaticMethod(JavaMethod.getStatic(ZenTypeBoolObject.BOOL.getAnyClassName(environment), "valueOf", ZenTypeBoolObject.ANY, ZenTypeBoolObject.BOOL), new CastingRuleVirtualMethod(ZenTypeBoolObject.BOOL_VALUE)));
    }
    
    @Override
    public boolean canCastExplicit(final ZenType type, final IEnvironmentGlobal environment) {
        return this.canCastImplicit(type, environment);
    }
    
    @Override
    public Class toJavaClass() {
        return Boolean.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)Boolean.class);
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(Boolean.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return "bool?";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        return ZenTypeBoolObject.BOOL.getAnyClassName(environment);
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeBoolObject();
    }
}
