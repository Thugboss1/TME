// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.api.entity.data;

public interface INPCRanged
{
    int getStrength();
    
    void setStrength(final int p0);
    
    int getSpeed();
    
    void setSpeed(final int p0);
    
    int getBurst();
    
    void setBurst(final int p0);
    
    int getBurstDelay();
    
    void setBurstDelay(final int p0);
    
    int getKnockback();
    
    void setKnockback(final int p0);
    
    int getSize();
    
    void setSize(final int p0);
    
    boolean getRender3D();
    
    void setRender3D(final boolean p0);
    
    boolean getSpins();
    
    void setSpins(final boolean p0);
    
    boolean getSticks();
    
    void setSticks(final boolean p0);
    
    boolean getHasGravity();
    
    void setHasGravity(final boolean p0);
    
    boolean getAccelerate();
    
    void setAccelerate(final boolean p0);
    
    int getExplodeSize();
    
    void setExplodeSize(final int p0);
    
    int getEffectType();
    
    int getEffectTime();
    
    int getEffectStrength();
    
    void setEffect(final int p0, final int p1, final int p2);
    
    boolean getGlows();
    
    void setGlows(final boolean p0);
    
    int getParticle();
    
    void setParticle(final int p0);
    
    String getSound(final int p0);
    
    void setSound(final int p0, final String p1);
    
    int getShotCount();
    
    void setShotCount(final int p0);
    
    boolean getHasAimAnimation();
    
    void setHasAimAnimation(final boolean p0);
    
    int getAccuracy();
    
    void setAccuracy(final int p0);
    
    int getRange();
    
    void setRange(final int p0);
    
    int getDelayMin();
    
    int getDelayMax();
    
    int getDelayRNG();
    
    void setDelay(final int p0, final int p1);
    
    int getFireType();
    
    void setFireType(final int p0);
    
    int getMeleeRange();
    
    void setMeleeRange(final int p0);
}
