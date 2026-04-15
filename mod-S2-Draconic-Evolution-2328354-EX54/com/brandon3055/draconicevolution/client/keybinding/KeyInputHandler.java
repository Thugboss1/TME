// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.keybinding;

import com.brandon3055.draconicevolution.network.ccnetwork.PacketDispatcher;
import com.brandon3055.brandonscore.handlers.HandHelper;
import net.minecraft.client.gui.GuiScreen;
import com.brandon3055.draconicevolution.client.gui.toolconfig.GuiToolConfig;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.network.PacketDislocator;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import com.brandon3055.draconicevolution.network.PacketPlaceItem;
import com.brandon3055.draconicevolution.DraconicEvolution;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.InputEvent;

public class KeyInputHandler
{
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onKeyInput(final InputEvent.KeyInputEvent event) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        this.onInput(player);
    }
    
    private void handlePlaceItemKey() {
        final RayTraceResult mop = Minecraft.func_71410_x().field_71476_x;
        if (mop != null && mop.field_72313_a == RayTraceResult.Type.BLOCK) {
            DraconicEvolution.network.sendToServer((IMessage)new PacketPlaceItem());
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent
    public void onMouseInput(final MouseEvent event) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player == null) {
            return;
        }
        this.onInput(player);
        final int change = event.getDwheel();
        if (change == 0 || !player.func_70093_af()) {
            return;
        }
        final ItemStack item = player.field_71071_by.func_70301_a(player.field_71071_by.field_70461_c);
        if (item.func_77973_b() == DEFeatures.dislocatorAdvanced) {
            event.setCanceled(true);
            DraconicEvolution.network.sendToServer((IMessage)new PacketDislocator(9, (change < 0) ? -1 : 1, false));
        }
    }
    
    private void onInput(final EntityPlayer player) {
        if (KeyBindings.placeItem.func_151468_f()) {
            this.handlePlaceItemKey();
        }
        else if (KeyBindings.toolConfig.func_151468_f()) {
            Minecraft.func_71410_x().func_147108_a((GuiScreen)new GuiToolConfig(player));
        }
        else if (KeyBindings.toolProfileChange.func_151468_f() && HandHelper.getMainFirst(player) != null) {
            PacketDispatcher.dispatchToolProfileChange(false);
        }
        else if (KeyBindings.toggleFlight.func_151468_f()) {
            if (player.field_71075_bZ.field_75101_c) {
                if (player.field_71075_bZ.field_75100_b) {
                    player.field_71075_bZ.field_75100_b = false;
                    player.func_71016_p();
                }
                else {
                    player.field_71075_bZ.field_75100_b = true;
                    if (player.field_70122_E) {
                        player.func_70107_b(player.field_70165_t, player.field_70163_u + 0.05, player.field_70161_v);
                        player.field_70181_x = 0.0;
                    }
                    player.func_71016_p();
                }
            }
        }
        else if (KeyBindings.toggleDislocator.func_151468_f()) {
            PacketDispatcher.dispatchToggleDislocators();
        }
        else if (KeyBindings.armorProfileChange.func_151468_f()) {
            PacketDispatcher.dispatchToolProfileChange(true);
        }
        else if (KeyBindings.cycleDigAOE.func_151468_f()) {
            PacketDispatcher.dispatchCycleDigAOE(player.func_70093_af());
        }
        else if (KeyBindings.cycleAttackAOE.func_151468_f()) {
            PacketDispatcher.dispatchCycleAttackAOE(player.func_70093_af());
        }
        else if (KeyBindings.toggleShields.func_151468_f()) {
            PacketDispatcher.dispatchToggleShields();
        }
    }
    
    private int previouseSlot(final int i, final int c) {
        if (c > 0 && c < 8) {
            return c + i;
        }
        if (c == 0 && i < 0) {
            return 8;
        }
        if (c == 8 && i > 0) {
            return 0;
        }
        return c + i;
    }
}
