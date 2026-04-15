// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.items;

public class DrinkProperties
{
    private final int healAmount;
    private final int maxItemUseDuration;
    private final float saturationModifier;
    
    public DrinkProperties(final int healAmount, final float saturationModifier, final int maxItemUseDuration) {
        this.healAmount = healAmount;
        this.saturationModifier = saturationModifier;
        this.maxItemUseDuration = maxItemUseDuration;
    }
    
    public int getHealAmount() {
        return this.healAmount;
    }
    
    public float getSaturationModifier() {
        return this.saturationModifier;
    }
    
    public int getMaxItemUseDuration() {
        return this.maxItemUseDuration;
    }
}
