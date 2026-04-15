// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.client.resources.I18n;
import vazkii.botania.common.core.helper.ItemNBTHelper;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public final class TooltipHandler
{
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public static void onTooltipEvent(final ItemTooltipEvent event) {
        if (event.getItemStack().func_77942_o() && ItemNBTHelper.getBoolean(event.getItemStack(), "Botania_keepIvy", false)) {
            event.getToolTip().add(I18n.func_135052_a("botaniamisc.hasKeepIvy", new Object[0]));
        }
    }
}
