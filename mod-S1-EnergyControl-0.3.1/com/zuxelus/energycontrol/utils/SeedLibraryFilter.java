// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.utils;

import net.minecraft.nbt.NBTTagCompound;
import ic2.api.crops.ICropSeed;
import ic2.api.crops.Crops;
import net.minecraftforge.fml.common.FMLCommonHandler;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.item.ItemStack;
import java.util.Vector;
import ic2.api.crops.CropCard;
import com.zuxelus.energycontrol.tileentities.TileEntitySeedLibrary;

public class SeedLibraryFilter
{
    public TileEntitySeedLibrary te;
    public boolean bulk_mode;
    public int unknown_type;
    public int unknown_ggr;
    public CropCard seed_type;
    public int min_growth;
    public int min_gain;
    public int min_resistance;
    public int max_growth;
    public int max_gain;
    public int max_resistance;
    public int min_total;
    public int max_total;
    public SeedLibrarySort sort;
    public static final int CACHE_SIZE = 10;
    public Vector<ItemStack> cache;
    public boolean cached_nothing;
    
    public SeedLibraryFilter(final TileEntitySeedLibrary owner) {
        this.unknown_type = 1;
        this.unknown_ggr = 1;
        this.max_growth = 31;
        this.max_gain = 31;
        this.max_resistance = 31;
        this.max_total = 93;
        this.sort = SeedLibrarySort.TOTAL_DESC;
        this.cache = new Vector<ItemStack>(11);
        this.te = owner;
    }
    
    public void copyFrom(final SeedLibraryFilter source) {
        this.unknown_type = source.unknown_type;
        this.unknown_ggr = source.unknown_ggr;
        this.seed_type = source.seed_type;
        this.min_growth = source.min_growth;
        this.min_gain = source.min_gain;
        this.min_resistance = source.min_resistance;
        this.max_growth = source.max_growth;
        this.max_gain = source.max_gain;
        this.max_resistance = source.max_resistance;
        this.min_total = source.min_total;
        this.max_total = source.max_total;
        this.sort = source.sort;
        this.settingsChanged();
    }
    
    public ItemStack getSeed(final Collection<ItemStack> seeds) {
        if (this.cached_nothing) {
            return null;
        }
        if (this.cache.size() == 0) {
            this.fillCache(seeds);
        }
        if (this.cache.size() == 0) {
            this.cached_nothing = true;
            return null;
        }
        return this.cache.get(0);
    }
    
    public int getCount(final Collection<ItemStack> seeds) {
        int count = 0;
        for (final ItemStack seed : seeds) {
            if (this.isMatch(seed)) {
                count += seed.func_190916_E();
            }
        }
        return count;
    }
    
    public void newSeed(final ItemStack seed) {
        if (this.isMatch(seed)) {
            this.addToCache(seed);
            this.updateSeedCount();
        }
    }
    
    public void lostSeed(final ItemStack seed) {
        if (this.isMatch(seed)) {
            this.removeFromCache(seed);
            this.updateSeedCount();
        }
    }
    
    public void settingsChanged() {
        this.cache.clear();
        this.cached_nothing = false;
        if (this.te != null && !FMLCommonHandler.instance().getEffectiveSide().isClient()) {
            this.updateSeedCount();
            this.te.updateGUIFilter();
        }
    }
    
    public boolean isMatch(final ItemStack stack) {
        final CropCard card = Crops.instance.getCropCard(stack);
        final ICropSeed seed = (ICropSeed)stack.func_77973_b();
        final int scan = seed.getScannedFromStack(stack);
        if (scan == 0) {
            return this.unknown_type > 0 && this.unknown_ggr > 0;
        }
        if (this.unknown_type == 2) {
            return false;
        }
        if (this.seed_type != null && this.seed_type != card) {
            return false;
        }
        if (scan < 4) {
            return this.unknown_ggr > 0;
        }
        if (this.unknown_ggr == 2) {
            return false;
        }
        final int growth = seed.getGrowthFromStack(stack);
        final int gain = seed.getGainFromStack(stack);
        final int resistance = seed.getResistanceFromStack(stack);
        if (growth < this.min_growth || growth > this.max_growth || gain < this.min_gain || gain > this.max_gain || resistance < this.min_resistance || resistance > this.max_resistance) {
            return false;
        }
        final int total = growth + gain + resistance;
        return total >= this.min_total && total <= this.max_total;
    }
    
    public String getCropName() {
        if (this.seed_type == null) {
            return "Any";
        }
        return this.seed_type.getUnlocalizedName();
    }
    
    public void setCropFromSeed(final ItemStack seed) {
        if (seed.func_190926_b()) {
            this.seed_type = null;
        }
        else if (!(seed.func_77973_b() instanceof ICropSeed)) {
            this.seed_type = null;
        }
        else if (((ICropSeed)seed.func_77973_b()).getScannedFromStack(seed) == 0) {
            this.seed_type = null;
        }
        else {
            this.seed_type = Crops.instance.getCropCard(seed);
        }
        this.settingsChanged();
    }
    
    protected void fillCache(final Collection<ItemStack> seeds) {
        this.cache.clear();
        this.bulk_mode = true;
        for (final ItemStack seed : seeds) {
            this.newSeed(seed);
        }
        this.bulk_mode = false;
        this.updateSeedCount();
    }
    
    protected void updateSeedCount() {
        if (!this.bulk_mode && this.te != null) {
            this.te.updateSeedCount();
        }
    }
    
    protected void addToCache(final ItemStack seed) {
        this.cached_nothing = false;
        int pos = 0;
        for (int i = this.cache.size() - 1; i >= 0; --i) {
            final int cmp = this.sort.compare(seed, (ItemStack)this.cache.get(i));
            if (cmp <= 0) {
                pos = i + 1;
                break;
            }
        }
        if (pos >= 10) {
            return;
        }
        this.cache.add(pos, seed);
        while (this.cache.size() > 10) {
            this.cache.remove(this.cache.size() - 1);
        }
    }
    
    protected void removeFromCache(final ItemStack seed) {
        this.cache.remove(seed);
    }
    
    public void loadFromNBT(final NBTTagCompound input) {
        this.unknown_type = input.func_74771_c("unknown_type");
        this.unknown_ggr = input.func_74771_c("unknown_ggr");
        if (input.func_74764_b("owner") && input.func_74764_b("id")) {
            this.seed_type = Crops.instance.getCropCard(input.func_74779_i("owner"), input.func_74779_i("id"));
        }
        this.min_growth = input.func_74762_e("min_growth");
        this.min_gain = input.func_74762_e("min_gain");
        this.min_resistance = input.func_74762_e("min_resistance");
        this.max_growth = input.func_74762_e("max_growth");
        this.max_gain = input.func_74762_e("max_gain");
        this.max_resistance = input.func_74762_e("max_resistance");
        this.min_total = input.func_74762_e("min_total");
        this.max_total = input.func_74762_e("max_total");
        final int sort_type = input.func_74762_e("sort_type");
        final boolean sort_desc = input.func_74767_n("sort_desc");
        this.sort = SeedLibrarySort.getSort(sort_type, sort_desc);
        this.settingsChanged();
    }
    
    public void writeToNBT(final NBTTagCompound output) {
        output.func_74774_a("unknown_type", (byte)this.unknown_type);
        output.func_74774_a("unknown_ggr", (byte)this.unknown_ggr);
        if (this.seed_type != null) {
            output.func_74778_a("owner", this.seed_type.getOwner());
            output.func_74778_a("id", this.seed_type.getId());
        }
        output.func_74768_a("min_growth", this.min_growth);
        output.func_74768_a("min_gain", this.min_gain);
        output.func_74768_a("min_resistance", this.min_resistance);
        output.func_74768_a("max_growth", this.max_growth);
        output.func_74768_a("max_gain", this.max_gain);
        output.func_74768_a("max_resistance", this.max_resistance);
        output.func_74768_a("min_total", this.min_total);
        output.func_74768_a("max_total", this.max_total);
        output.func_74768_a("sort_type", this.sort.sort_type);
        output.func_74757_a("sort_desc", this.sort.descending);
    }
}
