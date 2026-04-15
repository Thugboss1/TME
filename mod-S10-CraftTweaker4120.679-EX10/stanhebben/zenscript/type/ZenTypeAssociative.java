// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.expression.ExpressionNull;
import org.objectweb.asm.Type;
import java.util.Map;
import stanhebben.zenscript.type.iterator.IteratorMap;
import stanhebben.zenscript.type.iterator.IteratorMapKeys;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.expression.ExpressionString;
import stanhebben.zenscript.expression.ExpressionMapEntrySet;
import stanhebben.zenscript.expression.ExpressionMapSize;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.expression.ExpressionCompareGeneric;
import stanhebben.zenscript.annotations.CompareType;
import stanhebben.zenscript.expression.ExpressionMapIndexSet;
import stanhebben.zenscript.expression.ExpressionMapIndexGet;
import stanhebben.zenscript.expression.ExpressionMapContains;
import stanhebben.zenscript.expression.ExpressionInvalid;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.ZenPosition;
import stanhebben.zenscript.type.casting.CastingRuleMap;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenTypeUtil;

public class ZenTypeAssociative extends ZenType
{
    private final ZenType valueType;
    private final ZenType keyType;
    private final String name;
    
    public ZenTypeAssociative(final ZenType valueType, final ZenType keyType) {
        this.valueType = valueType;
        this.keyType = keyType;
        this.name = valueType.getName() + "[" + keyType.getName() + "]";
    }
    
    public ZenType getValueType() {
        return ZenTypeUtil.checkPrimitive(this.valueType);
    }
    
    public ZenType getKeyType() {
        return ZenTypeUtil.checkPrimitive(this.keyType);
    }
    
    @Override
    public ICastingRule getCastingRule(final ZenType type, final IEnvironmentGlobal environment) {
        final ICastingRule base = super.getCastingRule(type, environment);
        if (base == null && type instanceof ZenTypeAssociative && this.keyType == ZenTypeAssociative.ANY && this.valueType == ZenTypeAssociative.ANY) {
            final ZenTypeAssociative aType = (ZenTypeAssociative)type;
            return new CastingRuleMap(ZenTypeAssociative.ANY.getCastingRule(aType.keyType, environment), ZenTypeAssociative.ANY.getCastingRule(aType.valueType, environment), this, aType);
        }
        return base;
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal global) {
        return null;
    }
    
    @Override
    public Expression unary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression value, final OperatorType operator) {
        final Expression result = this.unaryExpansion(position, environment, value, operator);
        if (result == null) {
            environment.error(position, "associative arrays don't have unary operators");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final OperatorType operator) {
        if (operator == OperatorType.CONTAINS) {
            return new ExpressionMapContains(position, left, right.cast(position, environment, this.keyType));
        }
        if (operator == OperatorType.INDEXGET) {
            return new ExpressionMapIndexGet(position, left, right.cast(position, environment, this.keyType));
        }
        final Expression result = this.binaryExpansion(position, environment, left, right, operator);
        if (result == null) {
            environment.error(position, "associative arrays don't support this operation");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression trinary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression first, final Expression second, final Expression third, final OperatorType operator) {
        if (operator == OperatorType.INDEXSET) {
            return new ExpressionMapIndexSet(position, first, second.cast(position, environment, this.keyType), third.cast(position, environment, this.valueType));
        }
        final Expression result = this.trinaryExpansion(position, environment, first, second, third, operator);
        if (result == null) {
            environment.error(position, "associative arrays don't support this operation");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression compare(final ZenPosition position, final IEnvironmentGlobal environment, final Expression left, final Expression right, final CompareType type) {
        final Expression result = this.binaryExpansion(position, environment, left, right, OperatorType.COMPARE);
        if (result == null) {
            environment.error(position, "cannot compare associative arrays");
            return new ExpressionInvalid(position);
        }
        return new ExpressionCompareGeneric(position, result, type);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        if (name.equals("length")) {
            return new ExpressionMapSize(position, value.eval(environment));
        }
        if (name.equals("keySet") || name.equals("values") || name.equals("keys") || name.equals("valueSet") || name.equals("entrySet")) {
            return new ExpressionMapEntrySet(position, value.eval(environment), name);
        }
        if (ZenTypeAssociative.STRING.canCastImplicit(this.keyType, environment)) {
            return new ExpressionMapIndexGet(position, value.eval(environment), new ExpressionString(position, name).cast(position, environment, this.keyType));
        }
        final IPartialExpression result = this.memberExpansion(position, environment, value.eval(environment), name);
        if (result == null) {
            environment.error(position, "this array is not indexable with strings");
            return new ExpressionInvalid(position, this.valueType);
        }
        return result;
    }
    
    @Override
    public IPartialExpression getStaticMember(final ZenPosition position, final IEnvironmentGlobal environment, final String name) {
        final IPartialExpression result = this.staticMemberExpansion(position, environment, name);
        if (result == null) {
            environment.error(position, "associative arrays don't have static members");
            return new ExpressionInvalid(position);
        }
        return result;
    }
    
    @Override
    public Expression call(final ZenPosition position, final IEnvironmentGlobal environment, final Expression receiver, final Expression... arguments) {
        environment.error(position, "cannot call associative arrays");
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
        if (numValues == 1) {
            return new IteratorMapKeys(methodOutput.getOutput(), this);
        }
        if (numValues == 2) {
            return new IteratorMap(methodOutput.getOutput(), this);
        }
        return null;
    }
    
    @Override
    public boolean canCastExplicit(final ZenType type, final IEnvironmentGlobal environment) {
        return type == this || this.canCastAssociative(type, environment) || this.canCastExpansion(environment, type);
    }
    
    @Override
    public Class toJavaClass() {
        return Map.class;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)Map.class);
    }
    
    @Override
    public int getNumberType() {
        return 0;
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(Map.class);
    }
    
    @Override
    public boolean isPointer() {
        return true;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public Expression defaultValue(final ZenPosition position) {
        return new ExpressionNull(position);
    }
    
    private boolean canCastAssociative(final ZenType type, final IEnvironmentGlobal global) {
        if (!(type instanceof ZenTypeAssociative)) {
            return false;
        }
        final ZenTypeAssociative atype = (ZenTypeAssociative)type;
        return this.getKeyType().canCastImplicit(atype.getKeyType(), global) && this.getValueType().canCastImplicit(atype.getValueType(), global);
    }
    
    @Override
    public String getNameForInterfaceSignature() {
        return String.format("Map_from_%s_to_%s_", this.keyType.getNameForInterfaceSignature(), this.valueType.getNameForInterfaceSignature());
    }
}
