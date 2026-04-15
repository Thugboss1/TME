// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.handler;

import com.brandon3055.brandonscore.utils.Utils;
import com.brandon3055.draconicevolution.helpers.ResourceHelperDE;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import com.brandon3055.draconicevolution.api.IHudDisplay;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.client.resources.I18n;
import com.brandon3055.draconicevolution.client.gui.toolconfig.GuiHudConfig;
import java.util.ArrayList;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import com.brandon3055.draconicevolution.DEConfig;
import net.minecraft.client.renderer.GlStateManager;
import codechicken.lib.render.state.GlStateTracker;
import net.minecraft.client.gui.GuiChat;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import java.util.List;

public class HudHandler
{
    private static List<String> hudList;
    private static List<String> ltHudList;
    private static float toolTipFadeOut;
    private static float armorStatsFadeOut;
    private static boolean showShieldHud;
    private static int shieldPercentCharge;
    private static float shieldPoints;
    private static float maxShieldPoints;
    private static float shieldEntropy;
    private static int rfCharge;
    private static long rfTotal;
    private static int width;
    private static int height;
    
    public static void drawHUD(final RenderGameOverlayEvent.Post event) {
        final Minecraft mc = Minecraft.func_71410_x();
        if (event.getType() != RenderGameOverlayEvent.ElementType.ALL || mc.field_71474_y.field_74330_P || mc.field_71462_r instanceof GuiChat) {
            return;
        }
        GlStateTracker.pushState();
        GlStateManager.func_179094_E();
        final ScaledResolution resolution = event.getResolution();
        HudHandler.width = resolution.func_78326_a();
        HudHandler.height = resolution.func_78328_b();
        final FontRenderer fontRenderer = mc.field_71466_p;
        if (DEConfig.hudSettings[10] == 1 && HudHandler.hudList != null && HudHandler.toolTipFadeOut > 0.0f) {
            final int x = (int)(DEConfig.hudSettings[0] / 1000.0f * HudHandler.width);
            final int y = (int)(DEConfig.hudSettings[1] / 1000.0f * HudHandler.height);
            GuiHelper.drawHoveringTextScaled((List)HudHandler.hudList, x, y, fontRenderer, (HudHandler.toolTipFadeOut > 1.0f) ? 1.0f : HudHandler.toolTipFadeOut, DEConfig.hudSettings[4] / 100.0, HudHandler.width, HudHandler.height);
            GlStateManager.func_179140_f();
        }
        if (DEConfig.hudSettings[11] == 1 && HudHandler.showShieldHud) {
            final int x = (int)(DEConfig.hudSettings[2] / 1000.0f * HudHandler.width);
            final int y = (int)(DEConfig.hudSettings[3] / 1000.0f * HudHandler.height);
            drawArmorHUD(x, y, DEConfig.hudSettings[8] == 1, DEConfig.hudSettings[5] / 100.0);
        }
        GlStateManager.func_179121_F();
        GlStateTracker.popState();
    }
    
    public static void clientTick() {
        if (DEConfig.hudSettings[6] > 0 && HudHandler.toolTipFadeOut > 1.0f - DEConfig.hudSettings[6] * 0.25f) {
            HudHandler.toolTipFadeOut -= 0.1f;
        }
        if (HudHandler.hudList != null && (HudHandler.ltHudList == null || !HudHandler.hudList.equals(HudHandler.ltHudList))) {
            HudHandler.toolTipFadeOut = 5.0f;
        }
        if (DEConfig.hudSettings[7] > 0 && HudHandler.armorStatsFadeOut > 1.0f - DEConfig.hudSettings[7] * 0.25f) {
            HudHandler.armorStatsFadeOut -= 0.1f;
            if (HudHandler.armorStatsFadeOut < 0.0f) {
                HudHandler.armorStatsFadeOut = 0.0f;
            }
        }
        HudHandler.ltHudList = HudHandler.hudList;
        final Minecraft mc = Minecraft.func_71410_x();
        if (mc == null || mc.field_71439_g == null) {
            return;
        }
        HudHandler.hudList = new ArrayList<String>();
        if (mc.field_71462_r != null) {
            if (mc.field_71462_r instanceof GuiHudConfig) {
                HudHandler.hudList.add(I18n.func_135052_a("info.de.hudDisplayConfigTxt1.txt", new Object[0]));
                HudHandler.hudList.add("");
                HudHandler.hudList.add("");
                HudHandler.hudList.add("");
                HudHandler.hudList.add(I18n.func_135052_a("info.de.hudDisplayConfigTxt3.txt", new Object[0]));
                HudHandler.toolTipFadeOut = 1.0f;
                HudHandler.armorStatsFadeOut = 1.0f;
            }
        }
        else {
            final RayTraceResult traceResult = mc.field_71439_g.func_174822_a(5.0, 0.0f);
            IBlockState state = null;
            if (traceResult != null && traceResult.field_72313_a == RayTraceResult.Type.BLOCK) {
                state = mc.field_71441_e.func_180495_p(traceResult.func_178782_a());
            }
            if (state != null && state.func_177230_c() instanceof IHudDisplay) {
                ((IHudDisplay)state.func_177230_c()).addDisplayData(null, (World)mc.field_71441_e, traceResult.func_178782_a(), HudHandler.hudList);
            }
            else {
                ItemStack stack = mc.field_71439_g.func_184614_ca();
                if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IHudDisplay)) {
                    stack = mc.field_71439_g.func_184592_cb();
                }
                if (!stack.func_190926_b() && stack.func_77973_b() instanceof IHudDisplay) {
                    ((IHudDisplay)stack.func_77973_b()).addDisplayData(stack, (World)mc.field_71441_e, null, HudHandler.hudList);
                }
            }
        }
        final CustomArmorHandler.ArmorSummery summery = new CustomArmorHandler.ArmorSummery().getSummery((EntityPlayer)mc.field_71439_g);
        if (summery == null) {
            HudHandler.showShieldHud = false;
            return;
        }
        HudHandler.showShieldHud = (HudHandler.armorStatsFadeOut > 0.0f);
        if (HudHandler.maxShieldPoints != summery.maxProtectionPoints || HudHandler.shieldPoints != summery.protectionPoints || HudHandler.shieldEntropy != summery.entropy || HudHandler.rfTotal != summery.totalEnergyStored) {
            HudHandler.armorStatsFadeOut = 5.0f;
        }
        HudHandler.maxShieldPoints = summery.maxProtectionPoints;
        HudHandler.shieldPoints = summery.protectionPoints;
        HudHandler.shieldPercentCharge = (int)(summery.protectionPoints / summery.maxProtectionPoints * 100.0);
        HudHandler.shieldEntropy = summery.entropy;
        HudHandler.rfCharge = (int)(summery.totalEnergyStored / Math.max((double)summery.maxTotalEnergyStorage, 1.0) * 100.0);
        HudHandler.rfTotal = summery.totalEnergyStored;
    }
    
    private static void drawArmorHUD(int x, final int y, final boolean rotated, final double scale) {
        GlStateManager.func_179094_E();
        GlStateManager.func_179141_d();
        GlStateManager.func_179147_l();
        OpenGlHelper.func_148821_a(770, 771, 1, 0);
        ResourceHelperDE.bindTexture("textures/gui/hud.png");
        GlStateManager.func_179109_b((float)x, (float)y, 0.0f);
        GlStateManager.func_179139_a(scale, scale, 1.0);
        GlStateManager.func_179109_b((float)(-x), (float)(-y), 0.0f);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, Math.min(HudHandler.armorStatsFadeOut, 1.0f));
        if (rotated) {
            GuiHelper.drawTexturedRect((double)(x - 15), (double)(y + 1), 14.0, 16.0, 2, 0, 13, 15, 0.0, 0.0078125);
            x += 104;
            GlStateManager.func_179109_b((float)x, (float)y, 0.0f);
            GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, -1.0f);
            GlStateManager.func_179109_b((float)(-x), (float)(-y), 0.0f);
        }
        else {
            GuiHelper.drawTexturedRect((double)(x + 1), (double)(y + 105), 15.0, 17.0, 2, 0, 13, 15, 0.0, 0.0078125);
        }
        GuiHelper.drawTexturedRect((double)x, (double)y, 17.0, 104.0, 0, 15, 17, 104, 0.0, 0.0078125);
        GuiHelper.drawTexturedRect((double)(x + 2), (double)(y + 2 + (100 - HudHandler.shieldPercentCharge)), 7.0, (double)HudHandler.shieldPercentCharge, 17, 100 - HudHandler.shieldPercentCharge, 7, HudHandler.shieldPercentCharge, 0.0, 0.0078125);
        GuiHelper.drawTexturedRect((double)(x + 10), (double)(y + 2 + 100 - (int)HudHandler.shieldEntropy), 2.0, (double)(int)HudHandler.shieldEntropy, 25, 100 - (int)HudHandler.shieldEntropy, 2, (int)HudHandler.shieldEntropy, 0.0, 0.0078125);
        GuiHelper.drawTexturedRect((double)(x + 13), (double)(y + 2 + 100 - HudHandler.rfCharge), 2.0, (double)HudHandler.rfCharge, 28, 100 - HudHandler.rfCharge, 2, HudHandler.rfCharge, 0.0, 0.0078125);
        if (DEConfig.hudSettings[9] == 1) {
            final FontRenderer fontRenderer = Minecraft.func_71410_x().field_71466_p;
            GlStateManager.func_179109_b((float)x, (float)y, 0.0f);
            if (rotated) {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, -1.0f);
            }
            GlStateManager.func_179109_b((float)(-x), (float)(-y), 0.0f);
            final String shield = (int)HudHandler.shieldPoints + "/" + (int)HudHandler.maxShieldPoints;
            final String entropy = "EN: " + (int)HudHandler.shieldEntropy + "%";
            final String energy = "RF: " + Utils.formatNumber(HudHandler.rfTotal);
            final float fade = Math.min(HudHandler.armorStatsFadeOut, 1.0f);
            if (!rotated) {
                fontRenderer.func_175063_a(shield, (float)(x + 18), (float)(y + 74), (int)(fade * 240.0f) + 16 << 24 | 0xFFFFFF);
                fontRenderer.func_175063_a(energy, (float)(x + 18), (float)(y + 84), (int)(fade * 240.0f) + 16 << 24 | 0xFFFFFF);
                fontRenderer.func_175063_a(entropy, (float)(x + 18), (float)(y + 94), (int)(fade * 240.0f) + 16 << 24 | 0xFFFFFF);
            }
            else {
                fontRenderer.func_78276_b(shield, x - 52 - fontRenderer.func_78256_a(shield) / 2, y + 2, (int)(fade * 240.0f) + 16 << 24 | 0xFF);
                fontRenderer.func_175063_a(entropy, (float)(x - fontRenderer.func_78256_a(entropy)), (float)(y + 18), (int)(fade * 240.0f) + 16 << 24 | 0xFFFFFF);
                fontRenderer.func_175063_a(energy, (float)(x - 102), (float)(y + 18), (int)(fade * 240.0f) + 16 << 24 | 0xFFFFFF);
            }
        }
        ResourceHelperDE.bindTexture(ResourceHelperDE.getResourceRAW("minecraft:textures/gui/icons.png"));
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        GlStateManager.func_179084_k();
        GlStateManager.func_179118_c();
        GlStateManager.func_179121_F();
    }
    
    static {
        HudHandler.hudList = null;
        HudHandler.ltHudList = null;
        HudHandler.toolTipFadeOut = 0.0f;
        HudHandler.armorStatsFadeOut = 0.0f;
        HudHandler.showShieldHud = false;
        HudHandler.shieldPercentCharge = 0;
        HudHandler.shieldPoints = 0.0f;
        HudHandler.maxShieldPoints = 0.0f;
        HudHandler.shieldEntropy = 0.0f;
        HudHandler.rfCharge = 0;
        HudHandler.rfTotal = 0L;
    }
}
