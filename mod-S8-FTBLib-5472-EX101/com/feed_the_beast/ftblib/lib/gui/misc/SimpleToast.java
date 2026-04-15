// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.gui.misc;

import net.minecraft.client.audio.SoundHandler;
import com.feed_the_beast.ftblib.lib.gui.GuiIcons;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraft.client.gui.toasts.GuiToast;
import net.minecraft.client.gui.toasts.IToast;

public class SimpleToast implements IToast
{
    private boolean hasPlayedSound;
    
    public SimpleToast() {
        this.hasPlayedSound = false;
    }
    
    public IToast.Visibility func_193653_a(final GuiToast gui, final long delta) {
        GuiHelper.setupDrawing();
        final Minecraft mc = gui.func_192989_b();
        mc.func_110434_K().func_110577_a(SimpleToast.field_193654_a);
        GlStateManager.func_179124_c(1.0f, 1.0f, 1.0f);
        gui.func_73729_b(0, 0, 0, 0, 160, 32);
        final List<String> list = mc.field_71466_p.func_78271_c(this.getSubtitle(), 125);
        final int i = this.isImportant() ? 16746751 : 16776960;
        if (list.size() == 1) {
            mc.field_71466_p.func_78276_b(this.getTitle(), 30, 7, i | 0xFF000000);
            mc.field_71466_p.func_78276_b((String)list.get(0), 30, 18, -1);
        }
        else if (delta < 1500L) {
            final int k = MathHelper.func_76141_d(MathHelper.func_76131_a((1500L - delta) / 300.0f, 0.0f, 1.0f) * 255.0f) << 24 | 0x4000000;
            mc.field_71466_p.func_78276_b(this.getTitle(), 30, 11, i | k);
        }
        else {
            final int i2 = MathHelper.func_76141_d(MathHelper.func_76131_a((delta - 1500L) / 300.0f, 0.0f, 1.0f) * 252.0f) << 24 | 0x4000000;
            int l = 16 - list.size() * mc.field_71466_p.field_78288_b / 2;
            for (final String s : list) {
                mc.field_71466_p.func_78276_b(s, 30, l, 0xFFFFFF | i2);
                l += mc.field_71466_p.field_78288_b;
            }
        }
        if (!this.hasPlayedSound && delta > 0L) {
            this.hasPlayedSound = true;
            this.playSound(mc.func_147118_V());
        }
        RenderHelper.func_74520_c();
        this.getIcon().draw(8, 8, 16, 16);
        return (delta >= 5000L) ? IToast.Visibility.HIDE : IToast.Visibility.SHOW;
    }
    
    public String getTitle() {
        return "<error>";
    }
    
    public String getSubtitle() {
        return "";
    }
    
    public boolean isImportant() {
        return false;
    }
    
    public Icon getIcon() {
        return GuiIcons.INFO;
    }
    
    public void playSound(final SoundHandler handler) {
    }
}
