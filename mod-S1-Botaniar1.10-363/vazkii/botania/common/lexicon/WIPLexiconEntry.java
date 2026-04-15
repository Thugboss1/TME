// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import vazkii.botania.api.lexicon.LexiconCategory;
import vazkii.botania.api.lexicon.IAddonEntry;

public class WIPLexiconEntry extends BasicLexiconEntry implements IAddonEntry
{
    public WIPLexiconEntry(final String unlocalizedName, final LexiconCategory category) {
        super(unlocalizedName, category);
    }
    
    @Override
    public String getSubtitle() {
        return "botania.gui.lexicon.wip";
    }
}
