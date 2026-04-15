// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.lexicon;

import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.lexicon.LexiconCategory;
import crafttweaker.IAction;

public class AddCategory implements IAction
{
    private LexiconCategory category;
    
    public AddCategory(final String category) {
        this.category = new LexiconCategory(category);
    }
    
    public void apply() {
        BotaniaAPI.addCategory(this.category);
    }
    
    public String describe() {
        return "Adding Lexicon Category: " + this.category.getUnlocalizedName();
    }
}
