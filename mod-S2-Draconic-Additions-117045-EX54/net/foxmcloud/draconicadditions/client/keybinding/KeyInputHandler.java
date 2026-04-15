// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions.client.keybinding;

import net.foxmcloud.draconicadditions.network.PacketChaosInjection;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import net.foxmcloud.draconicadditions.network.PacketOverloadBelt;
import net.foxmcloud.draconicadditions.DraconicAdditions;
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
        if (player != null) {
            this.onInput(player);
        }
    }
    
    private void onInput(final EntityPlayer player) {
        if (KeyBindings.activateOverload.func_151468_f()) {
            DraconicAdditions.network.sendToServer((IMessage)new PacketOverloadBelt());
        }
        if (KeyBindings.activateChaosInjection.func_151468_f()) {
            DraconicAdditions.network.sendToServer((IMessage)new PacketChaosInjection());
        }
    }
}
