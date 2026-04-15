// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.natives.IJavaMethod;

public class CastingRuleDelegateStaticMethod implements ICastingRuleDelegate
{
    private final ICastingRuleDelegate target;
    private final IJavaMethod method;
    
    public CastingRuleDelegateStaticMethod(final ICastingRuleDelegate target, final IJavaMethod method) {
        this.target = target;
        this.method = method;
    }
    
    @Override
    public void registerCastingRule(final ZenType type, final ICastingRule rule) {
        this.target.registerCastingRule(type, new CastingRuleStaticMethod(this.method, rule));
    }
}
