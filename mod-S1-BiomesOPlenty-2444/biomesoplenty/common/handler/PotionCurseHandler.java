// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.EntityLivingBase;
import java.util.Random;
import biomesoplenty.api.potion.BOPPotions;
import net.minecraftforge.event.entity.living.LivingEvent;

public class PotionCurseHandler
{
    @SubscribeEvent
    public void onEntityUpdate(final LivingEvent.LivingUpdateEvent event) {
        if (event.getEntityLiving().func_70644_a(BOPPotions.curse)) {
            final EntityLivingBase entity = event.getEntityLiving();
            final Random rand = new Random();
            if (rand.nextInt(5) == 0) {
                entity.field_70159_w = (rand.nextDouble() - rand.nextDouble()) * (rand.nextDouble() + 0.5);
                entity.field_70179_y = (rand.nextDouble() - rand.nextDouble()) * (rand.nextDouble() + 0.5);
            }
            if (entity.func_70660_b(BOPPotions.curse).func_76459_b() == 0) {
                entity.func_184589_d(BOPPotions.curse);
            }
        }
    }
}
