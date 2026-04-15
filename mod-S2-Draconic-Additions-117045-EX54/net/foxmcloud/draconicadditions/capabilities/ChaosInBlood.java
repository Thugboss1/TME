// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.capabilities;

public class ChaosInBlood implements IChaosInBlood
{
    private float chaosInBlood;
    private float chaosInBloodLast;
    private final float maxChaosInBlood = 20.0f;
    
    public ChaosInBlood() {
        this.chaosInBlood = 0.0f;
        this.chaosInBloodLast = 0.0f;
    }
    
    @Override
    public float getChaos() {
        return this.chaosInBlood;
    }
    
    @Override
    public float getLastChaos() {
        return this.chaosInBloodLast;
    }
    
    @Override
    public boolean hasChaos() {
        return this.chaosInBlood > 0.0f;
    }
    
    @Override
    public boolean hadChaosLastUpdate() {
        final boolean hadChaos = this.chaosInBloodLast > 0.0f;
        this.chaosInBloodLast = this.chaosInBlood;
        return hadChaos;
    }
    
    @Override
    public float addChaos(final float chaos) {
        this.chaosInBloodLast = this.chaosInBlood;
        final float chaosToAdd = Math.min(20.0f - this.chaosInBlood, chaos);
        this.chaosInBlood += chaosToAdd;
        return chaos - chaosToAdd;
    }
    
    @Override
    public float removeChaos(final float chaos) {
        this.chaosInBloodLast = this.chaosInBlood;
        final float chaosToRemove = Math.min(this.chaosInBlood, chaos);
        this.chaosInBlood -= chaosToRemove;
        return chaosToRemove;
    }
    
    @Override
    public void setChaos(final float chaos) {
        this.chaosInBloodLast = this.chaosInBlood;
        final float chaosToSet = Math.min(20.0f, chaos);
        this.chaosInBlood = chaosToSet;
    }
}
