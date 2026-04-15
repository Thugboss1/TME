// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenTypeArrayList;
import stanhebben.zenscript.type.ZenType;
import stanhebben.zenscript.type.ZenTypeArrayBasic;

public class CastingRuleDelegateArray implements ICastingRuleDelegate
{
    private final ICastingRuleDelegate base;
    private final ZenTypeArrayBasic from;
    
    public CastingRuleDelegateArray(final ICastingRuleDelegate base, final ZenTypeArrayBasic from) {
        this.base = base;
        this.from = from;
    }
    
    @Override
    public void registerCastingRule(final ZenType type, final ICastingRule rule) {
        this.base.registerCastingRule(new ZenTypeArrayBasic(type), new CastingRuleArrayArray(rule, this.from, new ZenTypeArrayBasic(type)));
        this.base.registerCastingRule(new ZenTypeArrayList(type), new CastingRuleArrayList(rule, this.from, new ZenTypeArrayList(type)));
    }
}
