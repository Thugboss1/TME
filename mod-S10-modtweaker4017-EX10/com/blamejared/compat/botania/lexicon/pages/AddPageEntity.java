// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania.lexicon.pages;

import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.common.lexicon.page.PageEntity;
import net.minecraft.entity.EntityList;
import net.minecraft.util.ResourceLocation;
import crafttweaker.CraftTweakerAPI;
import com.blamejared.compat.botania.BotaniaHelper;
import crafttweaker.IAction;

public class AddPageEntity implements IAction
{
    private String name;
    private String entry;
    private int page_number;
    private String entity;
    private int size;
    
    public AddPageEntity(final String name, final String entry, final int page_number, final String entity, final int size) {
        this.name = name;
        this.entry = entry;
        this.page_number = page_number;
        this.entity = entity;
        this.size = size;
    }
    
    public void apply() {
        final LexiconEntry lexiconEntry = BotaniaHelper.findEntry(this.entry);
        if (lexiconEntry == null) {
            CraftTweakerAPI.getLogger().logError("Cannot find lexicon entry " + this.entry);
            return;
        }
        if (this.page_number > lexiconEntry.pages.size()) {
            CraftTweakerAPI.getLogger().logError("Page Number " + this.page_number + " out of bounds for " + this.entry);
            return;
        }
        if (!EntityList.func_180125_b(new ResourceLocation(this.entity))) {
            CraftTweakerAPI.getLogger().logError("No such entity " + this.entity);
            return;
        }
        final LexiconPage page = (LexiconPage)new PageEntity(this.entity, this.entity, this.size);
        lexiconEntry.pages.add(this.page_number, page);
    }
    
    public String describe() {
        return "Adding Lexicon Page: " + this.name;
    }
}
