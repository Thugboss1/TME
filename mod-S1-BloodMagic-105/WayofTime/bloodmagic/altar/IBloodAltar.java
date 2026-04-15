// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.altar;

public interface IBloodAltar
{
    int getCapacity();
    
    int getCurrentBlood();
    
    AltarTier getTier();
    
    int getProgress();
    
    float getSacrificeMultiplier();
    
    float getSelfSacrificeMultiplier();
    
    float getOrbMultiplier();
    
    float getDislocationMultiplier();
    
    float getConsumptionMultiplier();
    
    float getConsumptionRate();
    
    int getChargingRate();
    
    int getChargingFrequency();
    
    int getTotalCharge();
    
    int getLiquidRequired();
    
    int getBufferCapacity();
    
    void sacrificialDaggerCall(final int p0, final boolean p1);
    
    void startCycle();
    
    void checkTier();
    
    boolean isActive();
    
    void setActive();
    
    int fillMainTank(final int p0);
    
    void requestPauseAfterCrafting(final int p0);
}
