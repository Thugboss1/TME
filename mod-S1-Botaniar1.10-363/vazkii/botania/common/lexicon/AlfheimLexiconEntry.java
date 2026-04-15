// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.lexicon.LexiconCategory;

public class AlfheimLexiconEntry extends BasicLexiconEntry
{
    public AlfheimLexiconEntry(final String unlocalizedName, final LexiconCategory category) {
        super(unlocalizedName, category);
        this.setKnowledgeType(BotaniaAPI.elvenKnowledge);
    }
}
