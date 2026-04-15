// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.villagers;

import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import net.minecraft.entity.passive.EntityVillager;
import java.util.List;
import gnu.trove.map.hash.TIntObjectHashMap;
import net.minecraftforge.fml.common.registry.VillagerRegistry;

public class XUVillagerCareer extends VillagerRegistry.VillagerCareer
{
    private TIntObjectHashMap<List<EntityVillager.ITradeList>> randomLists;
    private TIntObjectHashMap<List<EntityVillager.ITradeList>> detLists;
    private EntityVillager.ITradeList[][] trades;
    
    public XUVillagerCareer(final VillagerRegistry.VillagerProfession parent, final String name) {
        super(parent, name);
        this.randomLists = (TIntObjectHashMap<List<EntityVillager.ITradeList>>)new TIntObjectHashMap();
        this.detLists = (TIntObjectHashMap<List<EntityVillager.ITradeList>>)new TIntObjectHashMap();
    }
    
    public XUVillagerCareer addRandomTrade(final int i, final EntityVillager.ITradeList... tradeList) {
        this.trades = null;
        Collections.addAll(this.getList(i, this.randomLists), tradeList);
        return this;
    }
    
    public XUVillagerCareer addAdditionalTrade(final int i, final EntityVillager.ITradeList... tradeList) {
        this.trades = null;
        Collections.addAll(this.getList(i, this.detLists), tradeList);
        return this;
    }
    
    private List<EntityVillager.ITradeList> getList(final int i, final TIntObjectHashMap<List<EntityVillager.ITradeList>> listMap) {
        List<EntityVillager.ITradeList> list = (List<EntityVillager.ITradeList>)listMap.get(i);
        if (list == null) {
            listMap.put(i, (Object)(list = new ArrayList<EntityVillager.ITradeList>()));
        }
        return list;
    }
    
    public List<EntityVillager.ITradeList> getTrades(final int level) {
        final ImmutableList.Builder<EntityVillager.ITradeList> builder = (ImmutableList.Builder<EntityVillager.ITradeList>)ImmutableList.builder();
        final List<EntityVillager.ITradeList> list1 = (List<EntityVillager.ITradeList>)this.randomLists.get(level);
        final List<EntityVillager.ITradeList> list2 = (List<EntityVillager.ITradeList>)this.detLists.get(level);
        if (list1 != null) {
            builder.add((Object)new RandomTradeList(list1));
        }
        if (list2 != null) {
            builder.addAll((Iterable)list2);
        }
        return (List<EntityVillager.ITradeList>)builder.build();
    }
}
