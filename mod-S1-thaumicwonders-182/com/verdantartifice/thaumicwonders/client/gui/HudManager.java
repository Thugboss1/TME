// 
// Decompiled by Procyon v0.6.0
// 

package com.verdantartifice.thaumicwonders.client.gui;

import thaumcraft.client.lib.UtilsFX;
import net.minecraft.entity.Entity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import com.verdantartifice.thaumicwonders.common.entities.EntityFlyingCarpet;
import com.verdantartifice.thaumicwonders.common.items.tools.ItemPrimalDestroyer;
import thaumcraft.common.items.tools.ItemSanityChecker;
import thaumcraft.common.items.tools.ItemThaumometer;
import thaumcraft.common.config.ModConfig;
import thaumcraft.api.casters.ICaster;
import net.minecraft.client.gui.ScaledResolution;
import org.lwjgl.opengl.GL11;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class HudManager
{
    private static final ResourceLocation HUD;
    
    public void renderHuds(final Minecraft mc, final float renderTickTime, final EntityPlayer player, final long time) {
        GL11.glPushMatrix();
        final ScaledResolution sr = new ScaledResolution(Minecraft.func_71410_x());
        GL11.glClear(256);
        GL11.glMatrixMode(5889);
        GL11.glLoadIdentity();
        GL11.glOrtho(0.0, sr.func_78327_c(), sr.func_78324_d(), 0.0, 1000.0, 3000.0);
        GL11.glMatrixMode(5888);
        GL11.glLoadIdentity();
        GL11.glTranslatef(0.0f, 0.0f, -2000.0f);
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        if (mc.field_71415_G && Minecraft.func_71382_s()) {
            mc.field_71446_o.func_110577_a(HudManager.HUD);
            final ItemStack mhStack = player.func_184614_ca();
            Item mhStackItem = null;
            if (mhStack != null && !mhStack.func_190926_b()) {
                mhStackItem = mhStack.func_77973_b();
            }
            final ItemStack ohStack = player.func_184592_cb();
            Item ohStackItem = null;
            if (ohStack != null && !ohStack.func_190926_b()) {
                ohStackItem = ohStack.func_77973_b();
            }
            int yStart = 0;
            if ((mhStackItem instanceof ICaster || ohStackItem instanceof ICaster) && !ModConfig.CONFIG_GRAPHICS.dialBottom) {
                yStart += 33;
            }
            if (mhStackItem instanceof ItemThaumometer || ohStackItem instanceof ItemThaumometer) {
                yStart += 80;
            }
            if (mhStackItem instanceof ItemSanityChecker || ohStackItem instanceof ItemSanityChecker) {
                yStart += 75;
            }
            if (mhStackItem instanceof ItemPrimalDestroyer) {
                this.renderPrimalDestroyerHud(mc, renderTickTime, player, mhStack, time, yStart);
                yStart += 77;
            }
            if (ohStackItem instanceof ItemPrimalDestroyer) {
                this.renderPrimalDestroyerHud(mc, renderTickTime, player, ohStack, time, yStart);
                yStart += 77;
            }
            final Entity ridingEntity = player.func_184187_bx();
            if (ridingEntity != null && ridingEntity instanceof EntityFlyingCarpet) {
                this.renderCarpetHud(mc, renderTickTime, player, (EntityFlyingCarpet)ridingEntity, time, yStart);
                yStart += 77;
            }
        }
        GL11.glDisable(3042);
        GL11.glPopMatrix();
    }
    
    private void renderPrimalDestroyerHud(final Minecraft mc, final float partialTicks, final EntityPlayer player, final ItemStack itemStack, final long time, final int yStart) {
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glTranslated(0.0, (double)yStart, 0.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        UtilsFX.drawTexturedQuad(1.0f, 1.0f, 152.0f, 0.0f, 20.0f, 78.0f, -90.0);
        final int hunger = itemStack.func_77942_o() ? itemStack.func_77978_p().func_74762_e("hunger") : 0;
        final int gap = (int)((600.0f - hunger) / 600.0f * 48.0f);
        if (hunger > 0) {
            GL11.glPushMatrix();
            GL11.glColor4f(0.5f, 0.0f, 0.5f, 1.0f);
            UtilsFX.drawTexturedQuad(7.0f, (float)(23 + gap), 200.0f, (float)gap, 8.0f, 48.0f, -90.0);
            GL11.glPopMatrix();
        }
        GL11.glPushMatrix();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        UtilsFX.drawTexturedQuad(1.0f, 1.0f, 128.0f, 0.0f, 20.0f, 78.0f, -90.0);
        GL11.glPopMatrix();
        GL11.glPopMatrix();
    }
    
    private void renderCarpetHud(final Minecraft mc, final float partialTicks, final EntityPlayer player, final EntityFlyingCarpet carpet, final long time, final int yStart) {
        GL11.glPushMatrix();
        GL11.glEnable(3042);
        GL11.glBlendFunc(770, 771);
        GL11.glTranslated(0.0, (double)yStart, 0.0);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        UtilsFX.drawTexturedQuad(1.0f, 1.0f, 152.0f, 0.0f, 20.0f, 78.0f, -90.0);
        final int vis = carpet.getVisCharge();
        final int gap = (int)((240.0f - vis) / 240.0f * 48.0f);
        if (vis > 0) {
            GL11.glPushMatrix();
            GL11.glColor4f(1.0f, 0.5f, 1.0f, 1.0f);
            UtilsFX.drawTexturedQuad(7.0f, (float)(23 + gap), 200.0f, (float)gap, 8.0f, 48.0f, -90.0);
            GL11.glPopMatrix();
        }
        GL11.glPushMatrix();
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        UtilsFX.drawTexturedQuad(1.0f, 1.0f, 176.0f, 0.0f, 20.0f, 78.0f, -90.0);
        GL11.glPopMatrix();
        GL11.glPopMatrix();
    }
    
    static {
        HUD = new ResourceLocation("thaumicwonders", "textures/gui/hud.png");
    }
}
