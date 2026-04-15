// 
// Decompiled by Procyon v0.6.0
// 

package net.minecraftforge.client.model.pipeline;

public interface IVertexConsumer
{
    cea getVertexFormat();
    
    void setQuadTint(final int p0);
    
    void setQuadOrientation(final fa p0);
    
    void setQuadColored();
    
    void put(final int p0, final float... p1);
}
