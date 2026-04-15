// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.expression.ExpressionNull;
import stanhebben.zenscript.expression.ExpressionCompareGeneric;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionArrayContains;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;

public abstract class ZenTypeArray extends ZenType
{
    private final ZenType base;
    private final String name;
    
    public ZenTypeArray(final ZenType base) {
        this.base = base;
        this.name = base + "[]";
    }
    
    public ZenTypeArray(final ZenType base, final String name) {
        this.base = base;
        this.name = name;
    }
    
    public ZenType getBaseType() {
        return this.base;
    }
    
    public abstract IPartialExpression getMemberLength(final ZenPosition p0, final IEnvironmentGlobal p1, final IPartialExpression p2);
    
    public abstract Expression indexGet(final ZenPosition p0, final IEnvironmentGlobal p1, final Expression p2, final Expression p3);
    
    public abstract Expression indexSet(final ZenPosition p0, final IEnvironmentGlobal p1, final Expression p2, final Expression p3, final Expression p4);
    
    public abstract Expression add(final ZenPosition p0, final IEnvironmentGlobal p1, final Expression p2, final Expression p3);
    
    @Override
    public final String getName() {
        return this.name;
    }
    
    @Override
    public final boolean canCastExplicit(final ZenType type, final IEnvironmentGlobal environment) {
        return this.equals(type) || this.canCastExpansion(environment, type);
    }
    
    @Override
    public final int getNumberType() {
        return 0;
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        if (name.equals("length")) {
            return this.getMemberLength(position, environment, value);
        }
        final IPartialExpression result = this.memberExpansion(position, environment, value.eval(environment), name);
        if (result == null) {
            environment.error(position, "no such member in array: " + name);
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public final IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        final IPartialExpression result = this.staticMemberExpansion(position, environment, name);
        if (result == null) {
            environment.error(position, "no such member in array: " + name);
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public final boolean isPointer() {
        return true;
    }
    
    @Override
    public final Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        final Expression result = this.unaryExpansion(position, environment, value, operator);
        if (result == null) {
            environment.error(position, "Array has no unary operators");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        switch (operator) {
            case INDEXGET: {
                return this.indexGet(position, environment, left, right);
            }
            case ADD: {
                if (!this.getBaseType().equals(right.getType()) && !right.getType().canCastExplicit(this.getBaseType(), environment)) {
                    throw new IllegalArgumentException(String.format("Cannot add %s to %s", right.getType().toString(), this.toString()));
                }
                return this.add(position, environment, left, right);
            }
            case CONTAINS: {
                return new ExpressionArrayContains(position, environment, left, right);
            }
            default: {
                final Expression result = this.binaryExpansion(position, environment, left, right, operator);
                if (result == null) {
                    environment.error(position, this.getName() + " doesn't have such operator");
                    return new ExpressionInvalid(position);
                }
                return result;
            }
        }
    }
    
    @Override
    public final Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        if (operator == OperatorType.INDEXSET) {
            return this.indexSet(position, environment, first, second, third);
        }
        final Expression result = this.trinaryExpansion(position, environment, first, second, third, operator);
        if (result == null) {
            environment.error(position, this.getName() + " doesn't have such operator");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public final Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        final Expression compare = this.binaryExpansion(position, environment, left, right, OperatorType.COMPARE);
        if (compare == null) {
            environment.error(position, "Arrays cannot be compared");
            return new ExpressionInvalid(position, this);
        }
        return new ExpressionCompareGeneric(position, compare, type);
    }
    
    @Override
    public final Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "Cannot call an array");
        return new ExpressionInvalid(position);
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    @Override
    public String getNameForInterfaceSignature() {
        return this.base.getNameForInterfaceSignature() + "Array";
    }
}
