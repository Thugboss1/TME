// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.meteor.extrabotany.ExtraBotany;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;

public class ItemWallRunningRing extends WallJumpingShim
{
    public ItemWallRunningRing() {
        super("wallrunning");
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
        if (player instanceof EntityPlayerSP && player == Minecraft.func_71410_x().field_71439_g && player.field_70123_F && ExtraBotany.keyUp.func_151470_d()) {
            player.field_70181_x = Math.max(player.field_70181_x, 0.10999999940395355);
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.RING;
    }
}
