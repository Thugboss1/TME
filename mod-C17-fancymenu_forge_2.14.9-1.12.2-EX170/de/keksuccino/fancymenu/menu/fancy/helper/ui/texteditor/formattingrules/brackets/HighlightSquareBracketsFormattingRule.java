// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor.formattingrules.brackets;

import java.awt.Color;
import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.TextStyle;

public class HighlightSquareBracketsFormattingRule extends HighlightBracketsFormattingRuleBase
{
    protected static final TextStyle STYLE;
    
    @Override
    protected String getOpenBracketChar() {
        return "[";
    }
    
    @Override
    protected String getCloseBracketChar() {
        return "]";
    }
    
    @Override
    protected TextStyle getHighlightStyle() {
        return HighlightSquareBracketsFormattingRule.STYLE;
    }
    
    static {
        STYLE = new TextStyle().setColorRGB(new Color(252, 223, 3).getRGB());
    }
}
