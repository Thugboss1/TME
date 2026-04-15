// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.lexicon;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.client.core.handler.PersistentVariableHelper;
import vazkii.botania.api.lexicon.LexiconCategory;

public class DogLexiconEntry extends BasicLexiconEntry
{
    public DogLexiconEntry(final String unlocalizedName, final LexiconCategory category) {
        super(unlocalizedName, category);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public boolean isVisible() {
        return !PersistentVariableHelper.dog;
    }
}
