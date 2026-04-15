// 
// Decompiled by Procyon v0.6.0
// 

package jeresources.entry;

import jeresources.api.distributions.DistributionHelpers;
import java.util.function.Consumer;
import java.util.Collections;
import java.util.LinkedList;
import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import java.util.Collection;
import java.util.TreeSet;
import jeresources.util.MapKeys;
import java.util.HashMap;
import net.minecraft.item.Item;
import jeresources.api.drop.LootDrop;
import java.util.Set;
import java.util.Map;
import jeresources.api.distributions.DistributionBase;
import jeresources.api.restrictions.Restriction;
import net.minecraft.item.ItemStack;

public class WorldGenEntry
{
    private float[] chances;
    private boolean silktouch;
    private ItemStack block;
    private int minY;
    private int maxY;
    private int colour;
    private Restriction restriction;
    private DistributionBase distribution;
    private Map<String, Set<LootDrop>> drops;
    private Map<Item, Set<LootDrop>> wildcardDrops;
    private Map<String, ItemStack> dropsDisplay;
    
    public WorldGenEntry(final ItemStack block, final DistributionBase distribution, final Restriction restriction, final boolean silktouch, final LootDrop... drops) {
        this.block = block;
        this.distribution = distribution;
        this.restriction = restriction;
        this.colour = -16777216;
        this.silktouch = silktouch;
        this.drops = new HashMap<String, Set<LootDrop>>();
        this.wildcardDrops = new HashMap<Item, Set<LootDrop>>();
        this.dropsDisplay = new HashMap<String, ItemStack>();
        this.addDrops(drops);
        this.calcChances();
    }
    
    public WorldGenEntry(final ItemStack block, final DistributionBase distribution, final LootDrop... drops) {
        this(block, distribution, Restriction.OVERWORLD, false, drops);
    }
    
    public WorldGenEntry(final ItemStack block, final DistributionBase distribution, final boolean silktouch, final LootDrop... drops) {
        this(block, distribution, Restriction.OVERWORLD, silktouch, drops);
    }
    
    public WorldGenEntry(final ItemStack block, final DistributionBase distribution, final Restriction restriction, final LootDrop... drops) {
        this(block, distribution, restriction, false, drops);
    }
    
    public void addDrops(final LootDrop... drops) {
        for (final LootDrop drop : drops) {
            final String mapKey = MapKeys.getKey(drop.item);
            if (mapKey != null) {
                Set<LootDrop> dropSet = this.drops.get(mapKey);
                if (dropSet == null) {
                    dropSet = new TreeSet<LootDrop>();
                }
                dropSet.add(drop);
                this.drops.put(mapKey, dropSet);
                if (drop.item.func_77960_j() == 32767) {
                    Set<LootDrop> wildcardDropSet = this.wildcardDrops.get(drop.item.func_77973_b());
                    if (wildcardDropSet == null) {
                        wildcardDropSet = new TreeSet<LootDrop>();
                    }
                    wildcardDropSet.add(drop);
                    this.wildcardDrops.put(drop.item.func_77973_b(), wildcardDropSet);
                }
                if (!this.dropsDisplay.containsKey(mapKey)) {
                    final ItemStack itemStack = drop.item.func_77946_l();
                    itemStack.func_190920_e(Math.max(1, drop.minDrop));
                    this.dropsDisplay.put(mapKey, itemStack);
                }
            }
        }
    }
    
    public void addDrops(final Collection<LootDrop> drops) {
        this.addDrops((LootDrop[])drops.toArray(new LootDrop[drops.size()]));
    }
    
    private void calcChances() {
        this.chances = new float[256];
        this.minY = 256;
        this.maxY = 0;
        int i = -1;
        for (final float chance : this.distribution.getDistribution()) {
            if (++i == this.chances.length) {
                break;
            }
            final float[] chances = this.chances;
            final int n = i;
            chances[n] += chance;
            if (this.chances[i] > 0.0f) {
                if (this.minY > i) {
                    this.minY = i;
                }
                if (i > this.maxY) {
                    this.maxY = i;
                }
            }
        }
        if (this.minY == 256) {
            this.minY = 0;
        }
        if (this.maxY == 0) {
            this.maxY = 255;
        }
        if (this.minY < 128) {
            this.minY = 0;
        }
        else {
            this.minY = 128;
        }
        if (this.maxY <= 127) {
            this.maxY = 127;
        }
        else {
            this.maxY = 255;
        }
    }
    
    public float[] getChances() {
        return Arrays.copyOfRange(this.chances, this.minY, this.maxY + 1);
    }
    
    public int getMinY() {
        return this.minY;
    }
    
    public int getMaxY() {
        return this.maxY;
    }
    
    public boolean isSilkTouchNeeded() {
        return this.silktouch;
    }
    
    public int getColour() {
        return this.colour;
    }
    
    public List<ItemStack> getDrops() {
        return new ArrayList<ItemStack>(this.dropsDisplay.values());
    }
    
    public List<ItemStack> getBlockAndDrops() {
        final List<ItemStack> list = new LinkedList<ItemStack>();
        list.add(this.block);
        list.addAll(this.getDrops());
        return list;
    }
    
    public ItemStack getBlock() {
        return this.block;
    }
    
    public List<String> getBiomeRestrictions() {
        return this.restriction.getBiomeRestrictions();
    }
    
    public String getDimension() {
        return this.restriction.getDimensionRestriction();
    }
    
    public List<LootDrop> getLootDrops(final ItemStack itemStack) {
        final String key = MapKeys.getKey(itemStack);
        final List<LootDrop> list = new ArrayList<LootDrop>(this.drops.containsKey(key) ? this.drops.get(key) : ((Collection)this.wildcardDrops.get(itemStack.func_77973_b())));
        Collections.reverse(list);
        return list;
    }
    
    public float getAverageBlockCountPerChunk() {
        float sum = 0.0f;
        for (final float chance : this.chances) {
            sum += chance;
        }
        return Math.round(sum * this.chances.length * 100.0f) / 100.0f;
    }
    
    @Override
    public String toString() {
        return "WorldGenEntry: " + this.block.func_82833_r() + " - " + this.restriction.toString();
    }
    
    public Restriction getRestriction() {
        return this.restriction;
    }
    
    public void merge(final WorldGenEntry entry) {
        entry.drops.values().forEach(this::addDrops);
        this.distribution = DistributionHelpers.addDistribution(this.distribution, entry.distribution);
        this.calcChances();
    }
}
