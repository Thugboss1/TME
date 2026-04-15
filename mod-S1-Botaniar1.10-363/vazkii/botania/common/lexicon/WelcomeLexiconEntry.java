// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import javax.annotation.Nonnull;
import vazkii.botania.api.lexicon.LexiconEntry;
import vazkii.botania.common.lexicon.page.PageText;
import vazkii.botania.api.lexicon.LexiconPage;
import net.minecraft.item.ItemStack;
import vazkii.botania.common.item.ModItems;
import vazkii.botania.api.BotaniaAPI;

public class WelcomeLexiconEntry extends BasicLexiconEntry
{
    private static final int PAGES = 7;
    
    public WelcomeLexiconEntry() {
        super("welcome", BotaniaAPI.categoryBasics);
        this.setPriority();
        this.setIcon(new ItemStack(ModItems.cosmetic, 1, 31));
        final LexiconPage[] pages = new LexiconPage[7];
        for (int i = 0; i < 7; ++i) {
            pages[i] = new PageText("" + i);
        }
        this.setLexiconPages(pages);
    }
    
    @Override
    public int compareTo(@Nonnull final LexiconEntry o) {
        return -1;
    }
}
