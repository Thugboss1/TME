// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol;

import com.google.common.collect.Lists;
import java.util.Iterator;
import net.minecraft.client.renderer.tileentity.TileEntityRendererDispatcher;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import com.zuxelus.energycontrol.network.ChannelHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.item.ItemStack;
import net.minecraft.block.Block;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraft.tileentity.TileEntity;
import java.util.List;

public class ClientTickHandler
{
    public static final ClientTickHandler instance;
    public static List<TileEntity> holo_panels;
    public static boolean altPressed;
    
    @SubscribeEvent
    public void onItemTooltip(final ItemTooltipEvent event) {
        if (EnergyControl.oreHelper == null || !EnergyControlConfig.showOreInfo) {
            return;
        }
        final ItemStack stack = event.getItemStack();
        if (stack.func_190926_b()) {
            return;
        }
        final OreHelper ore = EnergyControl.oreHelper.get(OreHelper.getId(Block.func_149634_a(stack.func_77973_b()), stack.func_77952_i()));
        if (ore != null) {
            event.getToolTip().add(1, ore.getDescription());
        }
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            return;
        }
        final boolean alt = GuiScreen.func_175283_s();
        if (ClientTickHandler.altPressed != alt) {
            ClientTickHandler.altPressed = alt;
            if (Minecraft.func_71410_x().func_147114_u() != null) {
                ChannelHandler.updateSeverKeys(alt);
            }
        }
    }
    
    @SubscribeEvent
    public void render(final RenderWorldLastEvent event) {
        TileEntityRendererDispatcher.field_147556_a.preDrawBatch();
        for (final TileEntity te : ClientTickHandler.holo_panels) {
            TileEntityRendererDispatcher.field_147556_a.func_180546_a(te, -1.0f, -1);
        }
        TileEntityRendererDispatcher.field_147556_a.drawBatch(0);
        ClientTickHandler.holo_panels.clear();
    }
    
    static {
        instance = new ClientTickHandler();
        ClientTickHandler.holo_panels = Lists.newArrayList();
    }
}
