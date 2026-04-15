// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import vazkii.botania.common.lexicon.page.PageTutorial;
import vazkii.botania.api.lexicon.LexiconPage;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import vazkii.botania.api.BotaniaAPI;

public class TutLexiconEntry extends BasicLexiconEntry
{
    public TutLexiconEntry() {
        super("tutorial", BotaniaAPI.categoryBasics);
        this.setPriority();
        this.setIcon(new ItemStack(Items.field_151122_aG));
        this.setLexiconPages(new PageTutorial("0"));
    }
}
