// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.thaumcraft.handlers.expand;

import stanhebben.zenscript.annotations.ZenMethod;
import crafttweaker.IAction;
import crafttweaker.api.item.IIngredient;
import com.blamejared.mtlib.helpers.LogHelper;
import thaumcraft.api.ThaumcraftApi;
import com.blamejared.mtlib.helpers.InputHelper;
import thaumcraft.api.aspects.AspectList;
import com.blamejared.mtlib.utils.BaseAction;
import com.blamejared.ModTweaker;
import com.blamejared.compat.thaumcraft.handlers.aspects.CTAspectStack;
import crafttweaker.api.item.IItemStack;
import crafttweaker.annotations.ZenRegister;
import crafttweaker.annotations.ModOnly;
import stanhebben.zenscript.annotations.ZenExpansion;

@ZenExpansion("crafttweaker.item.IItemStack")
@ModOnly("thaumcraft")
@ZenRegister
public class IItemAspectExpansion
{
    @ZenMethod
    public static void setAspects(final IItemStack stack, final CTAspectStack... aspects) {
        ModTweaker.LATE_ADDITIONS.add((IAction)new BaseAction("Aspects") {
            public void apply() {
                final AspectList list = new AspectList();
                for (final CTAspectStack aspect : aspects) {
                    list.add(aspect.getInternal().getInternal(), aspect.getAmount());
                }
                ThaumcraftApi.registerObjectTag(InputHelper.toStack(stack), list);
            }
            
            public String describe() {
                return "Setting aspects on item: " + LogHelper.getStackDescription((IIngredient)stack) + " to: " + this.getAspects();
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
    public static void removeAspects(final IItemStack stack, final CTAspectStack... aspects) {
        ModTweaker.LATE_REMOVALS.add((IAction)new BaseAction("Aspects") {
            public void apply() {
                final AspectList list = new AspectList(InputHelper.toStack(stack));
                for (final CTAspectStack aspect : aspects) {
                    list.remove(aspect.getInternal().getInternal());
                }
                ThaumcraftApi.registerObjectTag(InputHelper.toStack(stack), list);
            }
            
            public String describe() {
                return "Removing aspects on item: " + LogHelper.getStackDescription((IIngredient)stack) + "," + this.getAspects();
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
}
