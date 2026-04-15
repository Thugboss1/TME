// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.gui;

import java.util.Iterator;
import java.io.IOException;
import java.util.Collection;
import com.google.common.collect.Lists;
import java.util.List;

public class GuiMessage extends blk
{
    private blk parentScreen;
    private String messageLine1;
    private String messageLine2;
    private final List listLines2;
    protected String confirmButtonText;
    private int ticksUntilEnable;
    
    public GuiMessage(final blk parentScreen, final String line1, final String line2) {
        this.listLines2 = Lists.newArrayList();
        this.parentScreen = parentScreen;
        this.messageLine1 = line1;
        this.messageLine2 = line2;
        this.confirmButtonText = cey.a("gui.done", new Object[0]);
    }
    
    public void b() {
        this.n.add(new bjn(0, this.l / 2 - 74, this.m / 6 + 96, this.confirmButtonText));
        this.listLines2.clear();
        this.listLines2.addAll(this.q.c(this.messageLine2, this.l - 50));
    }
    
    protected void a(final bja button) throws IOException {
        Config.getMinecraft().a(this.parentScreen);
    }
    
    public void a(final int mouseX, final int mouseY, final float partialTicks) {
        this.c();
        this.a(this.q, this.messageLine1, this.l / 2, 70, 16777215);
        int var4 = 90;
        for (final String var6 : this.listLines2) {
            this.a(this.q, var6, this.l / 2, var4, 16777215);
            var4 += this.q.a;
        }
        super.a(mouseX, mouseY, partialTicks);
    }
    
    public void setButtonDelay(final int ticksUntilEnable) {
        this.ticksUntilEnable = ticksUntilEnable;
        for (final bja var3 : this.n) {
            var3.l = false;
        }
    }
    
    public void e() {
        super.e();
        final int ticksUntilEnable = this.ticksUntilEnable - 1;
        this.ticksUntilEnable = ticksUntilEnable;
        if (ticksUntilEnable == 0) {
            for (final bja var2 : this.n) {
                var2.l = true;
            }
        }
    }
}
