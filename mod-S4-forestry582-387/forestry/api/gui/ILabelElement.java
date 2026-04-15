// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import forestry.api.gui.style.ITextStyle;

public interface ILabelElement extends ITextElement
{
    ITextStyle getStyle();
    
    ILabelElement setStyle(final ITextStyle p0);
    
    String getText();
    
    ILabelElement setText(final String p0);
    
    String getRawText();
}
