// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.hunter;

public class HunterPlayerSpecialAttribute
{
    private boolean disguised;
    private int disguiseTicks;
    private int vampireNearbyTicks;
    
    public HunterPlayerSpecialAttribute() {
        this.disguised = false;
        this.disguiseTicks = 0;
        this.vampireNearbyTicks = 0;
    }
    
    public void activateDisguise() {
        this.disguised = true;
        this.disguiseTicks = 1;
    }
    
    public float getDisguiseProgress() {
        return (this.disguiseTicks > 20) ? 1.0f : (this.disguiseTicks / 20.0f);
    }
    
    public void increaseDisguiseTicks() {
        ++this.disguiseTicks;
    }
    
    public boolean isDisguised() {
        return this.disguised;
    }
    
    public void resetDisguise() {
        this.disguiseTicks = 0;
        this.disguised = false;
    }
    
    public void nearbyVampire() {
        this.vampireNearbyTicks = Math.min(20, ++this.vampireNearbyTicks);
    }
    
    public float getVampireNearbyProgress() {
        return 0.2f * (this.vampireNearbyTicks / 20.0f);
    }
    
    public boolean isVampireNearby() {
        return this.vampireNearbyTicks > 0;
    }
    
    public void resetVampireNearby() {
        this.vampireNearbyTicks = 0;
    }
}
