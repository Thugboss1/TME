// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting;

import forestry.api.genetics.IFilterLogic;
import forestry.api.core.ILocatable;
import javax.annotation.Nullable;
import java.util.Collections;
import java.util.Collection;
import forestry.api.genetics.IFilterRuleType;
import forestry.api.genetics.IFilterRegistry;

public class DummyFilterRegistry implements IFilterRegistry
{
    @Override
    public void registerFilter(final IFilterRuleType rule) {
    }
    
    @Override
    public Collection<IFilterRuleType> getRules() {
        return (Collection<IFilterRuleType>)Collections.emptySet();
    }
    
    @Override
    public IFilterRuleType getDefaultRule() {
        return DefaultFilterRuleType.CLOSED;
    }
    
    @Nullable
    @Override
    public IFilterRuleType getRule(final String uid) {
        return null;
    }
    
    @Nullable
    @Override
    public IFilterRuleType getRule(final int id) {
        return null;
    }
    
    @Override
    public IFilterLogic createLogic(final ILocatable locatable, final IFilterLogic.INetworkHandler networkHandler) {
        return FakeFilterLogic.INSTANCE;
    }
    
    @Override
    public int getId(final IFilterRuleType rule) {
        return 0;
    }
}
