// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.book;

import net.minecraft.client.gui.FontRenderer;
import com.buuz135.industrial.api.book.gui.GUIBookBase;

public interface IPage
{
    void drawScreenPre(final CategoryEntry p0, final GUIBookBase p1, final int p2, final int p3, final float p4, final FontRenderer p5);
    
    void drawScreen(final CategoryEntry p0, final GUIBookBase p1, final int p2, final int p3, final float p4, final FontRenderer p5);
    
    void drawScreenPost(final CategoryEntry p0, final GUIBookBase p1, final int p2, final int p3, final float p4, final FontRenderer p5);
}
