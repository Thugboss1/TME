// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.lexicon;

import com.meteor.extrabotany.api.ExtraBotanyAPI;
import vazkii.botania.api.lexicon.LexiconCategory;
import vazkii.botania.common.lexicon.BasicLexiconEntry;

public class DreamLexiconEntry extends BasicLexiconEntry
{
    public DreamLexiconEntry(final String unlocalizedName, final LexiconCategory category) {
        super(unlocalizedName, category);
        this.setKnowledgeType(ExtraBotanyAPI.dreamKnowledge);
    }
}
