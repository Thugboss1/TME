// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.handlers;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import com.google.common.base.Strings;
import mcp.mobius.waila.config.FormattingConfig;
import mcp.mobius.waila.utils.ModIdentification;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = "waila", value = { Side.CLIENT })
public class VanillaTooltipHandler
{
    @SubscribeEvent
    public static void tooltipEvent(final ItemTooltipEvent event) {
        final String canonicalName = ModIdentification.nameFromStack(event.getItemStack());
        if (!Strings.isNullOrEmpty(FormattingConfig.modNameFormat) && !Strings.isNullOrEmpty(canonicalName)) {
            event.getToolTip().add(String.format(FormattingConfig.modNameFormat, canonicalName));
        }
    }
}
