// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import vazkii.botania.api.lexicon.LexiconCategory;
import vazkii.botania.api.lexicon.IAddonEntry;

public class CompatLexiconEntry extends BasicLexiconEntry implements IAddonEntry
{
    final String mod;
    
    public CompatLexiconEntry(final String unlocalizedName, final LexiconCategory category, final String mod) {
        super(unlocalizedName, category);
        this.mod = mod;
    }
    
    @Override
    public String getSubtitle() {
        return "[Botania x " + this.mod + "]";
    }
}
