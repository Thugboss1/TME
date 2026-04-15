// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.event;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.buuz135.industrial.proxy.BlockRegistry;
import net.minecraft.client.Minecraft;
import java.util.Collection;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.client.gui.GuiScreen;
import com.buuz135.industrial.tile.block.IHasAdvancedTooltip;
import net.minecraft.init.Blocks;
import net.minecraft.block.Block;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;

public class IFTooltipEvent
{
    private static String[] other;
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent(priority = EventPriority.HIGHEST)
    public void onTooltip(final ItemTooltipEvent event) {
        if (Block.func_149634_a(event.getItemStack().func_77973_b()) == Blocks.field_150350_a) {
            return;
        }
        final Block block = Block.func_149634_a(event.getItemStack().func_77973_b());
        if (block instanceof IHasAdvancedTooltip && !((IHasAdvancedTooltip)block).getTooltip(event.getItemStack()).isEmpty()) {
            if (!GuiScreen.func_146272_n()) {
                event.getToolTip().add(new TextComponentTranslation("text.industrialforegoing.tooltip.hold_shift", new Object[0]).func_150254_d());
            }
            else {
                event.getToolTip().addAll(((IHasAdvancedTooltip)block).getTooltip(event.getItemStack()));
            }
        }
        if (Minecraft.func_71410_x().field_71441_e != null && block.equals(BlockRegistry.frosterBlock)) {
            event.getToolTip().add("or \"" + IFTooltipEvent.other[(int)(Minecraft.func_71410_x().field_71441_e.func_82737_E() / 70L % IFTooltipEvent.other.length)] + "\"");
        }
    }
    
    static {
        IFTooltipEvent.other = new String[] { "Slushy Machine", "Ice Cream Maker", "DiHydrogenOxide Crystalizer", "Chillinator 9000", "Freezey McChillface", "Molecular Decelerator" };
    }
}
