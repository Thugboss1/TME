// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api;

import com.zeitheron.thaumicadditions.init.KnowledgeTAR;
import thaumcraft.api.research.ResearchStage;
import net.minecraft.item.ItemStack;
import thaumcraft.api.research.ResearchAddendum;
import thaumcraft.api.research.ResearchEntry;

public class ResearchEntryBuilder
{
    private ResearchEntry entry;
    
    public ResearchEntryBuilder() {
        this.entry = new ResearchEntry();
    }
    
    public static ResearchEntryBuilder start() {
        return new ResearchEntryBuilder();
    }
    
    public ResearchEntryBuilder setBaseInfo(final String key, final String category, final String name, final int x, final int y, final Object... icons) {
        return this.setKey(key).setCategory(category).setName(name).setPosition(x, y).setIcons(icons);
    }
    
    public ResearchEntryBuilder setKey(final String key) {
        this.entry.setKey(key);
        return this;
    }
    
    public ResearchEntryBuilder setCategory(final String category) {
        this.entry.setCategory(category);
        return this;
    }
    
    public ResearchEntryBuilder setPosition(final int x, final int y) {
        this.entry.setDisplayColumn(x);
        this.entry.setDisplayRow(y);
        return this;
    }
    
    public ResearchEntryBuilder setIcons(final Object... icons) {
        this.entry.setIcons(icons);
        return this;
    }
    
    public ResearchEntryBuilder setMeta(final ResearchEntry.EnumResearchMeta... metas) {
        this.entry.setMeta(metas);
        return this;
    }
    
    public ResearchEntryBuilder setAddenda(final ResearchAddendum... addenda) {
        this.entry.setAddenda(addenda);
        return this;
    }
    
    public ResearchEntryBuilder setName(final String name) {
        this.entry.setName(name);
        return this;
    }
    
    public ResearchEntryBuilder setParents(final String... parents) {
        this.entry.setParents(parents);
        return this;
    }
    
    public ResearchEntryBuilder setRewardItems(final ItemStack... rewards) {
        this.entry.setRewardItem(rewards);
        return this;
    }
    
    public ResearchEntryBuilder setRewardKnow(final ResearchStage.Knowledge... rewardKnow) {
        this.entry.setRewardKnow(rewardKnow);
        return this;
    }
    
    public ResearchEntryBuilder setSiblings(final String... siblings) {
        this.entry.setSiblings(siblings);
        return this;
    }
    
    public ResearchEntryBuilder setStages(final ResearchStage... stages) {
        this.entry.setStages(stages);
        return this;
    }
    
    public ResearchEntry buildAndRegister() {
        if (this.entry == null) {
            throw new IllegalStateException("Already built!");
        }
        final ResearchEntry re = this.entry;
        this.entry = null;
        KnowledgeTAR.addResearchToCategory(re);
        return re;
    }
}
