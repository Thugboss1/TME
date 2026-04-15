// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.compiler.IEnvironmentMethod;

public abstract class BaseCastingRule implements ICastingRule
{
    private final ICastingRule baseRule;
    
    public BaseCastingRule(final ICastingRule baseRule) {
        this.baseRule = baseRule;
    }
    
    @Override
    public final void compile(final IEnvironmentMethod method) {
        if (this.baseRule != null) {
            this.baseRule.compile(method);
        }
        this.compileInner(method);
    }
    
    @Override
    public final ZenType getInputType() {
        return (this.baseRule == null) ? this.getInnerInputType() : this.baseRule.getInputType();
    }
    
    public abstract ZenType getInnerInputType();
    
    public abstract void compileInner(final IEnvironmentMethod p0);
}
