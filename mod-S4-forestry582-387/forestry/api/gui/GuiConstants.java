// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

import forestry.api.gui.style.TextStyleBuilder;
import forestry.api.gui.style.ImmutableTextStyle;
import forestry.api.gui.style.ITextStyle;

public class GuiConstants
{
    public static final ITextStyle DEFAULT_STYLE;
    public static final ITextStyle BLACK_STYLE;
    public static final ITextStyle UNICODE_STYLE;
    public static final ITextStyle UNDERLINED_STYLE;
    public static final ITextStyle BOLD_BLACK_STYLE;
    public static final ITextStyle ITALIC_BLACK_STYLE;
    
    static {
        DEFAULT_STYLE = new ImmutableTextStyle();
        BLACK_STYLE = new TextStyleBuilder().color(0).build();
        UNICODE_STYLE = new TextStyleBuilder().unicode(true).build();
        UNDERLINED_STYLE = new TextStyleBuilder().underlined(true).build();
        BOLD_BLACK_STYLE = new TextStyleBuilder(GuiConstants.BLACK_STYLE).bold(true).build();
        ITALIC_BLACK_STYLE = new TextStyleBuilder(GuiConstants.BLACK_STYLE).italic(true).build();
    }
}
