// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.potion.PotionEffect;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.MathHelper;
import net.minecraft.init.MobEffects;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import artifacts.common.init.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingFallEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public abstract class BaubleLuckyHorseshoe
{
    @SubscribeEvent
    public static void onLivingFall(final LivingFallEvent event) {
        if (event.getEntity() instanceof EntityPlayer && BaublesApi.isBaubleEquipped((EntityPlayer)event.getEntity(), (Item)ModItems.LUCKY_HORSESHOE) != -1) {
            if (event.getDistance() > 5.0f) {
                final PotionEffect potioneffect = event.getEntityLiving().func_70660_b(MobEffects.field_76430_j);
                final float f = (potioneffect == null) ? 0.0f : ((float)(potioneffect.func_76458_c() + 1));
                final int i = MathHelper.func_76123_f((event.getDistance() - 3.0f - f) * event.getDamageMultiplier());
                if (i > 0) {
                    event.getEntity().func_184185_a(SoundEvents.field_187545_bE, 1.0f, 1.0f);
                }
            }
            event.setCanceled(true);
        }
    }
}
