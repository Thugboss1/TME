// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.expand;

import java.util.Iterator;
import thaumcraft.api.internal.CommonInternals;
import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import thaumcraft.api.ThaumcraftApi;
import thaumcraft.api.aspects.AspectList;
import com.blamejared.mtlib.utils.BaseAction;
import com.blamejared.ModTweaker;
import com.blamejared.compat.thaumcraft.handlers.aspects.CTAspectStack;
import crafttweaker.api.entity.IEntityDefinition;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.entity.IEntityDefinition")
@ModOnly("thaumcraft")
@ZenRegister
public class IEntityAspectExpansion
{
    @ZenMethod
    public static void setAspects(final IEntityDefinition definition, final CTAspectStack... aspects) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new BaseAction("Aspects") {
            public void apply() {
                final AspectList list = new AspectList();
                for (final CTAspectStack aspect : aspects) {
                    list.add(aspect.getInternal().getInternal(), aspect.getAmount());
                }
                ThaumcraftApi.registerEntityTag(definition.getName(), list, new ThaumcraftApi.EntityTagsNBT[0]);
            }
            
            public String describe() {
                return "Setting aspects on item: " + definition.getId() + " to: " + this.getAspects();
            }
            
            private String getAspects() {
                final StringBuilder builder = new StringBuilder();
                for (final CTAspectStack aspect : aspects) {
                    builder.append(aspect.getInternal().getInternal().getName()).append(", ");
                }
                return builder.reverse().deleteCharAt(0).deleteCharAt(0).reverse().toString();
            }
        });
    }
    
    @ZenMethod
    public static void removeAspects(final IEntityDefinition definition, final CTAspectStack... aspects) {
        ModTweaker.LATE_REMOVALS.add((IAction)new BaseAction("Aspects") {
            public void apply() {
                final ThaumcraftApi.EntityTags tags = this.getTags();
                final AspectList list = tags.aspects;
                for (final CTAspectStack aspect : aspects) {
                    list.remove(aspect.getInternal().getInternal());
                }
                ThaumcraftApi.registerEntityTag(definition.getName(), list, new ThaumcraftApi.EntityTagsNBT[0]);
            }
            
            public String describe() {
                return "Removing aspects on item: " + definition.getId() + "," + this.getAspects();
            }
            
            private String getAspects() {
                final StringBuilder builder = new StringBuilder();
                for (final CTAspectStack aspect : aspects) {
                    builder.append(aspect.getInternal().getInternal().getName()).append(", ");
                }
                return builder.reverse().deleteCharAt(0).deleteCharAt(0).reverse().toString();
            }
            
            private ThaumcraftApi.EntityTags getTags() {
                for (final ThaumcraftApi.EntityTags tags : CommonInternals.scanEntities) {
                    if (tags.entityName.equalsIgnoreCase(definition.getName())) {
                        return tags;
                    }
                }
                return null;
            }
        });
    }
}
