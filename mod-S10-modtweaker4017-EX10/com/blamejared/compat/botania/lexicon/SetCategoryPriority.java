// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.lexicon;

import crafttweaker.CraftTweakerAPI;
import com.blamejared.compat.botania.BotaniaHelper;
import vazkii.botania.api.lexicon.LexiconCategory;
import crafttweaker.IAction;

public class SetCategoryPriority implements IAction
{
    private LexiconCategory category;
    private int oldPriority;
    private int newPriority;
    private final String name;
    
    public SetCategoryPriority(final String name, final int priority) {
        this.name = name;
        this.newPriority = priority;
    }
    
    public void apply() {
        this.category = BotaniaHelper.findCatagory(this.name);
        if (this.category == null) {
            CraftTweakerAPI.getLogger().logError("Cannot find lexicon category " + this.name);
            return;
        }
        this.oldPriority = this.category.getSortingPriority();
        this.category.setPriority(this.newPriority);
        CraftTweakerAPI.getLogger().logInfo("Setting Lexicon Category priority: " + this.category.getUnlocalizedName());
    }
    
    public String describe() {
        return "Attempting to set the priority for Lexicon Category " + this.name + " to " + this.newPriority;
    }
}
