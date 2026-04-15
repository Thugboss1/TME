// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import java.util.Map;
import stanhebben.zenscript.type.ZenType;

public class CastingRuleDelegateMap implements ICastingRuleDelegate
{
    private final ZenType forType;
    private final Map<ZenType, ICastingRule> target;
    
    public CastingRuleDelegateMap(final ZenType forType, final Map<ZenType, ICastingRule> target) {
        this.forType = forType;
        this.target = target;
    }
    
    @Override
    public void registerCastingRule(final ZenType type, final ICastingRule rule) {
        this.target.put(type, rule);
    }
}
