// 
// Decompiled by Procyon v0.6.0
// 

package cofh.core.render.font;

import cofh.core.render.FontRendererCore;

public interface ICustomCharRenderer
{
    float renderChar(final char p0, final boolean p1, final float p2, final float p3, final FontRendererCore p4);
    
    int getCharWidth(final char p0, final FontRendererCore p1);
}
