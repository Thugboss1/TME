// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import artifacts.common.init.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingKnockBackEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public abstract class BaubleCobaltShield
{
    @SubscribeEvent
    public static void onLivingKnockback(final LivingKnockBackEvent event) {
        if (event.getEntity() instanceof EntityPlayer && BaublesApi.isBaubleEquipped((EntityPlayer)event.getEntity(), (Item)ModItems.COBALT_SHIELD) != -1) {
            event.setCanceled(true);
        }
    }
}
