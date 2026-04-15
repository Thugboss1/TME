// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.gui.impl;

import net.minecraft.client.gui.GuiMainMenu;
import com.zeitheron.hammercore.lib.zlib.utils.MD5;
import com.zeitheron.hammercore.client.HCClientOptions;
import java.io.IOException;
import java.util.Arrays;
import net.minecraft.client.gui.GuiTextField;
import net.minecraft.client.gui.GuiScreen;

public class GuiConfirmAuthority extends GuiScreen
{
    public GuiTextField field;
    
    public void func_73866_w_() {
        super.func_73866_w_();
        (this.field = new GuiTextField(0, this.field_146289_q, this.field_146294_l / 4, this.field_146295_m / 2 - 10, this.field_146294_l / 2, 20)).func_146203_f(200);
    }
    
    public void func_73863_a(final int mouseX, final int mouseY, final float partialTicks) {
        this.func_146276_q_();
        super.func_73863_a(mouseX, mouseY, partialTicks);
        String ao = this.field_146297_k.func_110432_I().func_111285_a();
        if (ao.endsWith("s")) {
            ao += "'";
        }
        else {
            ao += "'s";
        }
        this.func_73732_a(this.field_146289_q, "You logged in from " + ao + " account.", this.field_146294_l / 2, this.field_146295_m / 2 - 10 - this.field_146289_q.field_78288_b * 3, 16777215);
        this.func_73732_a(this.field_146289_q, "Please confirm that this is really you.", this.field_146294_l / 2, this.field_146295_m / 2 - 10 - this.field_146289_q.field_78288_b * 2 + 4, 16777215);
        final String text = this.field.func_146179_b();
        if (!func_146272_n()) {
            this.field.func_146180_a(passcode(text));
        }
        this.field.func_146194_f();
        this.field.func_146180_a(text);
    }
    
    public static String passcode(final String text) {
        final byte[] nt = new byte[text.length()];
        Arrays.fill(nt, (byte)42);
        return new String(nt);
    }
    
    protected void func_73864_a(final int mouseX, final int mouseY, final int mouseButton) throws IOException {
        this.field.func_146192_a(mouseX, mouseY, mouseButton);
    }
    
    protected void func_73869_a(final char typedChar, final int keyCode) throws IOException {
        if (this.field.func_146201_a(typedChar, keyCode) && HCClientOptions.checkAuthority(this.field.func_146179_b())) {
            HCClientOptions.getOptions().authority = MD5.encrypt(this.field.func_146179_b());
            HCClientOptions.getOptions().save();
            this.field_146297_k.func_147108_a((GuiScreen)new GuiMainMenu());
        }
    }
}
