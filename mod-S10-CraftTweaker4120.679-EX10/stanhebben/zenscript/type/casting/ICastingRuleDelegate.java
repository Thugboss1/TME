// 
// Decompiled by Procyon v0.6.0
// 

package stanhebben.zenscript.type.casting;

import stanhebben.zenscript.type.ZenType;

public interface ICastingRuleDelegate
{
    void registerCastingRule(final ZenType p0, final ICastingRule p1);
}
