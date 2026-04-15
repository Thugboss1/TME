// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.core.handler;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import com.meteor.extrabotany.ExtraBotany;
import com.meteor.extrabotany.common.entity.EntityFlyingBoat;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "extrabotany")
public class KeyListener
{
    @SubscribeEvent
    public static void onKeyInput(final InputEvent.KeyInputEvent event) {
        final EntityPlayer p = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final Entity riding = p.func_184187_bx();
        if (!(riding instanceof EntityFlyingBoat)) {
            return;
        }
        final EntityFlyingBoat steerable = (EntityFlyingBoat)riding;
        steerable.updateInputs(ExtraBotany.keyLeft.func_151470_d(), ExtraBotany.keyRight.func_151470_d(), ExtraBotany.keyForward.func_151470_d(), ExtraBotany.keyBackward.func_151470_d(), ExtraBotany.keyUp.func_151470_d());
    }
}
