// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.interfaces.pushbox;

import net.minecraft.potion.Potion;
import java.util.Iterator;
import java.util.Collection;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.potion.PotionEffect;
import net.minecraft.client.Minecraft;

public class PotionEffectsPushBox extends PushBox implements IPotionEffectsPushBox
{
    private boolean hasNegative;
    
    public PotionEffectsPushBox() {
        super(0, 0, 0, 0, 1.0f, 0.0f, 53);
    }
    
    @Override
    public int getX(final int width, final int height) {
        return super.getX(width, height) - this.getW(width, height);
    }
    
    @Override
    public void update() {
        super.update();
        this.hasNegative = false;
        this.w = calculatePotionDisplayWidth(this);
        this.h = (this.hasNegative ? 53 : 27);
    }
    
    @Override
    public void postUpdate() {
        super.postUpdate();
        this.active = false;
    }
    
    protected static int calculatePotionDisplayWidth(final IPotionEffectsPushBox potionEffectBox) {
        final Minecraft mc = Minecraft.func_71410_x();
        final EntityPlayer player = (EntityPlayer)mc.field_71439_g;
        final Collection<PotionEffect> collection = player.func_70651_bq();
        if (collection == null || collection.isEmpty()) {
            return 0;
        }
        int positiveCount = 0;
        int negativeCount = 0;
        for (final PotionEffect effectInstance : collection) {
            final Potion effect = effectInstance.func_188419_a();
            if (effect == null) {
                continue;
            }
            if (!effect.shouldRenderHUD(effectInstance)) {
                continue;
            }
            if (!effectInstance.func_188418_e()) {
                continue;
            }
            if (!effect.func_188408_i()) {
                potionEffectBox.setHasNegative(true);
                ++negativeCount;
            }
            else {
                ++positiveCount;
            }
        }
        if (positiveCount + negativeCount == 0) {
            return 0;
        }
        return Math.max(positiveCount, negativeCount) * 25 + 1;
    }
    
    @Override
    public void setHasNegative(final boolean b) {
        this.hasNegative = b;
    }
}
