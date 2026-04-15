// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.utils;

import ic2.api.crops.ICropSeed;
import net.minecraft.item.ItemStack;
import java.util.Comparator;

public class SeedLibrarySort implements Comparator<ItemStack>
{
    public static final int NO_SORT = -1;
    public static final int GROWTH = 0;
    public static final int GAIN = 1;
    public static final int RESISTANCE = 2;
    public static final int TOTAL = 3;
    public static final SeedLibrarySort NONE;
    public static final SeedLibrarySort GROWTH_ASC;
    public static final SeedLibrarySort GROWTH_DESC;
    public static final SeedLibrarySort GAIN_ASC;
    public static final SeedLibrarySort GAIN_DESC;
    public static final SeedLibrarySort RESISTANCE_ASC;
    public static final SeedLibrarySort RESISTANCE_DESC;
    public static final SeedLibrarySort TOTAL_ASC;
    public static final SeedLibrarySort TOTAL_DESC;
    public final int sort_type;
    public final boolean descending;
    
    public SeedLibrarySort(final int type, final boolean desc) {
        this.sort_type = type;
        this.descending = desc;
    }
    
    public static SeedLibrarySort getSort(final int type, final boolean desc) {
        if (type == -1) {
            return SeedLibrarySort.NONE;
        }
        if (type == 0) {
            if (desc) {
                return SeedLibrarySort.GROWTH_DESC;
            }
            return SeedLibrarySort.GROWTH_ASC;
        }
        else if (type == 1) {
            if (desc) {
                return SeedLibrarySort.GAIN_DESC;
            }
            return SeedLibrarySort.GAIN_ASC;
        }
        else if (type == 2) {
            if (desc) {
                return SeedLibrarySort.RESISTANCE_DESC;
            }
            return SeedLibrarySort.RESISTANCE_ASC;
        }
        else {
            if (desc) {
                return SeedLibrarySort.TOTAL_DESC;
            }
            return SeedLibrarySort.TOTAL_ASC;
        }
    }
    
    @Override
    public int compare(final ItemStack seed_1, final ItemStack seed_2) {
        if (this.sort_type == -1) {
            return 0;
        }
        final ICropSeed seed = (ICropSeed)seed_1.func_77973_b();
        final int scan_1 = seed.getScannedFromStack(seed_1);
        final int scan_2 = seed.getScannedFromStack(seed_2);
        if (scan_1 != scan_2) {
            return scan_1 - scan_2;
        }
        if (scan_1 < 4) {
            return 0;
        }
        int value_1;
        int value_2;
        if (this.sort_type == 0) {
            value_1 = seed.getGrowthFromStack(seed_1);
            value_2 = seed.getGrowthFromStack(seed_2);
        }
        else if (this.sort_type == 1) {
            value_1 = seed.getGainFromStack(seed_1);
            value_2 = seed.getGainFromStack(seed_2);
        }
        else if (this.sort_type == 2) {
            value_1 = seed.getResistanceFromStack(seed_1);
            value_2 = seed.getResistanceFromStack(seed_2);
        }
        else {
            value_1 = seed.getGrowthFromStack(seed_1) + seed.getGainFromStack(seed_1) + seed.getResistanceFromStack(seed_1);
            value_2 = seed.getGrowthFromStack(seed_2) + seed.getGainFromStack(seed_2) + seed.getResistanceFromStack(seed_2);
        }
        if (this.descending) {
            return value_1 - value_2;
        }
        return value_2 - value_1;
    }
    
    static {
        NONE = new SeedLibrarySort(-1, false);
        GROWTH_ASC = new SeedLibrarySort(0, false);
        GROWTH_DESC = new SeedLibrarySort(0, true);
        GAIN_ASC = new SeedLibrarySort(1, false);
        GAIN_DESC = new SeedLibrarySort(1, true);
        RESISTANCE_ASC = new SeedLibrarySort(2, false);
        RESISTANCE_DESC = new SeedLibrarySort(2, true);
        TOTAL_ASC = new SeedLibrarySort(3, false);
        TOTAL_DESC = new SeedLibrarySort(3, true);
    }
}
