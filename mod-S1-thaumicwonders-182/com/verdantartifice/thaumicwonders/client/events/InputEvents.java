// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.events;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.EntityPlayer;
import com.verdantartifice.thaumicwonders.client.config.KeyBindings;
import com.verdantartifice.thaumicwonders.common.entities.EntityFlyingCarpet;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "thaumicwonders")
public class InputEvents
{
    @SubscribeEvent
    public static void onKeyInput(final InputEvent.KeyInputEvent event) {
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        if (player != null) {
            final Entity ridingEntity = player.func_184187_bx();
            if (ridingEntity != null && ridingEntity instanceof EntityFlyingCarpet) {
                ((EntityFlyingCarpet)ridingEntity).updateInputs(KeyBindings.carpetForwardKey.func_151470_d(), KeyBindings.carpetBackwardKey.func_151470_d());
            }
        }
    }
}
