// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

public interface IDirectioned
{
    float getRotationX();
    
    float getRotationY();
    
    void setRotationX(final float p0);
    
    void setRotationY(final float p0);
    
    void commitRedirection();
}
