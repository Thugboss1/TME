// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.expression.ExpressionNull;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.type.casting.CastingRuleNone;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import org.objectweb.asm.Type;

public class ZenTypeNull extends ZenType
{
    public static final ZenTypeNull INSTANCE;
    private static final Type TYPE;
    
    private ZenTypeNull() {
    }
    
    @Override
    public ICastingRule getCastingRule(final ZenType type, final IEnvironmentGlobal environment) {
        if (type.isPointer()) {
            return new CastingRuleNone(this, type);
        }
        return null;
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        environment.error(position, "null has not operators");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        environment.error(position, "null has not operators");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        environment.error(position, "null has not operators");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        environment.error(position, "null has not operators");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        environment.error(position, "null doesn't have members");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        environment.error(position, "null doesn't have static members");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "cannot call null values");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod environment) {
        return null;
    }
    
    @Override
    public boolean canCastExplicit(final ZenType type, final IEnvironmentGlobal environment) {
        return type.isPointer();
    }
    
    @Override
    public Class toJavaClass() {
        return Object.class;
    }
    
    @Override
    public Type toASMType() {
        return ZenTypeNull.TYPE;
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return "Ljava/lang/Object;";
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return "null";
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        throw new UnsupportedOperationException("The null type does not have an any type");
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    static {
        INSTANCE = new ZenTypeNull();
        TYPE = Type.getType((Class)Object.class);
    }
}
