// 
// Decompiled by Procyon v0.6.0
// 

package com.blamejared.compat.botania;

import vazkii.botania.api.lexicon.KnowledgeType;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.Iterator;
import java.util.List;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.lexicon.LexiconCategory;

public class BotaniaHelper
{
    public static LexiconCategory findCatagory(final String name) {
        final List<LexiconCategory> catagories = BotaniaAPI.getAllCategories();
        for (final LexiconCategory catagory : catagories) {
            if (catagory.getUnlocalizedName().equalsIgnoreCase(name)) {
                return catagory;
            }
        }
        return null;
    }
    
    public static LexiconEntry findEntry(final String name) {
        final List<LexiconEntry> entries = BotaniaAPI.getAllEntries();
        for (final LexiconEntry entry : entries) {
            if (entry.getUnlocalizedName().equalsIgnoreCase(name)) {
                return entry;
            }
        }
        return null;
    }
    
    public static KnowledgeType findKnowledgeType(final String name) {
        if (BotaniaAPI.knowledgeTypes.containsKey(name)) {
            return BotaniaAPI.knowledgeTypes.get(name);
        }
        return null;
    }
}
