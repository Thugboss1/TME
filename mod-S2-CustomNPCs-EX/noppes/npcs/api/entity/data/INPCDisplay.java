// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

public interface INPCDisplay
{
    String getName();
    
    void setName(final String p0);
    
    String getTitle();
    
    void setTitle(final String p0);
    
    String getSkinUrl();
    
    void setSkinUrl(final String p0);
    
    String getSkinPlayer();
    
    void setSkinPlayer(final String p0);
    
    String getSkinTexture();
    
    void setSkinTexture(final String p0);
    
    boolean getHasLivingAnimation();
    
    void setHasLivingAnimation(final boolean p0);
    
    int getVisible();
    
    void setVisible(final int p0);
    
    int getBossbar();
    
    void setBossbar(final int p0);
    
    int getSize();
    
    void setSize(final int p0);
    
    int getTint();
    
    void setTint(final int p0);
    
    int getShowName();
    
    void setShowName(final int p0);
    
    void setCapeTexture(final String p0);
    
    String getCapeTexture();
    
    void setOverlayTexture(final String p0);
    
    String getOverlayTexture();
    
    void setModelScale(final int p0, final float p1, final float p2, final float p3);
    
    float[] getModelScale(final int p0);
    
    int getBossColor();
    
    void setBossColor(final int p0);
    
    void setModel(final String p0);
    
    String getModel();
    
    void setHasHitbox(final boolean p0);
    
    boolean getHasHitbox();
}
