// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.item;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import baubles.api.BaublesApi;
import artifacts.common.init.ModItems;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber
public abstract class BaubleDrinkingHat
{
    @SubscribeEvent
    public static void onItemUseStart(final LivingEntityUseItemEvent.Start event) {
        if (event.getEntityLiving() instanceof EntityPlayer && BaublesApi.isBaubleEquipped((EntityPlayer)event.getEntityLiving(), (Item)ModItems.DRINKING_HAT) != -1 && event.getItem().func_77975_n() == EnumAction.DRINK) {
            event.setDuration(event.getDuration() / 4);
        }
    }
}
