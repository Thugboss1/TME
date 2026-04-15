// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.brew.potion;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import net.minecraftforge.common.MinecraftForge;

public class PotionSoulCross extends PotionMod
{
    public PotionSoulCross() {
        super("soulCross", false, 4670781, 0);
        MinecraftForge.EVENT_BUS.register((Object)this);
        this.func_188413_j();
    }
    
    @SubscribeEvent
    public void onEntityKill(final LivingDeathEvent event) {
        final Entity killer = event.getSource().func_76346_g();
        if (killer != null && killer instanceof EntityLivingBase) {
            final EntityLivingBase living = (EntityLivingBase)killer;
            if (this.hasEffect(living)) {
                living.func_70691_i(event.getEntityLiving().func_110138_aP() / 20.0f);
            }
        }
    }
}
