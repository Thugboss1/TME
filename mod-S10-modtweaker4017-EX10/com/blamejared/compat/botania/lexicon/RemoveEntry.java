// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.lexicon;

import vazkii.botania.api.BotaniaAPI;
import crafttweaker.CraftTweakerAPI;
import com.blamejared.compat.botania.BotaniaHelper;
import vazkii.botania.api.lexicon.LexiconEntry;
import crafttweaker.IAction;

public class RemoveEntry implements IAction
{
    private LexiconEntry lexEntry;
    private final String entry;
    
    public RemoveEntry(final String entry) {
        this.entry = entry;
    }
    
    public void apply() {
        this.lexEntry = BotaniaHelper.findEntry(this.entry);
        if (this.lexEntry == null) {
            CraftTweakerAPI.getLogger().logError("Cannot find lexicon entry " + this.entry);
            return;
        }
        this.lexEntry.category.entries.remove(this.lexEntry);
        BotaniaAPI.getAllEntries().remove(this.lexEntry);
        CraftTweakerAPI.getLogger().logInfo("Removing Lexicon entry: " + this.lexEntry.getUnlocalizedName());
    }
    
    public String describe() {
        return "Attempting to remove Lexicon entry " + this.entry;
    }
}
