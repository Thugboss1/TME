// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import javax.annotation.Nonnull;
import vazkii.botania.api.lexicon.ITwoNamedPage;
import vazkii.botania.api.lexicon.LexiconPage;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.lexicon.LexiconCategory;
import vazkii.botania.api.lexicon.LexiconEntry;

public class BasicLexiconEntry extends LexiconEntry
{
    public BasicLexiconEntry(final String unlocalizedName, final LexiconCategory category) {
        super(unlocalizedName, category);
        BotaniaAPI.addEntry(this, category);
    }
    
    @Override
    public LexiconEntry setLexiconPages(final LexiconPage... pages) {
        for (final LexiconPage page : pages) {
            page.unlocalizedName = "botania.page." + this.getLazyUnlocalizedName() + page.unlocalizedName;
            if (page instanceof ITwoNamedPage) {
                final ITwoNamedPage dou = (ITwoNamedPage)page;
                dou.setSecondUnlocalizedName("botania.page." + this.getLazyUnlocalizedName() + dou.getSecondUnlocalizedName());
            }
        }
        return super.setLexiconPages(pages);
    }
    
    @Override
    public String getUnlocalizedName() {
        return "botania.entry." + super.getUnlocalizedName();
    }
    
    @Override
    public String getTagline() {
        return "botania.tagline." + super.getUnlocalizedName();
    }
    
    public String getLazyUnlocalizedName() {
        return super.getUnlocalizedName();
    }
    
    @Override
    public String getWebLink() {
        return "http://botaniamod.net/lexicon.php#" + this.unlocalizedName;
    }
    
    @Override
    public int compareTo(@Nonnull final LexiconEntry o) {
        return (o instanceof WelcomeLexiconEntry) ? 1 : super.compareTo(o);
    }
}
