// 
// Decompiled by Procyon v0.6.0
// 

package com.jaquadro.minecraft.storagedrawers.config;

import net.minecraft.item.ItemStack;
import net.minecraftforge.oredict.OreDictionary;
import net.minecraft.item.Item;
import java.util.Iterator;
import com.jaquadro.minecraft.storagedrawers.StorageDrawers;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class OreDictRegistry
{
    private Set<String> blacklist;
    private Set<String> whitelist;
    private List<String> blacklistPrefix;
    private Set<String> blacklistCache;
    private Set<String> graylistCache;
    
    public OreDictRegistry() {
        this.blacklist = new HashSet<String>();
        this.whitelist = new HashSet<String>();
        this.blacklistPrefix = new ArrayList<String>();
        this.blacklistCache = new HashSet<String>();
        this.graylistCache = new HashSet<String>();
        this.addBlacklist("logWood");
        this.addBlacklist("plankWood");
        this.addBlacklist("slabWood");
        this.addBlacklist("stairWood");
        this.addBlacklist("stickWood");
        this.addBlacklist("treeSapling");
        this.addBlacklist("treeLeaves");
        this.addBlacklist("leavesTree");
        this.addBlacklist("blockGlass");
        this.addBlacklist("paneGlass");
        this.addBlacklist("record");
        this.addBlacklist("stone");
        this.addBlacklist("cobblestone");
        this.addBlacklist("glowstone");
        this.addBlacklist("glass");
        this.addBlacklist("obsidian");
        this.addBlacklist("cobblestone");
        this.addBlacklist("sand");
        this.addBlacklist("sandstone");
        this.addBlacklist("accioMaterial");
        this.addBlacklist("crucioMaterial");
        this.addBlacklist("imperioMaterial");
        this.addBlacklist("zivicioMaterial");
        this.addBlacklist("resourceTaint");
        this.addBlacklist("slimeball");
        this.addBlacklist("blockMetal");
        this.addBlacklist("ingotMetal");
        this.addBlacklist("nuggetMetal");
        this.addBlacklistPrefix("list");
        this.addBlacklistPrefix("dye");
        this.addBlacklistPrefix("paneGlass");
        final String[] oreTypes = { "ore", "block", "ingot", "nugget" };
        final String[] array;
        final String[] oreMaterials = array = new String[] { "Iron", "Gold", "Diamond", "Emerald", "Aluminum", "Aluminium", "Tin", "Copper", "Lead", "Silver", "Platinum", "Nickel", "Osmium", "Invar", "Bronze", "Electrum", "Enderium" };
        for (final String ore : array) {
            for (final String type : oreTypes) {
                this.addWhitelist(type + ore);
            }
        }
        for (final String item : StorageDrawers.config.cache.oreBlacklist) {
            this.removeWhitelist(item);
            this.addBlacklist(item);
        }
        for (final String item : StorageDrawers.config.cache.oreWhitelist) {
            this.removeBlacklist(item);
            this.addWhitelist(item);
        }
    }
    
    public boolean addBlacklist(final String entry) {
        if (entry == null) {
            return false;
        }
        this.blacklistCache.add(entry);
        this.graylistCache.remove(entry);
        return this.blacklist.add(entry);
    }
    
    public boolean addBlacklistPrefix(final String entry) {
        if (entry == null) {
            return false;
        }
        if (this.blacklistPrefix.contains(entry)) {
            return false;
        }
        this.graylistCache.clear();
        return this.blacklistPrefix.add(entry);
    }
    
    public boolean addWhitelist(final String entry) {
        return entry != null && this.whitelist.add(entry);
    }
    
    public boolean removeBlacklist(final String entry) {
        this.blacklistCache.remove(entry);
        return this.blacklist.remove(entry);
    }
    
    public boolean removeBlacklistPrefix(final String entry) {
        return this.blacklistPrefix.remove(entry);
    }
    
    public boolean removeWhitelist(final String entry) {
        return this.whitelist.remove(entry);
    }
    
    public boolean isEntryBlacklisted(final String entry) {
        if (this.blacklistCache.contains(entry)) {
            return true;
        }
        for (final String aBlacklistPrefix : this.blacklistPrefix) {
            if (entry.startsWith(aBlacklistPrefix)) {
                this.blacklistCache.add(entry);
                return true;
            }
        }
        return false;
    }
    
    public boolean isEntryWhitelisted(final String entry) {
        return this.whitelist.contains(entry);
    }
    
    public boolean isEntryValid(final String entry) {
        if (this.graylistCache.contains(entry)) {
            return true;
        }
        if (!this.whitelist.contains(entry)) {
            if (this.isEntryBlacklisted(entry)) {
                return false;
            }
            if (!this.isValidForEquiv(entry)) {
                this.blacklistCache.add(entry);
                return false;
            }
        }
        this.graylistCache.add(entry);
        return true;
    }
    
    private String getModId(final Item item) {
        if (item == null) {
            return null;
        }
        return item.getRegistryName().func_110624_b();
    }
    
    private boolean isValidForEquiv(final String oreName) {
        final List<ItemStack> oreList = (List<ItemStack>)OreDictionary.getOres(oreName);
        if (oreList.size() == 0) {
            return false;
        }
        final HashSet<String> modIds = new HashSet<String>();
        for (final ItemStack anOreList : oreList) {
            if (anOreList.func_77952_i() == 32767) {
                return false;
            }
            final String modId = this.getModId(anOreList.func_77973_b());
            if (modId == null) {
                continue;
            }
            modIds.add(modId);
        }
        if (modIds.size() < oreList.size()) {
            return false;
        }
        final HashSet<Integer> mergedIds = new HashSet<Integer>();
        int maxKeyCount = 0;
        for (final ItemStack anOreList2 : oreList) {
            final int[] ids = OreDictionary.getOreIDs(anOreList2);
            maxKeyCount = Math.max(maxKeyCount, ids.length);
            for (final int id : ids) {
                mergedIds.add(id);
            }
        }
        return maxKeyCount >= mergedIds.size();
    }
}
