// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.brew.potion;

import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;

public class PotionFeatherfeet extends PotionMod
{
    public PotionFeatherfeet() {
        super("featherFeet", false, 2534911, 1);
        this.func_188413_j();
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return true;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase living, final int amplified) {
        if (living.field_70143_R > 2.5f) {
            living.field_70143_R = 2.5f;
        }
    }
}
