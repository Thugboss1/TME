// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type;

import org.objectweb.asm.Label;
import stanhebben.zenscript.util.MethodOutput;
import stanhebben.zenscript.expression.ExpressionArrayAdd;
import stanhebben.zenscript.expression.ExpressionArraySet;
import stanhebben.zenscript.expression.ExpressionArrayGet;
import stanhebben.zenscript.expression.Expression;
import stanhebben.zenscript.expression.ExpressionArrayLength;
import stanhebben.zenscript.expression.partial.IPartialExpression;
import stanhebben.zenscript.util.ZenPosition;
import java.lang.reflect.Array;
import stanhebben.zenscript.compiler.IEnvironmentMethod;
import stanhebben.zenscript.type.casting.CastingRuleDelegateArray;
import stanhebben.zenscript.type.casting.ICastingRuleDelegate;
import stanhebben.zenscript.type.casting.CastingRuleArrayList;
import stanhebben.zenscript.type.casting.CastingRuleArrayArray;
import stanhebben.zenscript.type.casting.ICastingRule;
import stanhebben.zenscript.compiler.IEnvironmentGlobal;
import org.objectweb.asm.Type;

public class ZenTypeArrayBasic extends ZenTypeArray
{
    private final Type asmType;
    
    public ZenTypeArrayBasic(final ZenType base) {
        super(base);
        this.asmType = Type.getType("[" + base.toASMType().getDescriptor());
    }
    
    @Override
    public boolean equals(final Object other) {
        if (other == null) {
            return false;
        }
        if (other instanceof ZenTypeArrayBasic) {
            final ZenTypeArrayBasic o = (ZenTypeArrayBasic)other;
            return o.getBaseType().equals(this.getBaseType());
        }
        return false;
    }
    
    @Override
    public int hashCode() {
        int hash = 5;
        hash = 23 * hash + ((this.getBaseType() != null) ? this.getBaseType().hashCode() : 0);
        return hash;
    }
    
    @Override
    public ICastingRule getCastingRule(final ZenType type, final IEnvironmentGlobal environment) {
        final ICastingRule base = super.getCastingRule(type, environment);
        if (base != null || !(type instanceof ZenTypeArray)) {
            return base;
        }
        final ZenType toBaseType = ((ZenTypeArray)type).getBaseType();
        if (type instanceof ZenTypeArrayBasic) {
            return new CastingRuleArrayArray(this.getBaseType().getCastingRule(toBaseType, environment), this, (ZenTypeArrayBasic)type);
        }
        if (type instanceof ZenTypeArrayList) {
            return new CastingRuleArrayList(this.getBaseType().getCastingRule(toBaseType, environment), this, (ZenTypeArrayList)type);
        }
        throw new RuntimeException("Invalid array type: " + type);
    }
    
    @Override
    public void constructCastingRules(final IEnvironmentGlobal environment, final ICastingRuleDelegate rules, final boolean followCasters) {
        final ICastingRuleDelegate arrayRules = new CastingRuleDelegateArray(rules, this);
        this.getBaseType().constructCastingRules(environment, arrayRules, followCasters);
        if (followCasters) {
            this.constructExpansionCastingRules(environment, rules);
        }
    }
    
    @Override
    public IZenIterator makeIterator(final int numValues, final IEnvironmentMethod methodOutput) {
        if (numValues == 1) {
            return new ValueIterator(methodOutput.getOutput());
        }
        if (numValues == 2) {
            return new IndexValueIterator(methodOutput.getOutput());
        }
        return null;
    }
    
    @Override
    public String getAnyClassName(final IEnvironmentGlobal global) {
        return null;
    }
    
    @Override
    public Type toASMType() {
        return this.asmType;
    }
    
    @Override
    public Class toJavaClass() {
        return Array.newInstance(this.getBaseType().toJavaClass(), 0).getClass();
    }
    
    @Override
    public String getSignature() {
        return "[" + this.getBaseType().getSignature();
    }
    
    @Override
    public IPartialExpression getMemberLength(final ZenPosition position, final IEnvironmentGlobal environment, final IPartialExpression value) {
        return new ExpressionArrayLength(position, value.eval(environment));
    }
    
    @Override
    public Expression indexGet(final ZenPosition position, final IEnvironmentGlobal environment, final Expression array, final Expression index) {
        return new ExpressionArrayGet(position, array, index.cast(position, environment, ZenTypeArrayBasic.INT));
    }
    
    @Override
    public Expression indexSet(final ZenPosition position, final IEnvironmentGlobal environment, final Expression array, final Expression index, final Expression value) {
        return new ExpressionArraySet(position, array, index.cast(position, environment, ZenTypeArrayBasic.INT), value.cast(position, environment, this.getBaseType()));
    }
    
    @Override
    public Expression add(final ZenPosition position, final IEnvironmentGlobal environment, final Expression array, final Expression val) {
        return new ExpressionArrayAdd(position, environment, array, val);
    }
    
    private class ValueIterator implements IZenIterator
    {
        private final MethodOutput methodOutput;
        private int index;
        
        public ValueIterator(final MethodOutput methodOutput) {
            this.methodOutput = methodOutput;
        }
        
        @Override
        public void compileStart(final int[] locals) {
            this.index = this.methodOutput.local(Type.INT_TYPE);
            this.methodOutput.iConst0();
            this.methodOutput.storeInt(this.index);
        }
        
        @Override
        public void compilePreIterate(final int[] locals, final Label exit) {
            this.methodOutput.dup();
            this.methodOutput.arrayLength();
            this.methodOutput.loadInt(this.index);
            this.methodOutput.ifICmpLE(exit);
            this.methodOutput.dup();
            this.methodOutput.loadInt(this.index);
            this.methodOutput.arrayLoad(ZenTypeArrayBasic.this.getBaseType().toASMType());
            this.methodOutput.store(ZenTypeArrayBasic.this.getBaseType().toASMType(), locals[0]);
        }
        
        @Override
        public void compilePostIterate(final int[] locals, final Label exit, final Label repeat) {
            this.methodOutput.iinc(this.index, 1);
            this.methodOutput.goTo(repeat);
        }
        
        @Override
        public void compileEnd() {
            this.methodOutput.pop();
        }
        
        @Override
        public ZenType getType(final int i) {
            return ZenTypeArrayBasic.this.getBaseType();
        }
    }
    
    private class IndexValueIterator implements IZenIterator
    {
        private final MethodOutput methodOutput;
        
        public IndexValueIterator(final MethodOutput methodOutput) {
            this.methodOutput = methodOutput;
        }
        
        @Override
        public void compileStart(final int[] locals) {
            this.methodOutput.iConst0();
            this.methodOutput.storeInt(locals[0]);
        }
        
        @Override
        public void compilePreIterate(final int[] locals, final Label exit) {
            this.methodOutput.dup();
            this.methodOutput.arrayLength();
            this.methodOutput.loadInt(locals[0]);
            this.methodOutput.ifICmpLE(exit);
            this.methodOutput.dup();
            this.methodOutput.loadInt(locals[0]);
            this.methodOutput.arrayLoad(ZenTypeArrayBasic.this.getBaseType().toASMType());
            this.methodOutput.store(ZenTypeArrayBasic.this.getBaseType().toASMType(), locals[1]);
        }
        
        @Override
        public void compilePostIterate(final int[] locals, final Label exit, final Label repeat) {
            this.methodOutput.iinc(locals[0]);
            this.methodOutput.goTo(repeat);
        }
        
        @Override
        public void compileEnd() {
            this.methodOutput.pop();
        }
        
        @Override
        public ZenType getType(final int i) {
            return (i == 0) ? ZenType.INT : ZenTypeArrayBasic.this.getBaseType();
        }
    }
}
