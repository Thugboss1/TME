// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders.gui;

public class GuiButtonDownloadShaders extends bja
{
    public GuiButtonDownloadShaders(final int buttonID, final int xPos, final int yPos) {
        super(buttonID, xPos, yPos, 22, 20, "");
    }
    
    public void a(final bib mc, final int mouseX, final int mouseY, final float partialTicks) {
        if (!this.m) {
            return;
        }
        super.a(mc, mouseX, mouseY, partialTicks);
        final nf locTexture = new nf("optifine/textures/icons.png");
        mc.N().a(locTexture);
        bus.c(1.0f, 1.0f, 1.0f, 1.0f);
        this.b(this.h + 3, this.i + 2, 0, 0, 16, 16);
    }
}
