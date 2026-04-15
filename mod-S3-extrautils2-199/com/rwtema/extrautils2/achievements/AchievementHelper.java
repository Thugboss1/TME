// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.achievements;

import java.util.ArrayList;
import javax.annotation.Nullable;
import javax.annotation.Nonnull;
import com.rwtema.extrautils2.backend.entries.IItemStackMaker;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import java.util.List;

public class AchievementHelper
{
    static final List<AchievementEntry> entryList;
    
    public static void checkForPotentialAwards(final EntityPlayer playerIn, final ItemStack stack) {
    }
    
    public static void addAchievement(final String name, final String description, @Nonnull final IItemStackMaker entry, @Nullable final IItemStackMaker parent) {
    }
    
    public static void bake() {
    }
    
    static {
        entryList = new ArrayList<AchievementEntry>();
    }
    
    public static class AchievementEntry
    {
        final String name;
        final String description;
        final IItemStackMaker entry;
        final IItemStackMaker parent;
        
        public AchievementEntry(final String name, final String description, final IItemStackMaker entry, final IItemStackMaker parent) {
            this.name = name;
            this.description = description;
            this.entry = entry;
            this.parent = parent;
        }
    }
}
