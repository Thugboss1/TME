// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import net.minecraft.util.ResourceLocation;
import vazkii.botania.api.lexicon.LexiconCategory;

public class BLexiconCategory extends LexiconCategory
{
    public BLexiconCategory(final String unlocalizedName, final int priority) {
        super("botania.category." + unlocalizedName);
        this.setIcon(new ResourceLocation("botania:textures/gui/categories/" + unlocalizedName + ".png"));
        this.setPriority(priority);
    }
}
