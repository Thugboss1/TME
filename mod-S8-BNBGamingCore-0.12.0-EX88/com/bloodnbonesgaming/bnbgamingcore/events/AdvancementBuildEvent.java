// 
// Decompiled by Procyon v0.6.0
// 

package com.bloodnbonesgaming.bnbgamingcore.events;

import net.minecraft.advancements.AdvancementList;
import net.minecraft.advancements.Advancement;
import net.minecraft.util.ResourceLocation;
import java.util.Map;
import net.minecraftforge.fml.common.eventhandler.Event;

public class AdvancementBuildEvent extends Event
{
    protected AdvancementBuildEvent() {
    }
    
    public static class Pre extends AdvancementBuildEvent
    {
        private final Map<ResourceLocation, Advancement.Builder> advancementMap;
        
        public Pre(final Map<ResourceLocation, Advancement.Builder> advancementMap) {
            this.advancementMap = advancementMap;
        }
        
        public Map<ResourceLocation, Advancement.Builder> getAdvancementMap() {
            return this.advancementMap;
        }
    }
    
    public static class Post extends AdvancementBuildEvent
    {
        private final AdvancementList advancementList;
        
        public Post(final AdvancementList advancementList) {
            this.advancementList = advancementList;
        }
        
        public AdvancementList getAdvancementList() {
            return this.advancementList;
        }
    }
}
