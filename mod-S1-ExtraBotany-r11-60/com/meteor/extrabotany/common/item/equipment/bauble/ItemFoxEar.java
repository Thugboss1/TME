// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.common.item.equipment.bauble;

import baubles.api.BaubleType;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import vazkii.botania.client.core.helper.IconHelper;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.client.Minecraft;
import com.meteor.extrabotany.client.core.handler.MiscellaneousIcons;
import vazkii.botania.api.item.IBaubleRender;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.item.ICosmeticBauble;

public class ItemFoxEar extends ItemBauble implements ICosmeticBauble
{
    public ItemFoxEar() {
        super("foxear");
    }
    
    public void onPlayerBaubleRender(final ItemStack stack, final EntityPlayer player, final IBaubleRender.RenderType type, final float partialTicks) {
        if (type == IBaubleRender.RenderType.HEAD) {
            final TextureAtlasSprite icon = MiscellaneousIcons.INSTANCE.foxearIcon;
            Minecraft.func_71410_x().field_71446_o.func_110577_a(TextureMap.field_110575_b);
            final boolean flying = player.field_71075_bZ.field_75100_b;
            float rz = 120.0f;
            float rx = 20.0f + (float)((Math.sin((player.field_70173_aa + partialTicks) * (double)(flying ? 0.23f : 0.2f)) + 0.5) * (flying ? 8.0f : 5.0f));
            float ry = 0.0f;
            float h = 0.5f;
            final float i = 0.15f;
            float s = 1.0f;
            final float x = 0.04f;
            GlStateManager.func_179094_E();
            GlStateManager.func_179114_b(90.0f, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(0.6f, 0.6f, 0.6f);
            GlStateManager.func_179147_l();
            GlStateManager.func_179112_b(770, 771);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            final int light = 15728880;
            final int lightmapX = light % 65536;
            final int lightmapY = light / 65536;
            final float lbx = OpenGlHelper.lastBrightnessX;
            final float lby = OpenGlHelper.lastBrightnessY;
            rz = 170.0f;
            h = -0.55f;
            rx = 20.0f;
            ry = -(float)((Math.sin((player.field_70173_aa + partialTicks) * 0.2800000011920929) + 0.6000000238418579) * 10.0);
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, (float)lightmapX, (float)lightmapY);
            final float mul = 1.6f;
            s *= mul;
            final float f = icon.func_94209_e();
            final float f2 = icon.func_94212_f();
            final float f3 = icon.func_94206_g();
            final float f4 = icon.func_94210_h();
            final float sr = 1.0f / s;
            IBaubleRender.Helper.rotateIfSneaking(player);
            GlStateManager.func_179109_b(0.0f, h, i);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(-x, 0.0f, 0.0f);
            GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(s, s, s);
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
            GlStateManager.func_179152_a(sr, sr, sr);
            GlStateManager.func_179114_b(-ry, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179121_F();
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b(x, 0.0f, 0.0f);
            GlStateManager.func_179152_a(-1.0f, 1.0f, 1.0f);
            GlStateManager.func_179114_b(rz, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179114_b(rx, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(ry, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179152_a(s, s, s);
            IconHelper.renderIconIn3D(Tessellator.func_178181_a(), f2, f3, f, f4, icon.func_94211_a(), icon.func_94216_b(), 0.03125f);
            GlStateManager.func_179152_a(sr, sr, sr);
            GlStateManager.func_179114_b(-ry, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(-rx, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179114_b(-rz, 0.0f, 0.0f, 1.0f);
            GlStateManager.func_179121_F();
            GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
            GlStateManager.func_179121_F();
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, lbx, lby);
        }
    }
    
    public BaubleType getBaubleType(final ItemStack arg0) {
        return BaubleType.CHARM;
    }
}
