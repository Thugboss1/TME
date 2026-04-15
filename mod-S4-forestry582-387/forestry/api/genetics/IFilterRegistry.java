// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import forestry.api.core.ILocatable;
import javax.annotation.Nullable;
import java.util.Collection;

public interface IFilterRegistry
{
    void registerFilter(final IFilterRuleType p0);
    
    Collection<IFilterRuleType> getRules();
    
    IFilterRuleType getDefaultRule();
    
    @Nullable
    IFilterRuleType getRule(final String p0);
    
    @Nullable
    IFilterRuleType getRule(final int p0);
    
    int getId(final IFilterRuleType p0);
    
    IFilterLogic createLogic(final ILocatable p0, final IFilterLogic.INetworkHandler p1);
    
    default IFilterRuleType getRuleOrDefault(final String uid) {
        final IFilterRuleType rule = this.getRule(uid);
        return (rule != null) ? rule : this.getDefaultRule();
    }
    
    default IFilterRuleType getRuleOrDefault(final int id) {
        final IFilterRuleType rule = this.getRule(id);
        return (rule != null) ? rule : this.getDefaultRule();
    }
}
