// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.api;

import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Arrays;
import java.util.List;
import net.minecraft.util.ResourceLocation;
import thaumcraft.api.research.ResearchAddendum;

public class ResearchAddendumBuilder
{
    private ResearchAddendum entry;
    
    public ResearchAddendumBuilder() {
        this.entry = new ResearchAddendum();
    }
    
    public static ResearchAddendumBuilder start() {
        return new ResearchAddendumBuilder();
    }
    
    public ResearchAddendumBuilder setText(final String text) {
        this.entry.setText(text);
        return this;
    }
    
    public ResearchAddendumBuilder setRecipes(final String... recipes) {
        return this.setRecipes((ResourceLocation[])Arrays.stream(recipes).map((Function<? super String, ?>)ResourceLocation::new).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()).toArray(new ResourceLocation[0]));
    }
    
    public ResearchAddendumBuilder setRecipes(final ResourceLocation... recipes) {
        this.entry.setRecipes(recipes);
        return this;
    }
    
    public ResearchAddendumBuilder setResearch(final String... research) {
        this.entry.setResearch(research);
        return this;
    }
    
    public ResearchAddendum build() {
        if (this.entry == null) {
            throw new IllegalStateException("Already built!");
        }
        final ResearchAddendum re = this.entry;
        this.entry = null;
        return re;
    }
}
