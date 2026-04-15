// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftbquests.quest.loot;

import com.feed_the_beast.ftbquests.quest.reward.Reward;

public class WeightedReward implements Comparable<WeightedReward>
{
    public final Reward reward;
    public int weight;
    
    public WeightedReward(final Reward r, final int w) {
        this.reward = r;
        this.weight = Math.max(w, 1);
    }
    
    public static String chanceString(final int weight, final int totalWeight) {
        if (totalWeight <= 0) {
            return "??%";
        }
        if (weight <= 0) {
            return "0%";
        }
        if (weight >= totalWeight) {
            return "100%";
        }
        final int chance = weight * 100 / totalWeight;
        final double chanced = weight * 100.0 / totalWeight;
        if (chance == chanced) {
            return chance + "%";
        }
        if (chanced < 0.01) {
            return "<0.01%";
        }
        return String.format("%.2f%%", chanced);
    }
    
    @Override
    public int compareTo(final WeightedReward o) {
        return Integer.compare(this.weight, o.weight);
    }
}
