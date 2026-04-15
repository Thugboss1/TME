// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client;

import java.util.HashMap;
import java.util.List;
import java.util.Collections;
import com.brandon3055.brandonscore.network.PacketTickTime;
import net.minecraft.util.math.MathHelper;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.entity.Entity;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.inventory.EntityEquipmentSlot;
import com.brandon3055.brandonscore.api.IFOVModifierItem;
import net.minecraft.item.ItemStack;
import net.minecraftforge.client.event.FOVUpdateEvent;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.world.DimensionType;
import java.util.Iterator;
import com.brandon3055.brandonscore.utils.Utils;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.GuiChat;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.brandonscore.network.PacketUpdateMount;
import com.brandon3055.brandonscore.BrandonsCore;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraftforge.event.entity.EntityJoinWorldEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Collection;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Map;

public class BCClientEventHandler
{
    private static int remountTicksRemaining;
    private static int remountEntityID;
    private static int debugTimeout;
    private static Map<Integer, Integer[]> dimTickTimes;
    private static Integer[] overallTickTime;
    private static int renderIndex;
    private static LinkedList<Integer> sortingOrder;
    public static int elapsedTicks;
    private static Comparator<Integer> sorter;
    
    @SubscribeEvent
    public void tickEnd(final TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) {
            return;
        }
        ++BCClientEventHandler.elapsedTicks;
        if (Minecraft.func_71410_x().func_147113_T()) {
            return;
        }
        if (BCClientEventHandler.debugTimeout > 0) {
            --BCClientEventHandler.debugTimeout;
        }
        if (BCClientEventHandler.elapsedTicks % 100 == 0 && BCClientEventHandler.debugTimeout > 0) {
            BCClientEventHandler.sortingOrder.clear();
            BCClientEventHandler.sortingOrder.addAll(BCClientEventHandler.dimTickTimes.keySet());
            BCClientEventHandler.sortingOrder.sort(BCClientEventHandler.sorter);
        }
    }
    
    @SubscribeEvent
    public void joinWorld(final EntityJoinWorldEvent event) {
        if (event.getEntity() instanceof EntityPlayerSP) {
            BrandonsCore.network.sendToServer((IMessage)new PacketUpdateMount(0));
        }
    }
    
    @SubscribeEvent
    public void renderScreen(final RenderGameOverlayEvent.Post event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL || BCClientEventHandler.debugTimeout <= 0 || Minecraft.func_71410_x().field_71462_r instanceof GuiChat) {
            return;
        }
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, 0.0f, 600.0f);
        this.renderGraph(220, 0, event.getResolution().func_78326_a(), event.getResolution().func_78328_b(), BCClientEventHandler.overallTickTime, "Overall");
        int i = 0;
        for (final Integer dim : BCClientEventHandler.sortingOrder) {
            if (BCClientEventHandler.dimTickTimes.get(dim) != null) {
                if (!DimensionManager.isDimensionRegistered((int)dim)) {
                    continue;
                }
                final DimensionType dimensionType = DimensionManager.getProviderType((int)dim);
                this.renderGraph(0, i, event.getResolution().func_78326_a(), event.getResolution().func_78328_b(), BCClientEventHandler.dimTickTimes.get(dim), (dimensionType == null) ? dim.toString() : dimensionType.func_186065_b());
                ++i;
            }
        }
        if (BCClientEventHandler.debugTimeout < 190) {
            final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
            fontRenderer.func_175065_a("Server Stopped Sending Updates!", 0.0f, (float)(event.getResolution().func_78328_b() - 21), 16711680, true);
            fontRenderer.func_175065_a("Display will time out in " + Utils.round(BCClientEventHandler.debugTimeout / 20.0, 10.0), 0.0f, (float)(event.getResolution().func_78328_b() - 11), 16711680, true);
        }
        GlStateManager.func_179121_F();
    }
    
    @SubscribeEvent(priority = EventPriority.LOW)
    public void fovUpdate(final FOVUpdateEvent event) {
        final EntityPlayer player = event.getEntity();
        float newFOV;
        final float originalFOV = newFOV = event.getFov();
        int slotIndex = 2;
        for (final ItemStack stack : player.field_71071_by.field_70460_b) {
            if (!stack.func_190926_b() && stack.func_77973_b() instanceof IFOVModifierItem) {
                newFOV = ((IFOVModifierItem)stack.func_77973_b()).getNewFOV(player, stack, newFOV, originalFOV, EntityEquipmentSlot.values()[slotIndex]);
            }
            ++slotIndex;
        }
        ItemStack stack2 = player.func_184592_cb();
        if (!stack2.func_190926_b() && stack2.func_77973_b() instanceof IFOVModifierItem) {
            newFOV = ((IFOVModifierItem)stack2.func_77973_b()).getNewFOV(player, stack2, newFOV, originalFOV, EntityEquipmentSlot.OFFHAND);
        }
        stack2 = player.func_184614_ca();
        if (!stack2.func_190926_b() && stack2.func_77973_b() instanceof IFOVModifierItem) {
            newFOV = ((IFOVModifierItem)stack2.func_77973_b()).getNewFOV(player, stack2, newFOV, originalFOV, EntityEquipmentSlot.MAINHAND);
        }
        if (newFOV != originalFOV) {
            event.setNewfov(newFOV);
        }
    }
    
    private void searchForPlayerMount() {
        if (BCClientEventHandler.remountTicksRemaining > 0) {
            final Entity e = Minecraft.func_71410_x().field_71441_e.func_73045_a(BCClientEventHandler.remountEntityID);
            if (e != null) {
                Minecraft.func_71410_x().field_71439_g.func_184220_m(e);
                LogHelperBC.info((Object)("Successfully placed player on mount after " + (500 - BCClientEventHandler.remountTicksRemaining) + " ticks"));
                BCClientEventHandler.remountTicksRemaining = 0;
                return;
            }
            --BCClientEventHandler.remountTicksRemaining;
            if (BCClientEventHandler.remountTicksRemaining == 0) {
                LogHelperBC.error((Object)"Unable to locate player mount after 500 ticks! Aborting");
                BrandonsCore.network.sendToServer((IMessage)new PacketUpdateMount(-1));
            }
        }
    }
    
    public static void tryRepositionPlayerOnMount(final int id) {
        if (BCClientEventHandler.remountTicksRemaining == 500) {
            return;
        }
        BCClientEventHandler.remountTicksRemaining = 500;
        BCClientEventHandler.remountEntityID = id;
        LogHelperBC.info((Object)"Started checking for player mount");
    }
    
    private void renderGraph(final int x, final int y, final int screenWidth, final int screenHeight, final Integer[] times, final String name) {
        final int yHeight = screenHeight - 23 - y * 45;
        GuiHelper.drawColouredRect(x, yHeight - 34, 202, 32, -1442840576);
        final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
        fontRenderer.func_175065_a(name, (float)(x + 2), (float)(yHeight - 43), 16777215, true);
        GuiHelper.drawBorderedRect(x, yHeight - 34, 202, 17, 1, 1151991808, -1429418804);
        GuiHelper.drawBorderedRect(x, yHeight - 18, 202, 17, 1, 1140894208, -1429418804);
        fontRenderer.func_78276_b("50ms", x + 2, yHeight - 16, 16777215);
        fontRenderer.func_78276_b("100ms", x + 2, yHeight - 32, 16777215);
        for (int i = 0; i < 200; ++i) {
            final int time = (times[i] == null) ? 0 : times[i];
            final int height = (int)(time / 100.0 / 100.0 * 30.0);
            final int j1 = getFrameColor(MathHelper.func_76125_a(height, 0, 30), 0, 15, 30);
            GuiHelper.drawColouredRect(x + (i - BCClientEventHandler.renderIndex) % 200 + 200, yHeight - 2 - height, 1, height, j1);
        }
    }
    
    public static void handleTickPacket(final PacketTickTime packet) {
        BCClientEventHandler.debugTimeout = 200;
        ++BCClientEventHandler.renderIndex;
        BCClientEventHandler.overallTickTime[BCClientEventHandler.renderIndex % 200] = packet.overall;
        final LinkedList<Integer> dims = new LinkedList<Integer>();
        dims.addAll(BCClientEventHandler.dimTickTimes.keySet());
        for (final Integer dim : packet.tickTimes.keySet()) {
            if (!BCClientEventHandler.dimTickTimes.containsKey(dim)) {
                final Integer[] ints = new Integer[200];
                for (int i = 0; i < ints.length; ++i) {
                    ints[i] = 0;
                }
                BCClientEventHandler.dimTickTimes.put(dim, ints);
            }
            BCClientEventHandler.dimTickTimes.get(dim)[BCClientEventHandler.renderIndex % 200] = packet.tickTimes.get(dim);
            if (dims.contains(dim)) {
                dims.remove(dim);
            }
        }
        if (!dims.isEmpty()) {
            while (dims.size() > 0) {
                for (final Integer j : BCClientEventHandler.dimTickTimes.keySet()) {
                    if (dims.get(0).equals(j)) {
                        BCClientEventHandler.dimTickTimes.remove(j);
                        dims.remove(0);
                        break;
                    }
                }
            }
            BCClientEventHandler.sortingOrder.clear();
            BCClientEventHandler.sortingOrder.addAll(BCClientEventHandler.dimTickTimes.keySet());
            Collections.sort(BCClientEventHandler.sortingOrder, BCClientEventHandler.sorter);
        }
    }
    
    public static int getFrameColor(final int input, final int min, final int mid, final int max) {
        return (input < mid) ? blendColors(-16711936, -256, input / (float)mid) : blendColors(-256, -65536, (input - mid) / (float)(max - mid));
    }
    
    public static int blendColors(final int p_181553_1_, final int p_181553_2_, final float p_181553_3_) {
        final int i = p_181553_1_ >> 24 & 0xFF;
        final int j = p_181553_1_ >> 16 & 0xFF;
        final int k = p_181553_1_ >> 8 & 0xFF;
        final int l = p_181553_1_ & 0xFF;
        final int i2 = p_181553_2_ >> 24 & 0xFF;
        final int j2 = p_181553_2_ >> 16 & 0xFF;
        final int k2 = p_181553_2_ >> 8 & 0xFF;
        final int l2 = p_181553_2_ & 0xFF;
        final int i3 = MathHelper.func_76125_a((int)(i + (i2 - i) * p_181553_3_), 0, 255);
        final int j3 = MathHelper.func_76125_a((int)(j + (j2 - j) * p_181553_3_), 0, 255);
        final int k3 = MathHelper.func_76125_a((int)(k + (k2 - k) * p_181553_3_), 0, 255);
        final int l3 = MathHelper.func_76125_a((int)(l + (l2 - l) * p_181553_3_), 0, 255);
        return i3 << 24 | j3 << 16 | k3 << 8 | l3;
    }
    
    static {
        BCClientEventHandler.remountTicksRemaining = 0;
        BCClientEventHandler.remountEntityID = 0;
        BCClientEventHandler.debugTimeout = 0;
        BCClientEventHandler.dimTickTimes = new HashMap<Integer, Integer[]>();
        BCClientEventHandler.overallTickTime = new Integer[200];
        BCClientEventHandler.renderIndex = 0;
        BCClientEventHandler.sortingOrder = new LinkedList<Integer>();
        BCClientEventHandler.elapsedTicks = 0;
        BCClientEventHandler.sorter = ((value, compare) -> {
            long totalValue = 0L;
            final Integer[] array = BCClientEventHandler.dimTickTimes.get(value);
            int i = 0;
            for (int length = array.length; i < length; ++i) {
                final Integer time = array[i];
                totalValue += time;
            }
            final long totalValue2 = totalValue / 200L;
            long totalCompare = 0L;
            final Integer[] array2 = BCClientEventHandler.dimTickTimes.get(compare);
            int j = 0;
            for (int length2 = array2.length; j < length2; ++j) {
                final Integer time2 = array2[j];
                totalCompare += time2;
            }
            final long totalCompare2 = totalCompare / 200L;
            return (totalValue2 > totalCompare2) ? -1 : (totalValue2 < totalCompare2);
        });
    }
}
