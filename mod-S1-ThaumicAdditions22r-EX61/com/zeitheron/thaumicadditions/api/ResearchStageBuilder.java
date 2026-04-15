// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api;

import thaumcraft.common.lib.research.ResearchManager;
import net.minecraft.item.ItemStack;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.research.ResearchStage;

public class ResearchStageBuilder
{
    private ResearchStage entry;
    
    public ResearchStageBuilder() {
        this.entry = new ResearchStage();
    }
    
    public static ResearchStageBuilder start() {
        return new ResearchStageBuilder();
    }
    
    public ResearchStageBuilder setText(final String text) {
        this.entry.setText(text);
        return this;
    }
    
    public ResearchStageBuilder setRecipes(final String... recipes) {
        return this.setRecipes((ResourceLocation[])Arrays.stream(recipes).map((Function<? super String, ?>)ResourceLocation::new).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).toArray(new ResourceLocation[0]));
    }
    
    public ResearchStageBuilder setRequiredCraft(final ItemStack... items) {
        this.entry.setCraft((Object[])items);
        if (this.entry.getCraft() != null && this.entry.getCraft().length > 0) {
            final int[] refs = new int[this.entry.getCraft().length];
            int q = 0;
            for (final Object stack : this.entry.getCraft()) {
                final int code = (stack instanceof ItemStack) ? ResearchManager.createItemStackHash((ItemStack)stack) : ("oredict:" + (String)stack).hashCode();
                ResearchManager.craftingReferences.add(code);
                refs[q] = code;
                ++q;
            }
            this.entry.setCraftReference(refs);
        }
        return this;
    }
    
    public ResearchStageBuilder setRecipes(final ResourceLocation... recipes) {
        this.entry.setRecipes(recipes);
        return this;
    }
    
    public ResearchStageBuilder setWarp(final int warp) {
        this.entry.setWarp(warp);
        return this;
    }
    
    public ResearchStageBuilder setConsumedItems(final ItemStack... obtain) {
        this.entry.setObtain((Object[])obtain);
        return this;
    }
    
    public ResearchStageBuilder setCraftReference(final int... craftReference) {
        this.entry.setCraftReference(craftReference);
        return this;
    }
    
    public ResearchStageBuilder setKnow(final ResearchStage.Knowledge... know) {
        this.entry.setKnow(know);
        return this;
    }
    
    public ResearchStageBuilder setResearch(final String... research) {
        this.entry.setResearch(research);
        return this;
    }
    
    public ResearchStageBuilder setResearchIcons(final String... research) {
        this.entry.setResearchIcon(research);
        return this;
    }
    
    public ResearchStage build() {
        if (this.entry == null) {
            throw new IllegalStateException("Already built!");
        }
        final ResearchStage re = this.entry;
        this.entry = null;
        return re;
    }
}
