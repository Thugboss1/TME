// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.potion;

public class PotionCurse extends BOPPotion
{
    public PotionCurse() {
        super(true, 304618, 0, 0);
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return duration >= 3;
    }
}
