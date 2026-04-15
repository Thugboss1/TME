// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import vazkii.botania.api.lexicon.LexiconCategory;

public class HeadLexiconEntry extends AlfheimLexiconEntry
{
    public HeadLexiconEntry(final String unlocalizedName, final LexiconCategory category) {
        super(unlocalizedName, category);
    }
    
    @Override
    public String getWebLink() {
        return "http://heads.freshcoal.com/usernames.php";
    }
}
