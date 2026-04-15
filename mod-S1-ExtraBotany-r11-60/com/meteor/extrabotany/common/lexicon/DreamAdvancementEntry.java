// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.lexicon;

import com.meteor.extrabotany.api.ExtraBotanyAPI;
import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.lexicon.LexiconCategory;
import vazkii.botania.common.lexicon.RelicLexiconEntry;

public class DreamAdvancementEntry extends RelicLexiconEntry
{
    public DreamAdvancementEntry(final String unlocalizedName, final LexiconCategory category, final String name) {
        super(unlocalizedName, category, new ResourceLocation("extrabotany", "main/" + name));
        this.setKnowledgeType(ExtraBotanyAPI.dreamKnowledge);
    }
}
