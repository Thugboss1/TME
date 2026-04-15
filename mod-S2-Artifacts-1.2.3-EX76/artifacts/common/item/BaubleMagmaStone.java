// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import artifacts.common.init.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.EntityDamageSourceIndirect;
import net.minecraft.util.EntityDamageSource;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public abstract class BaubleMagmaStone
{
    @SubscribeEvent
    public static void onLivingHurt(final LivingHurtEvent event) {
        if (event.getSource() instanceof EntityDamageSource && !(event.getSource() instanceof EntityDamageSourceIndirect) && !((EntityDamageSource)event.getSource()).func_180139_w() && event.getSource().func_76346_g() instanceof EntityPlayer) {
            final EntityPlayer attacker = (EntityPlayer)event.getSource().func_76346_g();
            if ((BaublesApi.isBaubleEquipped(attacker, (Item)ModItems.MAGMA_STONE) != -1 || BaublesApi.isBaubleEquipped(attacker, (Item)ModItems.FIRE_GAUNTLET) != -1) && !event.getEntity().func_70045_F()) {
                event.getEntity().func_70015_d(4);
            }
        }
    }
}
