// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.expression.ExpressionNull;
import stanhebben.zenscript.util.ZenTypeUtil;
import org.objectweb.asm.Type;
import java.util.Map;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.expression.ExpressionEntryGet;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.expression.ExpressionBool;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;

public class ZenTypeEntry extends ZenType
{
    private final ZenType keyType;
    private final ZenType valueType;
    
    public ZenTypeEntry(final ZenType keyType, final ZenType valueType) {
        this.keyType = keyType;
        this.valueType = valueType;
    }
    
    public ZenTypeEntry(final ZenTypeAssociative mapType) {
        this.keyType = mapType.getKeyType();
        this.valueType = mapType.getValueType();
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        final Expression result = this.unaryExpansion(position, environment, value, operator);
        if (result == null) {
            environment.error(position, "Entries don't have unary operators");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        final Expression result = this.binaryExpansion(position, environment, left, right, operator);
        if (result == null) {
            environment.error(position, "Entries don't have binary operators");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        final Expression result = this.trinaryExpansion(position, environment, first, second, third, operator);
        if (result == null) {
            environment.error(position, "Entries don't have ternary operators");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        return new ExpressionBool(position, false);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        if (name.equals("key") || name.equals("value")) {
            return new ExpressionEntryGet(position, value.eval(environment), name.equals("key"));
        }
        final IPartialExpression result = this.memberExpansion(position, environment, value.eval(environment), name);
        if (result == null) {
            environment.error(position, "Entries don't have a member called '" + name + "'!");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        final IPartialExpression result = this.staticMemberExpansion(position, environment, name);
        if (result == null) {
            environment.error(position, "Entries don't have a static member called '" + name + "'!");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "Cannot call an Entry");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        return null;
    }
    
    @Override
    public Class toJavaClass() {
        return Map.Entry.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType(this.toJavaClass());
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(this.toJavaClass());
    }
    
    @Override
    public boolean isPointer() {
        return false;
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal environment) {
        return null;
    }
    
    @Override
    public String getName() {
        return String.format("MapEntry_from_%s_to_%s_", this.keyType.getNameForInterfaceSignature(), this.valueType.getNameForInterfaceSignature());
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    public ZenType getKeyType() {
        return this.keyType;
    }
    
    public ZenType getValueType() {
        return this.valueType;
    }
}
