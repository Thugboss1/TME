// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import stanhebben.zenscript.type.natives.JavaMethod;
import java.util.Collection;
import stanhebben.zenscript.expression.ExpressionArrayListAdd;
import stanhebben.zenscript.expression.ExpressionArrayListRemove;
import stanhebben.zenscript.annotations.OperatorType;
import stanhebben.zenscript.expression.ExpressionArrayListSet;
import stanhebben.zenscript.expression.ExpressionArrayListGet;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.util.ZenTypeUtil;
import stanhebben.zenscript.type.casting.CastingRuleListArray;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.type.iterator.IteratorList;
import stanhebben.zenscript.type.iterator.IteratorIterable;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.casting.CastingRuleDelegateList;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import stanhebben.zenscript.util.ZenPosition;
import java.util.List;
import stanhebben.zenscript.type.natives.ZenNativeMember;
import org.objectweb.asm.Type;

public class ZenTypeArrayList extends ZenTypeArray
{
    private final Type type;
    private static final ZenNativeMember removeMember;
    
    public ZenTypeArrayList(final ZenType baseType) {
        super(baseType, "[" + baseType + "]");
        this.type = Type.getType((Class)List.class);
    }
    
    @Override
    public IPartialExpression getMemberLength(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value) {
        return new ExpressionListLength(position, value.eval(environment));
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        final ICastingRuleDelegate arrayRules = new CastingRuleDelegateList(rules, this);
        this.getBaseType().constructCastingRules(environment, arrayRules, followCasters);
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        if (numValues == 1) {
            return new IteratorIterable(methodOutput.getOutput(), this.getBaseType());
        }
        if (numValues == 2) {
            return new IteratorList(methodOutput.getOutput(), this.getBaseType());
        }
        return null;
    }
    
    @Override
    public ICastingRule getCastingRule(final ZenType type, final IEnvironmentGlobal environment) {
        final ICastingRule superResult = super.getCastingRule(type, environment);
        if (superResult != null) {
            return superResult;
        }
        if (type instanceof ZenTypeArrayBasic) {
            return new CastingRuleListArray(((ZenTypeArrayBasic)type).getBaseType().getCastingRule(this.getBaseType(), environment), this, (ZenTypeArrayBasic)type);
        }
        return null;
    }
    
    @Override
    public Class toJavaClass() {
        return List.class;
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal global) {
        return null;
    }
    
    @Override
    public Type toASMType() {
        return Type.getType((Class)List.class);
    }
    
    @Override
    public String getSignature() {
        return ZenTypeUtil.signature(List.class);
    }
    
    @Override
    public Expression indexGet(final ZenPosition position, final IEnvironmentGlobal environment, final Expression array, final Expression index) {
        return new ExpressionArrayListGet(position, array, index);
    }
    
    @Override
    public Expression indexSet(final ZenPosition position, final IEnvironmentGlobal environment, final Expression array, final Expression index, final Expression value) {
        return new ExpressionArrayListSet(position, array, index, value);
    }
    
    @Override
    public Expression binary(final ZenPosition position, final IEnvironmentGlobal environment, final Expression list, final Expression other, final OperatorType operator) {
        if (operator == OperatorType.SUB) {
            return new ExpressionArrayListRemove(position, list, other);
        }
        return super.binary(position, environment, list, other, operator);
    }
    
    @Override
    public Expression add(final ZenPosition position, final IEnvironmentGlobal environment, final Expression array, final Expression val) {
        return new ExpressionArrayListAdd(position, environment, array, val);
    }
    
    @Override
    public IPartialExpression getMember(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value, final String name) {
        if ("remove".equals(name)) {
            return ZenTypeArrayList.removeMember.instance(position, environment, value);
        }
        return super.getMember(position, environment, value, name);
    }
    
    @Override
    public String getNameForInterfaceSignature() {
        return this.getBaseType().getNameForInterfaceSignature() + "Arraylist";
    }
    
    static {
        (removeMember = new ZenNativeMember()).addMethod(JavaMethod.get(ZenTypeUtil.EMPTY_REGISTRY, Collection.class, "remove", Object.class));
    }
    
    private class ExpressionListLength extends Expression
    {
        private final Expression value;
        
        public ExpressionListLength(final ZenPosition position, final Expression value) {
            super(position);
            this.value = value;
        }
        
        @Override
        public ZenType getType() {
            return ZenTypeInt.INSTANCE;
        }
        
        @Override
        public void compile(final boolean result, final IEnvironmentMethod environment) {
            this.value.compile(result, environment);
            if (result) {
                environment.getOutput().invokeInterface(List.class, "size", Integer.TYPE, new Class[0]);
            }
        }
    }
}
