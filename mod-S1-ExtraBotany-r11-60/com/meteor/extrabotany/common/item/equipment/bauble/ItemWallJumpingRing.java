// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.UUID;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import vazkii.botania.common.network.PacketHandler;
import vazkii.botania.common.network.PacketJump;
import com.meteor.extrabotany.ExtraBotany;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class ItemWallJumpingRing extends WallJumpingShim
{
    private static int timesJumped;
    private static boolean jumpDown;
    
    public ItemWallJumpingRing(final String name) {
        super(name);
    }
    
    public ItemWallJumpingRing() {
        this("walljumping");
    }
    
    @Override
    public void onWornTick(final ItemStack stack, final EntityLivingBase entity) {
        super.onWornTick(stack, entity);
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        final EntityPlayer player = (EntityPlayer)entity;
        player.field_70143_R = 0.0f;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void clientWornTick(final ItemStack stack, final EntityLivingBase player) {
        if (player instanceof EntityPlayerSP && player == Minecraft.func_71410_x().field_71439_g) {
            final EntityPlayerSP playerSp = (EntityPlayerSP)player;
            final UUID uuid = playerSp.func_110124_au();
            if (player.field_70123_F && ExtraBotany.keyDown.func_151470_d()) {
                player.field_70181_x = 0.0;
            }
            if (playerSp.field_70122_E) {
                ItemWallJumpingRing.timesJumped = 0;
            }
            else if (playerSp.field_71158_b.field_78901_c && playerSp.field_70123_F) {
                if (!ItemWallJumpingRing.jumpDown && ItemWallJumpingRing.timesJumped < this.getMaxAllowedJumps()) {
                    playerSp.func_70664_aZ();
                    PacketHandler.sendToServer((IMessage)new PacketJump());
                    ++ItemWallJumpingRing.timesJumped;
                }
                ItemWallJumpingRing.jumpDown = true;
            }
            else {
                ItemWallJumpingRing.jumpDown = false;
            }
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
}
