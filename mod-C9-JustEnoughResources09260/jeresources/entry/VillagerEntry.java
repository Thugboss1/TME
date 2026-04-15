// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.entry;

import java.util.ArrayList;
import mezz.jei.api.recipe.IFocus;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.LinkedList;
import net.minecraft.entity.passive.EntityVillager;
import jeresources.collection.TradeList;
import java.util.List;

public class VillagerEntry
{
    private final List<TradeList> tradeList;
    private final int profession;
    private final int career;
    private final String name;
    
    public VillagerEntry(final String name, final int profession, final int career, final List<List<EntityVillager.ITradeList>> tradesLists) {
        this.name = name;
        this.profession = profession;
        this.career = career;
        this.tradeList = new LinkedList<TradeList>();
        this.addITradeLists(tradesLists);
    }
    
    public void addITradeLists(final List<List<EntityVillager.ITradeList>> tradesLists) {
        int i = 0;
        for (final List<EntityVillager.ITradeList> levelList : tradesLists) {
            final TradeList trades = (this.tradeList.size() > i) ? this.tradeList.get(i) : new TradeList(this);
            levelList.forEach(trades::addITradeList);
            this.tradeList.add(trades);
            ++i;
        }
    }
    
    public TradeList getVillagerTrades(final int level) {
        return this.tradeList.get(level);
    }
    
    public List<ItemStack> getInputs() {
        final List<ItemStack> list = new LinkedList<ItemStack>();
        for (final List<TradeList.Trade> trades : this.tradeList) {
            for (final TradeList.Trade trade : trades) {
                list.add(trade.getMinBuyStack1());
                list.add(trade.getMinBuyStack2());
            }
        }
        return list;
    }
    
    public List<ItemStack> getOutputs() {
        final List<ItemStack> list = new LinkedList<ItemStack>();
        for (final List<TradeList.Trade> trades : this.tradeList) {
            list.addAll(trades.stream().map((Function<? super Object, ?>)TradeList.Trade::getMinSellStack).collect((Collector<? super Object, ?, Collection<? extends ItemStack>>)Collectors.toList()));
        }
        return list;
    }
    
    public int getMaxLevel() {
        return this.tradeList.size();
    }
    
    public int getCareer() {
        return this.career;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getDisplayName() {
        return "entity.Villager." + this.name;
    }
    
    public int getProfession() {
        return this.profession;
    }
    
    public List<Integer> getPossibleLevels(final IFocus<ItemStack> focus) {
        final List<Integer> levels = new ArrayList<Integer>();
        for (int i = 0; i < this.tradeList.size(); ++i) {
            if (this.tradeList.get(i) != null && this.tradeList.get(i).getFocusedList(focus).size() > 0) {
                levels.add(i);
            }
        }
        return levels;
    }
}
