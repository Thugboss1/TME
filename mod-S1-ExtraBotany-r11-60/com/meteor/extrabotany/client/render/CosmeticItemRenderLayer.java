// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client.render;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.items.CapabilityItemHandler;
import net.minecraftforge.items.IItemHandler;
import vazkii.botania.common.item.ItemBaubleBox;
import net.minecraft.entity.Entity;
import net.minecraft.util.ResourceLocation;
import com.meteor.extrabotany.client.model.ModelGreenHat;
import org.lwjgl.opengl.GL11;
import com.meteor.extrabotany.common.brew.ModPotions;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.api.item.IBaubleRender;
import net.minecraft.init.MobEffects;
import javax.annotation.Nonnull;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;

public class CosmeticItemRenderLayer implements LayerRenderer<EntityPlayer>
{
    public void doRenderLayer(@Nonnull final EntityPlayer player, final float limbSwing, final float limbSwingAmount, final float partialTicks, final float ageInTicks, final float netHeadYaw, final float headPitch, final float scale) {
        if (player.func_70660_b(MobEffects.field_76441_p) != null) {
            return;
        }
        this.dispatchRenders(player, IBaubleRender.RenderType.BODY, partialTicks);
        final float yaw = player.field_70758_at + (player.field_70759_as - player.field_70758_at) * partialTicks;
        final float yawOffset = player.field_70760_ar + (player.field_70761_aq - player.field_70760_ar) * partialTicks;
        final float pitch = player.field_70127_C + (player.field_70125_A - player.field_70127_C) * partialTicks;
        GlStateManager.func_179094_E();
        GlStateManager.func_179114_b(yawOffset, 0.0f, -1.0f, 0.0f);
        GlStateManager.func_179114_b(yaw - 270.0f, 0.0f, 1.0f, 0.0f);
        GlStateManager.func_179114_b(pitch, 0.0f, 0.0f, 1.0f);
        this.dispatchRenders(player, IBaubleRender.RenderType.HEAD, partialTicks);
        this.greenHats(player, partialTicks);
        GlStateManager.func_179121_F();
    }
    
    private void greenHats(final EntityPlayer player, final float partialTicks) {
        Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
        GlStateManager.func_179094_E();
        final int hats = player.func_70644_a(ModPotions.vegetable) ? (player.func_70660_b(ModPotions.vegetable).func_76458_c() + 1) : 0;
        GlStateManager.func_179094_E();
        GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final ModelGreenHat hat1 = new ModelGreenHat();
        final ModelGreenHat hat2 = new ModelGreenHat();
        final ModelGreenHat hat3 = new ModelGreenHat();
        final ModelGreenHat hat4 = new ModelGreenHat();
        final ModelGreenHat hat5 = new ModelGreenHat();
        final ModelGreenHat hat6 = new ModelGreenHat();
        final ModelGreenHat hat7 = new ModelGreenHat();
        final ModelGreenHat hat8 = new ModelGreenHat();
        final ModelGreenHat hat9 = new ModelGreenHat();
        final ModelGreenHat hat10 = new ModelGreenHat();
        Minecraft.func_71410_x().field_71446_o.func_110577_a(new ResourceLocation("extrabotany:textures/model/greenhat.png"));
        GlStateManager.func_179094_E();
        if (hats > 0) {
            hat1.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -0.35f, 0.0f);
        if (hats > 1) {
            hat2.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -0.7f, 0.0f);
        if (hats > 2) {
            hat3.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -1.05f, 0.0f);
        if (hats > 3) {
            hat4.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -1.4f, 0.0f);
        if (hats > 4) {
            hat5.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -1.75f, 0.0f);
        if (hats > 5) {
            hat6.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -2.1f, 0.0f);
        if (hats > 6) {
            hat7.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -2.45f, 0.0f);
        if (hats > 7) {
            hat8.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -2.8f, 0.0f);
        if (hats > 8) {
            hat9.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b(0.0f, -3.15f, 0.0f);
        if (hats > 9) {
            hat10.render((Entity)player, player.field_184619_aG, player.field_70721_aZ, 0.0625f);
        }
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
        GlStateManager.func_179121_F();
    }
    
    private void dispatchRenders(final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        for (int i = 0; i < player.field_71071_by.func_70302_i_(); ++i) {
            final ItemStack stack = player.field_71071_by.func_70301_a(i);
            if (stack.func_77973_b() instanceof ICosmeticItem && player.field_71071_by.func_70431_c(stack) && !player.func_184614_ca().func_77969_a(stack)) {
                GlStateManager.func_179094_E();
                GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
                GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                ((ICosmeticItem)stack.func_77973_b()).onItemRender(stack, player, type, partialTicks);
                GlStateManager.func_179121_F();
            }
            if (stack.func_77973_b() instanceof ItemBaubleBox && player.field_71071_by.func_70431_c(stack) && player.func_70005_c_() == "ExtraMeteorP") {
                final IItemHandler newInv = (IItemHandler)stack.getCapability(CapabilityItemHandler.ITEM_HANDLER_CAPABILITY, (EnumFacing)null);
                for (int s = 0; s < newInv.getSlots(); ++s) {
                    if (newInv.getStackInSlot(s).func_77973_b() instanceof IBaubleRender) {
                        GlStateManager.func_179094_E();
                        GL11.glColor3ub((byte)(-1), (byte)(-1), (byte)(-1));
                        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
                        ((IBaubleRender)newInv.getStackInSlot(s).func_77973_b()).onPlayerBaubleRender(newInv.getStackInSlot(s), player, type, partialTicks);
                        GlStateManager.func_179121_F();
                    }
                }
            }
        }
    }
    
    public boolean func_177142_b() {
        return false;
    }
}
