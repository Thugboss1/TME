// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.internal;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import vazkii.botania.api.lexicon.LexiconPage;

public class DummyPage extends LexiconPage
{
    public DummyPage(final String unlocalizedName) {
        super(unlocalizedName);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderScreen(final IGuiLexiconEntry gui, final int x, final int y) {
    }
}
