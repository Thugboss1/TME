// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.effect;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.entity.player.EntityPlayer;
import java.util.concurrent.ThreadLocalRandom;
import thaumcraft.api.capabilities.IPlayerWarp;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;
import com.zeitheron.hammercore.client.utils.UtilsFX;
import thaumcraft.api.capabilities.ThaumcraftCapabilities;
import net.minecraft.client.Minecraft;
import net.minecraft.potion.PotionEffect;
import net.minecraft.potion.Potion;

public class PotionSanityChecker extends Potion
{
    public PotionSanityChecker() {
        super(false, -1);
        this.setRegistryName("sanity_checker");
    }
    
    @SideOnly(Side.CLIENT)
    public void renderInventoryEffect(int x, final int y, final PotionEffect effect, final Minecraft mc) {
        final EntityPlayer player = (EntityPlayer)mc.field_71439_g;
        if (player == null) {
            return;
        }
        final IPlayerWarp warp = ThaumcraftCapabilities.getWarp(player);
        if (warp == null) {
            return;
        }
        x -= 3;
        UtilsFX.bindTexture("thaumcraft", "textures/gui/hud.png");
        GL11.glPushMatrix();
        final ScaledResolution sr = new ScaledResolution(Minecraft.func_71410_x());
        GL11.glClear(256);
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, sr.func_78327_c(), sr.func_78324_d(), 0.0, 1000.0, 3000.0);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        GL11.glTranslatef(0.0f, 0.0f, -2000.0f);
        final int ww = sr.func_78326_a();
        final int hh = sr.func_78328_b();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(x + 100), (float)(y + 5), 0.0f);
        GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        thaumcraft.client.lib.UtilsFX.drawTexturedQuad(1.0f, 1.0f, 152.0f, 0.0f, 20.0f, 76.0f, -90.0);
        final int p = warp.get(IPlayerWarp.EnumWarpType.PERMANENT);
        final int s = warp.get(IPlayerWarp.EnumWarpType.NORMAL);
        final int t = warp.get(IPlayerWarp.EnumWarpType.TEMPORARY);
        float tw = (float)(p + s + t);
        float mod = 1.0f;
        if (tw > 100.0f) {
            mod = 100.0f / tw;
            tw = 100.0f;
        }
        final int gap = (int)((100.0f - tw) / 100.0f * 48.0f);
        final int wt = (int)(t / 100.0f * 48.0f * mod);
        final int ws = (int)(s / 100.0f * 48.0f * mod);
        if (t > 0) {
            GL11.glPushMatrix();
            GL11.glColor4f(1.0f, 0.5f, 1.0f, 1.0f);
            thaumcraft.client.lib.UtilsFX.drawTexturedQuad(7.0f, (float)(21 + gap), 200.0f, (float)gap, 8.0f, (float)(wt + gap), -90.0);
            GL11.glPopMatrix();
        }
        if (s > 0) {
            GL11.glPushMatrix();
            GL11.glColor4f(0.75f, 0.0f, 0.75f, 1.0f);
            thaumcraft.client.lib.UtilsFX.drawTexturedQuad(7.0f, (float)(21 + wt + gap), 200.0f, (float)(wt + gap), 8.0f, (float)(wt + ws + gap), -90.0);
            GL11.glPopMatrix();
        }
        if (p > 0) {
            GL11.glPushMatrix();
            GL11.glColor4f(0.5f, 0.0f, 0.5f, 1.0f);
            thaumcraft.client.lib.UtilsFX.drawTexturedQuad(7.0f, (float)(21 + wt + ws + gap), 200.0f, (float)(wt + ws + gap), 8.0f, 48.0f, -90.0);
            GL11.glPopMatrix();
        }
        GL11.glPushMatrix();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        thaumcraft.client.lib.UtilsFX.drawTexturedQuad(1.0f, 16.0f, 176.0f, 15.0f, 20.0f, 60.0f, -90.0);
        GL11.glPopMatrix();
        GlStateManager.func_179121_F();
        GlStateManager.func_179094_E();
        GlStateManager.func_179109_b((float)(x + 82), (float)(y + 8), 0.0f);
        GL11.glPushMatrix();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        thaumcraft.client.lib.UtilsFX.drawTexturedQuad(1.0f, 1.0f, 176.0f, 0.0f, 20.0f, 15.0f, -90.0);
        GL11.glPopMatrix();
        if (tw >= 100.0f) {
            final float rx = ThreadLocalRandom.current().nextFloat() - ThreadLocalRandom.current().nextFloat();
            final float ry = ThreadLocalRandom.current().nextFloat() - ThreadLocalRandom.current().nextFloat();
            GL11.glPushMatrix();
            GlStateManager.func_179109_b(2.5f + rx * 1.0f, 2.5f + ry * 1.0f, 0.0f);
            GlStateManager.func_179152_a(0.8f, 0.8f, 1.0f);
            thaumcraft.client.lib.UtilsFX.drawTexturedQuad(0.0f, 0.0f, 216.0f, 0.0f, 20.0f, 16.0f, -90.0);
            GL11.glPopMatrix();
        }
        GlStateManager.func_179121_F();
        GL11.glPopMatrix();
    }
    
    public void renderHUDEffect(final int x, final int y, final PotionEffect effect, final Minecraft mc, final float alpha) {
    }
    
    public boolean shouldRender(final PotionEffect effect) {
        return true;
    }
    
    public boolean shouldRenderHUD(final PotionEffect effect) {
        return false;
    }
    
    public boolean shouldRenderInvText(final PotionEffect effect) {
        return false;
    }
}
