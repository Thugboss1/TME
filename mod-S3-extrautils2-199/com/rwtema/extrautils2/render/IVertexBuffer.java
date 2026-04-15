// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.render;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import com.rwtema.extrautils2.compatibility.CompatClientHelper;
import net.minecraft.client.renderer.Tessellator;

public interface IVertexBuffer
{
    default IVertexBuffer getVertexBuffer(final Tessellator tessellator) {
        return CompatClientHelper.wrap(tessellator.func_178180_c());
    }
    
    void sortVertexData(final float p0, final float p1, final float p2);
    
    void reset();
    
    void begin(final int p0, final VertexFormat p1);
    
    IVertexBuffer tex(final double p0, final double p1);
    
    IVertexBuffer lightmap(final int p0, final int p1);
    
    void putBrightness4(final int p0, final int p1, final int p2, final int p3);
    
    void putPosition(final double p0, final double p1, final double p2);
    
    int getColorIndex(final int p0);
    
    void putColorMultiplier(final float p0, final float p1, final float p2, final int p3);
    
    void putColorRGB_F(final float p0, final float p1, final float p2, final int p3);
    
    void putColorRGBA(final int p0, final int p1, final int p2, final int p3);
    
    void noColor();
    
    IVertexBuffer color(final float p0, final float p1, final float p2, final float p3);
    
    IVertexBuffer color(final int p0, final int p1, final int p2, final int p3);
    
    void addVertexData(final int[] p0);
    
    void endVertex();
    
    IVertexBuffer pos(final double p0, final double p1, final double p2);
    
    void putNormal(final float p0, final float p1, final float p2);
    
    IVertexBuffer normal(final float p0, final float p1, final float p2);
    
    void setTranslation(final double p0, final double p1, final double p2);
    
    void finishDrawing();
    
    ByteBuffer getByteBuffer();
    
    VertexFormat getVertexFormat();
    
    int getVertexCount();
    
    int getDrawMode();
    
    void putColor4(final int p0);
    
    void putColorRGB_F4(final float p0, final float p1, final float p2);
    
    void putColorRGBA(final int p0, final int p1, final int p2, final int p3, final int p4);
    
    boolean isColorDisabled();
}
