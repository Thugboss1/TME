// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.event;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.item.ItemStack;
import net.minecraft.init.Items;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.init.Blocks;
import com.buuz135.industrial.IndustrialForegoing;
import net.minecraftforge.common.util.FakePlayer;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraftforge.event.world.BlockEvent;

public class SkullHandler
{
    @SubscribeEvent
    public void onBlockPlayerPlace(final BlockEvent.PlaceEvent event) {
        if (event.getPlayer().func_184812_l_()) {
            return;
        }
        if (!BlockRegistry.witherBuilderBlock.isHCWither()) {
            return;
        }
        if (event.getPlayer() instanceof FakePlayer && event.getPlayer().equals((Object)IndustrialForegoing.getFakePlayer(event.getWorld()))) {
            return;
        }
        if (!event.getPlacedBlock().func_177230_c().equals(Blocks.field_150465_bP) || Blocks.field_150465_bP.func_176201_c(event.getState()) != 1) {
            return;
        }
        event.setCanceled(true);
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onTooltip(final ItemTooltipEvent event) {
        if (!BlockRegistry.witherBuilderBlock.isHCWither()) {
            return;
        }
        if (event.getItemStack().func_77969_a(new ItemStack(Items.field_151144_bL, 1, 1))) {
            event.getToolTip().add(TextFormatting.RED + new TextComponentTranslation("text.industrialforegoing.tooltip.no_wither_skull", new Object[0]).func_150260_c());
        }
    }
}
