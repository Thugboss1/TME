// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.mana;

public final class BurstProperties
{
    public int maxMana;
    public int ticksBeforeManaLoss;
    public float manaLossPerTick;
    public float gravity;
    public float motionModifier;
    public int color;
    
    public BurstProperties(final int maxMana, final int ticksBeforeManaLoss, final float manaLossPerTick, final float gravity, final float motionModifier, final int color) {
        this.maxMana = maxMana;
        this.ticksBeforeManaLoss = ticksBeforeManaLoss;
        this.manaLossPerTick = manaLossPerTick;
        this.gravity = gravity;
        this.motionModifier = motionModifier;
        this.color = color;
    }
}
