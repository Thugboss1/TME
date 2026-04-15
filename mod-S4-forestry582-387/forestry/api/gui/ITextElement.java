// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import forestry.api.gui.style.ITextStyle;
import java.util.Map;
import java.util.Collection;

public interface ITextElement extends IGuiElement
{
    Collection<String> getLines();
    
    ITextElement setText(final String p0);
    
    Map<ITextStyle, String> getRawLines();
}
