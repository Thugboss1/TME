// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui.impl;

import java.io.IOException;
import com.zeitheron.hammercore.proxy.RenderProxy_Client;
import com.zeitheron.hammercore.client.HCClientOptions;
import net.minecraft.client.resources.I18n;
import net.minecraft.entity.player.EnumPlayerModelParts;
import java.util.HashMap;
import com.zeitheron.hammercore.client.PerUserModule;
import java.util.Map;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;
import java.util.function.Supplier;
import net.minecraft.client.gui.GuiCustomizeSkin;

public class GuiCustomizeSkinHC extends GuiCustomizeSkin
{
    public static Supplier<? extends GuiScreen> customization;
    public GuiButton renderSpecial;
    public GuiButton overrideCape;
    public GuiButton cbtn;
    public Map<GuiButton, PerUserModule.CTButton> customBtnMap;
    public Map<PerUserModule.CTButton, GuiButton> customCTMap;
    int buttons;
    GuiButton done;
    
    public GuiCustomizeSkinHC(final GuiScreen parentScreenIn) {
        super(parentScreenIn);
        this.customBtnMap = new HashMap<GuiButton, PerUserModule.CTButton>();
        this.customCTMap = new HashMap<PerUserModule.CTButton, GuiButton>();
    }
    
    public GuiButton initializeAdditional(final String text) {
        final GuiButton btn = this.func_189646_b(new GuiButton(64001, this.field_146294_l / 2 - 155 + this.buttons % 2 * 160, this.field_146295_m / 6 + 24 * (this.buttons >> 1), 150, 20, ""));
        btn.field_146126_j = text;
        ++this.buttons;
        if (this.buttons % 2 == 1) {
            final GuiButton done = this.done;
            done.field_146129_i += 24;
        }
        return btn;
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.done = this.field_146292_n.get(this.field_146292_n.size() - 1);
        this.buttons = EnumPlayerModelParts.values().length + 1;
        this.renderSpecial = this.initializeAdditional(I18n.func_135052_a("options.modelPart.hammercore:renderSpecial", new Object[0]) + ": " + I18n.func_135052_a("options.o" + (HCClientOptions.options.renderSpecial ? "n" : "ff"), new Object[0]));
        this.overrideCape = this.initializeAdditional(I18n.func_135052_a("options.modelPart.hammercore:overrideCape", new Object[0]) + ": " + I18n.func_135052_a("options.o" + (HCClientOptions.options.overrideCape ? "n" : "ff"), new Object[0]));
        if (GuiCustomizeSkinHC.customization != null) {
            this.cbtn = this.initializeAdditional("Customizations...");
        }
        this.customBtnMap.clear();
        this.customCTMap.clear();
        if (RenderProxy_Client.module != null) {
            for (final PerUserModule.CTButton btn : RenderProxy_Client.module.getSkinButtons()) {
                final GuiButton k = this.initializeAdditional(btn.getText());
                this.customBtnMap.put(k, btn);
                this.customCTMap.put(btn, k);
            }
        }
    }
    
    protected void func_146284_a(final GuiButton button) throws IOException {
        final HCClientOptions c = HCClientOptions.getOptions();
        if (button == this.renderSpecial) {
            c.renderSpecial = !c.renderSpecial;
            this.renderSpecial.field_146126_j = I18n.func_135052_a("options.modelPart.hammercore:renderSpecial", new Object[0]) + ": " + I18n.func_135052_a("options.o" + (c.renderSpecial ? "n" : "ff"), new Object[0]);
            c.saveAndSendToServer();
        }
        else if (button == this.overrideCape) {
            c.overrideCape = !c.overrideCape;
            this.overrideCape.field_146126_j = I18n.func_135052_a("options.modelPart.hammercore:overrideCape", new Object[0]) + ": " + I18n.func_135052_a("options.o" + (c.overrideCape ? "n" : "ff"), new Object[0]);
            c.saveAndSendToServer();
        }
        else if (this.cbtn != null && button == this.cbtn) {
            this.field_146297_k.func_147108_a((GuiScreen)GuiCustomizeSkinHC.customization.get());
        }
        else if (this.customBtnMap.containsKey(button)) {
            final PerUserModule.CTButton b = this.customBtnMap.get(button);
            if (b == null) {
                return;
            }
            b.click();
            button.field_146126_j = b.getText();
        }
        else {
            super.func_146284_a(button);
        }
    }
}
