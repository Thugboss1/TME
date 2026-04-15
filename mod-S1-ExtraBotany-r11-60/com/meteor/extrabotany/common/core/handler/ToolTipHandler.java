// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.Item;
import net.minecraft.client.resources.I18n;
import vazkii.botania.api.mana.IManaItem;
import com.meteor.extrabotany.common.core.config.ConfigHandler;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

public class ToolTipHandler
{
    @SubscribeEvent
    public void onItemTooltip(final ItemTooltipEvent e) {
        final Item item = e.getItemStack().func_77973_b();
        if (ConfigHandler.ENABLE_TOOLTIP && item instanceof IManaItem) {
            final IManaItem manaitem = (IManaItem)item;
            e.getToolTip().add("Mana:" + manaitem.getMana(e.getItemStack()) + "/" + manaitem.getMaxMana(e.getItemStack()));
        }
        if (item.func_77657_g(e.getItemStack()).indexOf("managenerator") != -1 && !ConfigHandler.DISABLE_MANAGENERATOR) {
            e.getToolTip().add(I18n.func_135052_a("extrabotanymisc.disabledblock", new Object[0]));
        }
        else if (item.func_77657_g(e.getItemStack()).indexOf("manaliquefaction") != -1 && !ConfigHandler.DISABLE_MANALIQUEFICATION) {
            e.getToolTip().add(I18n.func_135052_a("extrabotanymisc.disabledblock", new Object[0]));
        }
    }
}
