// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.block;

public interface ITextPlane
{
    String getText();
    
    void setText(final String p0);
    
    int getRotationX();
    
    int getRotationY();
    
    int getRotationZ();
    
    void setRotationX(final int p0);
    
    void setRotationY(final int p0);
    
    void setRotationZ(final int p0);
    
    float getOffsetX();
    
    float getOffsetY();
    
    float getOffsetZ();
    
    void setOffsetX(final float p0);
    
    void setOffsetY(final float p0);
    
    void setOffsetZ(final float p0);
    
    float getScale();
    
    void setScale(final float p0);
}
