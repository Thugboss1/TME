// 
// Decompiled by Procyon v0.6.0
// 

package thecodex6824.thaumicaugmentation.api.util;

import thaumcraft.api.casters.FocusPackage;

public class FocusWrapper
{
    protected FocusPackage focus;
    protected int cooldown;
    protected float cost;
    protected float originalPower;
    protected int originalCooldown;
    protected float originalCost;
    
    public FocusWrapper(final FocusPackage f, final int cooldownTicks, final float visCost) {
        this.focus = f;
        this.cooldown = cooldownTicks;
        this.cost = visCost;
        this.originalPower = this.getFocusPower();
        this.originalCooldown = this.getCooldown();
        this.originalCost = this.getVisCost();
    }
    
    public float getFocusPower() {
        return FocusUtils.getPackagePower(this.focus);
    }
    
    public void setFocusPower(final float newPower) {
        FocusUtils.setPackagePower(this.focus, newPower);
    }
    
    public int getCooldown() {
        return this.cooldown;
    }
    
    public void setCooldown(final int newCooldown) {
        this.cooldown = newCooldown;
    }
    
    public float getVisCost() {
        return this.cost;
    }
    
    public void setVisCost(final float newCost) {
        this.cost = newCost;
    }
    
    public FocusPackage getFocus() {
        return this.focus;
    }
    
    public float getOriginalFocusPower() {
        return this.originalPower;
    }
    
    public int getOriginalCooldown() {
        return this.originalCooldown;
    }
    
    public float getOriginalVisCost() {
        return this.originalCost;
    }
}
