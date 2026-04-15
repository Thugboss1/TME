// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.toolconfig;

import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import com.brandon3055.brandonscore.client.utils.GuiHelper;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import com.brandon3055.draconicevolution.client.handler.HudHandler;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.common.config.Property;
import com.brandon3055.draconicevolution.utils.LogHelper;
import com.brandon3055.brandonscore.registry.ModConfigParser;
import net.minecraft.client.Minecraft;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.brandonscore.client.gui.ButtonColourRect;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class GuiHudConfig extends GuiScreen
{
    private GuiScreen parent;
    private GuiButton buttonHudFade;
    private GuiButton buttonArmorFade;
    private GuiButton buttonArmorNumeric;
    private boolean draggingArmor;
    private boolean draggingHud;
    private int dragOffsetX;
    private int dragOffsetY;
    
    public GuiHudConfig(final GuiScreen parent) {
        this.draggingArmor = false;
        this.draggingHud = false;
        this.dragOffsetX = 0;
        this.dragOffsetY = 0;
        this.parent = parent;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        final int x = this.field_146294_l / 2;
        final int y = this.field_146295_m / 2 - 30;
        final int c1 = -2013265920;
        final int c2 = -12320666;
        final int c3 = -16738048;
        this.field_146292_n.add(new ButtonColourRect(0, I18n.func_135052_a("gui.back", new Object[0]), x - 35, y + 95, 70, 15, c1, c2, c3));
        this.field_146292_n.add(new ButtonColourRect(1, I18n.func_135052_a("button.de.scaleUp.txt", new Object[0]), x + 2, y - 37, 80, 15, c1, c2, c3));
        this.field_146292_n.add(new ButtonColourRect(2, I18n.func_135052_a("button.de.scaleDown.txt", new Object[0]), x - 81, y - 37, 80, 15, c1, c2, c3));
        this.field_146292_n.add(this.buttonHudFade = (GuiButton)new ButtonColourRect(3, "", x - 81, y - 20, 163, 15, c1, c2, c3));
        this.field_146292_n.add(new ButtonColourRect(9, I18n.func_135052_a("button.de.toggleHidden.txt", new Object[0]), x - 81, y - 3, 163, 15, c1, c2, c3));
        this.field_146292_n.add(new ButtonColourRect(4, I18n.func_135052_a("button.de.scaleUp.txt", new Object[0]), x + 2, y + 25, 80, 15, c1, c2, c3));
        this.field_146292_n.add(new ButtonColourRect(5, I18n.func_135052_a("button.de.scaleDown.txt", new Object[0]), x - 81, y + 25, 80, 15, c1, c2, c3));
        this.field_146292_n.add(this.buttonArmorFade = (GuiButton)new ButtonColourRect(6, "", x - 81, y + 42, 163, 15, c1, c2, c3));
        this.field_146292_n.add(this.buttonArmorNumeric = (GuiButton)new ButtonColourRect(7, "", x + 2, y + 59, 80, 15, c1, c2, c3));
        this.field_146292_n.add(new ButtonColourRect(8, I18n.func_135052_a("button.de.rotate.txt", new Object[0]), x - 81, y + 59, 80, 15, c1, c2, c3));
        this.field_146292_n.add(new ButtonColourRect(10, I18n.func_135052_a("button.de.toggleHidden.txt", new Object[0]), x - 81, y + 76, 163, 15, c1, c2, c3));
    }
    
    public void func_73876_c() {
        this.buttonHudFade.field_146126_j = I18n.func_135052_a("button.de.fadeMode" + DEConfig.hudSettings[6] + ".txt", new Object[0]);
        this.buttonArmorFade.field_146126_j = I18n.func_135052_a("button.de.fadeMode" + DEConfig.hudSettings[7] + ".txt", new Object[0]);
        this.buttonArmorNumeric.field_146126_j = I18n.func_135052_a("button.de.numeric.txt", new Object[0]) + " " + ((DEConfig.hudSettings[9] == 0) ? I18n.func_135052_a("gui.de.off.txt", new Object[0]) : I18n.func_135052_a("gui.de.on.txt", new Object[0]));
    }
    
    protected void func_146284_a(final GuiButton button) {
        if (button.field_146127_k == 0) {
            Minecraft.func_71410_x().func_147108_a(this.parent);
            return;
        }
        if (button.field_146127_k == 1 && DEConfig.hudSettings[4] < 300) {
            final int[] hudSettings = DEConfig.hudSettings;
            final int n = 4;
            hudSettings[n] += 10;
        }
        else if (button.field_146127_k == 2 && DEConfig.hudSettings[4] > 30) {
            final int[] hudSettings2 = DEConfig.hudSettings;
            final int n2 = 4;
            hudSettings2[n2] -= 10;
        }
        else if (button.field_146127_k == 3) {
            if (DEConfig.hudSettings[6] < 4) {
                final int[] hudSettings3 = DEConfig.hudSettings;
                final int n3 = 6;
                ++hudSettings3[n3];
            }
            else {
                DEConfig.hudSettings[6] = 0;
            }
        }
        else if (button.field_146127_k == 4 && DEConfig.hudSettings[5] < 300) {
            final int[] hudSettings4 = DEConfig.hudSettings;
            final int n4 = 5;
            hudSettings4[n4] += 10;
        }
        else if (button.field_146127_k == 5 && DEConfig.hudSettings[5] > 30) {
            final int[] hudSettings5 = DEConfig.hudSettings;
            final int n5 = 5;
            hudSettings5[n5] -= 10;
        }
        else if (button.field_146127_k == 6) {
            if (DEConfig.hudSettings[7] < 4) {
                final int[] hudSettings6 = DEConfig.hudSettings;
                final int n6 = 7;
                ++hudSettings6[n6];
            }
            else {
                DEConfig.hudSettings[7] = 0;
            }
        }
        else if (button.field_146127_k == 7) {
            if (DEConfig.hudSettings[9] == 0) {
                DEConfig.hudSettings[9] = 1;
            }
            else {
                DEConfig.hudSettings[9] = 0;
            }
        }
        else if (button.field_146127_k == 8) {
            if (DEConfig.hudSettings[8] == 0) {
                DEConfig.hudSettings[8] = 1;
            }
            else {
                DEConfig.hudSettings[8] = 0;
            }
        }
        else if (button.field_146127_k == 9) {
            if (DEConfig.hudSettings[10] == 0) {
                DEConfig.hudSettings[10] = 1;
            }
            else {
                DEConfig.hudSettings[10] = 0;
            }
        }
        else if (button.field_146127_k == 10) {
            if (DEConfig.hudSettings[11] == 0) {
                DEConfig.hudSettings[11] = 1;
            }
            else {
                DEConfig.hudSettings[11] = 0;
            }
        }
        final Property property = ModConfigParser.findUnwrappedProperty("draconicevolution", "hudSettings", "Client Settings");
        if (property != null) {
            property.set(DEConfig.hudSettings);
            ModConfigParser.saveModConfig("draconicevolution");
        }
        else {
            LogHelper.error((Object)"Something went wrong when saving config values! Property could not be found");
        }
    }
    
    public void func_73863_a(final int x, final int y, final float partial) {
        this.func_146276_q_();
        HudHandler.drawHUD(new RenderGameOverlayEvent.Post(new RenderGameOverlayEvent(partial, new ScaledResolution(this.field_146297_k)), RenderGameOverlayEvent.ElementType.ALL));
        final int[] pos = DEConfig.hudSettings;
        final int hudX = (int)(pos[0] / 1000.0 * this.field_146294_l);
        final int hudY = (int)(pos[1] / 1000.0 * this.field_146295_m);
        final int armorX = (int)(pos[2] / 1000.0 * this.field_146294_l);
        final int armorY = (int)(pos[3] / 1000.0 * this.field_146295_m);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.de.configureGuiElements.txt", new Object[0]), this.field_146294_l / 2, this.field_146295_m / 2 - 90, 65535);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.de.hudDisplaySettings.txt", new Object[0]), this.field_146294_l / 2, this.field_146295_m / 2 - 77, 16777215);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.de.shieldDisplaySettings.txt", new Object[0]), this.field_146294_l / 2, this.field_146295_m / 2 - 15, 16777215);
        this.func_73732_a(this.field_146289_q, I18n.func_135052_a("gui.de.clickAndDragPurpleBoxes.txt", new Object[0]), this.field_146294_l / 2, this.field_146295_m / 2 + 85, 16777215);
        this.func_73732_a(this.field_146289_q, DEConfig.hudSettings[4] + "%", this.field_146294_l / 2 + 97, this.field_146295_m / 2 - 63, 16777215);
        this.func_73732_a(this.field_146289_q, DEConfig.hudSettings[5] + "%", this.field_146294_l / 2 + 97, this.field_146295_m / 2 - 1, 16777215);
        super.func_73863_a(x, y, partial);
        GlStateManager.func_179101_C();
        RenderHelper.func_74518_a();
        GlStateManager.func_179140_f();
        GlStateManager.func_179097_i();
        GuiHelper.drawGradientRect(hudX - 19, hudY - 19, hudX + 20, hudY + 20, 553582847, 553582847, 1.0f, 1.0);
        GuiHelper.drawGradientRect(hudX - 4, hudY, hudX + 5, hudY + 1, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(hudX, hudY - 4, hudX + 1, hudY + 5, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(hudX - 19, hudY - 19, hudX + 20, hudY - 18, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(hudX - 19, hudY + 19, hudX + 20, hudY + 20, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(hudX - 19, hudY - 19, hudX - 18, hudY + 20, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(hudX + 19, hudY - 19, hudX + 20, hudY + 20, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(armorX - 19, armorY - 19, armorX + 20, armorY + 20, 553582847, 553582847, 1.0f, 1.0);
        GuiHelper.drawGradientRect(armorX - 4, armorY, armorX + 5, armorY + 1, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(armorX, armorY - 4, armorX + 1, armorY + 5, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(armorX - 19, armorY - 19, armorX + 20, armorY - 18, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(armorX - 19, armorY + 19, armorX + 20, armorY + 20, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(armorX - 19, armorY - 19, armorX - 18, armorY + 20, -1, -1, 1.0f, 1.0);
        GuiHelper.drawGradientRect(armorX + 19, armorY - 19, armorX + 20, armorY + 20, -1, -1, 1.0f, 1.0);
        GlStateManager.func_179145_e();
        GlStateManager.func_179126_j();
        RenderHelper.func_74519_b();
        GlStateManager.func_179091_B();
        if (GuiHelper.isInRect(armorX - 19, armorY - 19, 39, 39, x, y) || GuiHelper.isInRect(hudX - 19, hudY - 19, 39, 39, x, y)) {
            this.drawHoveringText((List)new ArrayList<String>() {
                {
                    this.add(I18n.func_135052_a("info.de.hudDisplayConfigTxt2.txt", new Object[0]));
                }
            }, x, y, this.field_146289_q);
        }
    }
    
    protected void func_73864_a(final int x, final int y, final int button) throws IOException {
        final int[] pos = DEConfig.hudSettings;
        final int hudX = (int)(pos[0] / 1000.0 * this.field_146294_l);
        final int hudY = (int)(pos[1] / 1000.0 * this.field_146295_m);
        final int armorX = (int)(pos[2] / 1000.0 * this.field_146294_l);
        final int armorY = (int)(pos[3] / 1000.0 * this.field_146295_m);
        if (GuiHelper.isInRect(hudX - 19, hudY - 19, 39, 39, x, y)) {
            this.draggingHud = true;
            this.dragOffsetX = hudX - x;
            this.dragOffsetY = hudY - y;
            return;
        }
        if (GuiHelper.isInRect(armorX - 19, armorY - 19, 39, 39, x, y)) {
            this.draggingArmor = true;
            this.dragOffsetX = armorX - x;
            this.dragOffsetY = armorY - y;
            return;
        }
        super.func_73864_a(x, y, button);
    }
    
    protected void func_146286_b(final int mouseX, final int mouseY, final int state) {
        super.func_146286_b(mouseX, mouseY, state);
        final boolean b = false;
        this.draggingArmor = b;
        this.draggingHud = b;
        final Property property = ModConfigParser.findUnwrappedProperty("draconicevolution", "hudSettings", "Client Settings");
        if (property != null) {
            property.set(DEConfig.hudSettings);
            ModConfigParser.saveModConfig("draconicevolution");
        }
        else {
            LogHelper.error((Object)"Something went wrong when saving config values! Property could not be found");
        }
    }
    
    protected void func_146273_a(final int x, final int y, final int action, final long time) {
        super.func_146273_a(x, y, action, time);
        final int x2 = (int)((x + this.dragOffsetX) / (float)this.field_146294_l * 1000.0f);
        final int y2 = (int)((y + this.dragOffsetY) / (float)this.field_146295_m * 1000.0f);
        if (this.draggingHud) {
            DEConfig.hudSettings[0] = x2;
            DEConfig.hudSettings[1] = y2;
        }
        else if (this.draggingArmor) {
            DEConfig.hudSettings[2] = x2;
            DEConfig.hudSettings[3] = y2;
        }
    }
    
    public boolean func_73868_f() {
        return false;
    }
    
    protected void func_73869_a(final char keyChar, final int keyInt) {
        if (keyInt == 1 || this.field_146297_k.field_71474_y.field_151445_Q.isActiveAndMatches(keyInt)) {
            Minecraft.func_71410_x().func_147108_a(this.parent);
        }
    }
}
