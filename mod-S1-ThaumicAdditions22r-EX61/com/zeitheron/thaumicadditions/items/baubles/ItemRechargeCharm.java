// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.items.baubles;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import net.minecraft.inventory.EntityEquipmentSlot;
import baubles.api.cap.IBaublesItemHandler;
import net.minecraft.util.NonNullList;
import baubles.api.BaublesApi;
import thaumcraft.api.items.RechargeHelper;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import baubles.api.BaubleType;
import net.minecraft.item.EnumRarity;
import net.minecraft.item.ItemStack;
import baubles.api.render.IRenderBauble;
import baubles.api.IBauble;
import net.minecraft.item.Item;

public class ItemRechargeCharm extends Item implements IBauble, IRenderBauble
{
    public ItemRechargeCharm() {
        this.func_77625_d(1);
        this.func_77655_b("recharge_charm");
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.RARE;
    }
    
    public BaubleType getBaubleType(final ItemStack itemstack) {
        return BaubleType.CHARM;
    }
    
    public void onWornTick(final ItemStack itemstack, final EntityLivingBase player) {
        if (player instanceof EntityPlayer && !player.field_70170_p.field_72995_K && player.field_70173_aa % 4 == 0) {
            NonNullList inv = ((EntityPlayer)player).field_71071_by.field_70462_a;
            for (int a2 = 0; a2 < InventoryPlayer.func_70451_h(); ++a2) {
                if (RechargeHelper.rechargeItem(player.field_70170_p, (ItemStack)inv.get(a2), player.func_180425_c(), (EntityPlayer)player, 1) > 0.0f) {
                    return;
                }
            }
            final IBaublesItemHandler baubles = BaublesApi.getBaublesHandler((EntityPlayer)player);
            for (int a3 = 0; a3 < baubles.getSlots(); ++a3) {
                if (RechargeHelper.rechargeItem(player.field_70170_p, baubles.getStackInSlot(a3), player.func_180425_c(), (EntityPlayer)player, 1) > 0.0f) {
                    return;
                }
            }
            inv = ((EntityPlayer)player).field_71071_by.field_70460_b;
            for (int a3 = 0; a3 < inv.size(); ++a3) {
                if (RechargeHelper.rechargeItem(player.field_70170_p, (ItemStack)inv.get(a3), player.func_180425_c(), (EntityPlayer)player, 1) > 0.0f) {
                    return;
                }
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IRenderBauble.RenderType type, final float partialTicks) {
        if (type == IRenderBauble.RenderType.BODY) {
            final boolean armor = !player.func_184582_a(EntityEquipmentSlot.CHEST).func_190926_b();
            IRenderBauble.Helper.rotateIfSneaking(player);
            IRenderBauble.Helper.translateToChest();
            IRenderBauble.Helper.defaultTransforms();
            UtilsFX.bindTexture("thaumadditions", "textures/models/recharge_charm.png");
            GlStateManager.func_179114_b(180.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179137_b(-0.25, -0.15625, armor ? -0.0625 : 0.0625);
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            GlStateManager.func_179139_a(0.5, 0.5, 0.5);
            thaumcraft.client.lib.UtilsFX.renderTextureIn3D(0.0f, 0.0f, 1.0f, 1.0f, 256, 256, 0.1f);
        }
    }
}
