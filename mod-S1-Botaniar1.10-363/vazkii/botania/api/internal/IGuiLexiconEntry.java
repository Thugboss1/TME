// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.internal;

import net.minecraft.client.gui.GuiButton;
import java.util.List;
import vazkii.botania.api.lexicon.LexiconEntry;

public interface IGuiLexiconEntry
{
    LexiconEntry getEntry();
    
    int getPageOn();
    
    int getLeft();
    
    int getTop();
    
    int getWidth();
    
    int getHeight();
    
    float getZLevel();
    
    List<GuiButton> getButtonList();
    
    float getElapsedTicks();
    
    float getPartialTicks();
    
    float getTickDelta();
}
