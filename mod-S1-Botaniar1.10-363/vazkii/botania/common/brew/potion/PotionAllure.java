// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.brew.potion;

import net.minecraft.entity.projectile.EntityFishHook;
import net.minecraft.entity.player.EntityPlayer;
import javax.annotation.Nonnull;
import net.minecraft.entity.EntityLivingBase;

public class PotionAllure extends PotionMod
{
    public PotionAllure() {
        super("allure", false, 13540, 5);
        this.func_188413_j();
    }
    
    public boolean func_76397_a(final int duration, final int amplifier) {
        return true;
    }
    
    public void func_76394_a(@Nonnull final EntityLivingBase living, final int amplified) {
        if (living instanceof EntityPlayer) {
            final EntityFishHook hook = ((EntityPlayer)living).field_71104_cf;
            if (hook != null) {
                hook.func_70071_h_();
            }
        }
    }
}
