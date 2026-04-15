// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.bookAPI.fancy;

import com.zeitheron.hammercore.HammerCore;
import net.minecraft.util.ResourceLocation;
import java.util.Iterator;
import java.util.Collection;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.resources.I18n;
import java.util.LinkedHashMap;

public class ManualCategories
{
    public static LinkedHashMap<String, ManualCategory> manualCategories;
    
    public static ManualCategory getCategory(final String key) {
        return ManualCategories.manualCategories.get(key);
    }
    
    @SideOnly(Side.CLIENT)
    public static String getCategoryName(final String key) {
        return I18n.func_135052_a("hc.manual_cat." + key, new Object[0]);
    }
    
    public static ManualEntry getEntry(final String key) {
        final Collection<ManualCategory> rc = ManualCategories.manualCategories.values();
        for (final ManualCategory cat : rc) {
            final Collection<ManualEntry> rl = cat.entries.values();
            for (final ManualEntry ri : rl) {
                if (ri.key.equals(key)) {
                    return ri;
                }
            }
        }
        return null;
    }
    
    public static void registerCategory(final String key, final ResourceLocation icon, final ResourceLocation background) {
        if (getCategory(key) == null) {
            final ManualCategory rl = new ManualCategory(icon, background);
            ManualCategories.manualCategories.put(key, rl);
        }
    }
    
    public static void registerCategory(final String key, final ResourceLocation icon) {
        if (getCategory(key) == null) {
            final ManualCategory rl = new ManualCategory(icon);
            ManualCategories.manualCategories.put(key, rl);
        }
    }
    
    public static void registerCategory(final String key, final ManualCategory rl) {
        if (getCategory(key) == null) {
            ManualCategories.manualCategories.put(key, rl);
        }
    }
    
    public static void addEntry(final ManualEntry ri) {
        final ManualCategory rl = getCategory(ri.category);
        if (rl != null && !rl.entries.containsKey(ri.key)) {
            for (final ManualEntry rr : rl.entries.values()) {
                if (rr.displayColumn == ri.displayColumn && rr.displayRow == ri.displayRow) {
                    HammerCore.LOG.error("Manual Entry [" + ri.getName() + "] not added as it overlaps with existing one [" + rr.getName() + "]");
                    return;
                }
            }
            rl.entries.put(ri.key, ri);
            if (ri.displayColumn < rl.minDisplayColumn) {
                rl.minDisplayColumn = ri.displayColumn;
            }
            if (ri.displayRow < rl.minDisplayRow) {
                rl.minDisplayRow = ri.displayRow;
            }
            if (ri.displayColumn > rl.maxDisplayColumn) {
                rl.maxDisplayColumn = ri.displayColumn;
            }
            if (ri.displayRow > rl.maxDisplayRow) {
                rl.maxDisplayRow = ri.displayRow;
            }
        }
    }
    
    static {
        ManualCategories.manualCategories = new LinkedHashMap<String, ManualCategory>();
    }
}
