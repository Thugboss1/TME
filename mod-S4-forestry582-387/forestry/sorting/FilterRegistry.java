// 
// Decompiled by Procyon v0.6.0
// 

package forestry.sorting;

import forestry.api.genetics.IFilterLogic;
import forestry.api.core.ILocatable;
import javax.annotation.Nullable;
import java.util.List;
import java.util.Collection;
import java.util.LinkedList;
import java.util.LinkedHashMap;
import java.util.HashMap;
import forestry.api.genetics.IFilterRuleType;
import java.util.Comparator;
import forestry.api.genetics.IFilterRegistry;

public class FilterRegistry implements IFilterRegistry
{
    private static final Comparator<IFilterRuleType> FILTER_COMPARATOR;
    private final HashMap<String, IFilterRuleType> filterByName;
    private final HashMap<String, Integer> filterIDByName;
    private final HashMap<Integer, IFilterRuleType> filterByID;
    
    public FilterRegistry() {
        this.filterByName = new LinkedHashMap<String, IFilterRuleType>();
        this.filterIDByName = new LinkedHashMap<String, Integer>();
        this.filterByID = new LinkedHashMap<Integer, IFilterRuleType>();
    }
    
    @Override
    public void registerFilter(final IFilterRuleType rule) {
        if (!this.filterByID.isEmpty()) {
            return;
        }
        this.filterByName.put(rule.getUID(), rule);
    }
    
    public void init() {
        final List<IFilterRuleType> rules = new LinkedList<IFilterRuleType>();
        rules.addAll(this.filterByName.values());
        rules.sort(FilterRegistry.FILTER_COMPARATOR);
        for (int i = 0; i < rules.size(); ++i) {
            final IFilterRuleType rule = rules.get(i);
            this.filterIDByName.put(rule.getUID(), i);
            this.filterByID.put(i, rule);
        }
    }
    
    @Override
    public Collection<IFilterRuleType> getRules() {
        return this.filterByName.values();
    }
    
    @Override
    public IFilterRuleType getDefaultRule() {
        return DefaultFilterRuleType.CLOSED;
    }
    
    @Nullable
    @Override
    public IFilterRuleType getRule(final String uid) {
        return this.filterByName.get(uid);
    }
    
    @Override
    public int getId(final IFilterRuleType rule) {
        return this.filterIDByName.get(rule.getUID());
    }
    
    @Override
    public IFilterLogic createLogic(final ILocatable locatable, final IFilterLogic.INetworkHandler networkHandler) {
        return new FilterLogic(locatable, networkHandler);
    }
    
    @Nullable
    @Override
    public IFilterRuleType getRule(final int id) {
        return this.filterByID.get(id);
    }
    
    static {
        FILTER_COMPARATOR = ((f, s) -> f.getUID().compareToIgnoreCase(s.getUID()));
    }
}
