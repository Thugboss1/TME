// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.potion;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.util.helper.PlayerSacrificeHelper;
import net.minecraft.util.DamageSource;
import arcaratus.bloodarsenal.util.DamageSourceBleeding;
import arcaratus.bloodarsenal.core.RegistrarBloodArsenal;
import net.minecraftforge.event.entity.living.LivingEvent;
import java.util.Random;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "bloodarsenal")
public class PotionEventHandlers
{
    private static Random rand;
    
    @SubscribeEvent
    public static void onEntityUpdate(final LivingEvent.LivingUpdateEvent event) {
        final EntityLivingBase entityLiving = event.getEntityLiving();
        if (entityLiving.func_70644_a(RegistrarBloodArsenal.BLEEDING)) {
            final int amplifier = entityLiving.func_70660_b(RegistrarBloodArsenal.BLEEDING).func_76458_c();
            final int damage = PotionEventHandlers.rand.nextInt(amplifier + 1) * 2 + PotionEventHandlers.rand.nextInt(2);
            if (entityLiving.func_130014_f_().func_72820_D() % (40 / (amplifier + 1)) == 0L) {
                entityLiving.func_70097_a((DamageSource)DamageSourceBleeding.INSTANCE, (float)damage);
                entityLiving.field_70172_ad = Math.min(entityLiving.field_70172_ad, 30 / (amplifier + 1));
                entityLiving.func_70030_z();
                PlayerSacrificeHelper.findAndFillAltar(entityLiving.func_130014_f_(), entityLiving, damage * PotionEventHandlers.rand.nextInt(101), false);
            }
        }
    }
    
    static {
        PotionEventHandlers.rand = new Random();
    }
}
