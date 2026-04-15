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
public abstract class BaublePocketPiston
{
    @SubscribeEvent
    public static void onLivingKnockback(final LivingKnockBackEvent event) {
        if (event.getAttacker() instanceof EntityPlayer && BaublesApi.isBaubleEquipped((EntityPlayer)event.getAttacker(), (Item)ModItems.POCKET_PISTON) != -1) {
            event.setStrength(event.getStrength() * 2.0f);
        }
    }
}
