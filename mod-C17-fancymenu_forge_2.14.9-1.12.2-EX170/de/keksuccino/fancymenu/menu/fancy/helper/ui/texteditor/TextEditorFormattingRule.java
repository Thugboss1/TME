// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.menu.fancy.helper.ui.texteditor;

import de.keksuccino.fancymenu.menu.fancy.helper.ui.compat.TextStyle;

public abstract class TextEditorFormattingRule
{
    public abstract void resetRule(final TextEditorScreen p0);
    
    public abstract TextStyle getStyle(final char p0, final int p1, final int p2, final TextEditorLine p3, final int p4, final TextEditorScreen p5);
}
