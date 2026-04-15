// 
// Decompiled by Procyon v0.6.0
// 

package org.rhino.vkfeed.gui;

import java.io.IOException;
import java.net.URL;
import java.net.URI;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.OpenGlHelper;
import org.rhino.vkfeed.VKFeedMod;
import org.lwjgl.opengl.GL11;
import org.rhino.vkfeed.content.Feed;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.gui.GuiScreen;

@SideOnly(Side.CLIENT)
public class GuiVKFeed extends GuiScreen
{
    private static final int CONTENT_WIDTH = 160;
    private static final int CONTENT_HEIGHT = 110;
    private final Feed feed;
    private Rect formRect;
    private Rect logoRect;
    private Rect imageRect;
    
    public GuiVKFeed(final Feed feed) {
        this.feed = feed;
        this.setTextureLinearFiler(this.feed.getLogo().func_110552_b());
        this.setTextureLinearFiler(this.feed.getImg().func_110552_b());
    }
    
    private void setTextureLinearFiler(final int textureID) {
        GL11.glBindTexture(3553, textureID);
        GL11.glTexParameteri(3553, 10241, 9729);
        GL11.glTexParameteri(3553, 10240, 9729);
    }
    
    public void func_73866_w_() {
        super.func_73866_w_();
        this.field_146292_n.clear();
        final int w = 178;
        final int h = 166;
        this.formRect = new Rect((this.field_146294_l - w) / 2, (this.field_146295_m - h) / 2, w, h);
        this.imageRect = new Rect(this.formRect.x + 9, this.formRect.y + 23, 160, 110);
        this.logoRect = new Rect(this.formRect.x + 4, this.formRect.y + 3, 16, 16);
        this.field_146292_n.add(new GuiBtnClose(0, this.formRect.x + this.formRect.width - 8, this.formRect.y - 8, this.feed.getStyle().getBtnClose()));
        this.field_146292_n.add(new GuiBtnMoreInfo(1, this.formRect.x + 44, this.formRect.y + 140, this.feed.getStyle().getBtnMoreInfo()));
        this.field_146292_n.add(new GuiBtnIgnore(2, this.formRect.x + 8, this.formRect.y + 157, VKFeedMod.isIgnoreFeed(), this.feed.getStyle().getBtnIgnore()));
    }
    
    public void func_73863_a(final int p_73863_1_, final int p_73863_2_, final float p_73863_3_) {
        this.func_146276_q_();
        GL11.glEnable(3042);
        OpenGlHelper.func_148821_a(770, 771, 1, 0);
        GL11.glBlendFunc(770, 771);
        GL11.glColor4f(1.0f, 1.0f, 1.0f, 1.0f);
        this.field_146297_k.field_71446_o.func_110577_a(this.feed.getStyle().getForm());
        this.func_73729_b(this.formRect.x, this.formRect.y, 0, 0, this.formRect.width, this.formRect.height);
        GL11.glBindTexture(3553, this.feed.getLogo().func_110552_b());
        this.drawTexturedModalRect(this.logoRect.x, this.logoRect.y, this.logoRect.width, this.logoRect.height);
        GL11.glBindTexture(3553, this.feed.getImg().func_110552_b());
        this.drawTexturedModalRect(this.imageRect.x, this.imageRect.y, this.imageRect.width, this.imageRect.height);
        super.func_73863_a(p_73863_1_, p_73863_2_, p_73863_3_);
    }
    
    public void drawTexturedModalRect(final int x, final int y, final int w, final int h) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder b = tessellator.func_178180_c();
        b.func_181668_a(7, DefaultVertexFormats.field_181707_g);
        b.func_181662_b((double)(x + 0), (double)(y + h), 0.0).func_187315_a(0.0, 1.0).func_181675_d();
        b.func_181662_b((double)(x + w), (double)(y + h), 0.0).func_187315_a(1.0, 1.0).func_181675_d();
        b.func_181662_b((double)(x + w), (double)(y + 0), 0.0).func_187315_a(1.0, 0.0).func_181675_d();
        b.func_181662_b((double)(x + 0), (double)(y + 0), 0.0).func_187315_a(0.0, 0.0).func_181675_d();
        tessellator.func_78381_a();
    }
    
    protected void func_146284_a(final GuiButton button) {
        switch (button.field_146127_k) {
            case 0: {
                this.closeGui();
                break;
            }
            case 1: {
                try {
                    final Class<?> oclass = Class.forName("java.awt.Desktop");
                    final Object object = oclass.getMethod("getDesktop", (Class<?>[])new Class[0]).invoke(null, new Object[0]);
                    oclass.getMethod("browse", URI.class).invoke(object, new URL(this.feed.getURL()).toURI());
                }
                catch (final Throwable throwable) {
                    this.feed.getLogger().error("Couldn't open link", throwable);
                }
                break;
            }
            case 2: {
                final GuiBtnIgnore btn = this.field_146292_n.get(2);
                btn.setChecked(!btn.isChecked());
                break;
            }
        }
    }
    
    public void func_146281_b() {
        super.func_146281_b();
        if (VKFeedMod.setIgnoreFeed(this.field_146292_n.get(2).isChecked()) | VKFeedMod.setLastFeedID(this.feed.getID())) {
            VKFeedMod.saveConfiguration();
        }
    }
    
    protected void func_73864_a(final int x, final int y, final int mode) throws IOException {
        super.func_73864_a(x, y, mode);
        if (mode == 0 && (x < this.formRect.x || x > this.formRect.x + this.formRect.width || y < this.formRect.y || y > this.formRect.y + this.formRect.height)) {
            this.closeGui();
        }
    }
    
    protected void closeGui() {
        this.field_146297_k.func_147108_a((GuiScreen)null);
        this.field_146297_k.func_71381_h();
    }
    
    private static class Rect
    {
        private final int x;
        private final int y;
        private final int width;
        private final int height;
        
        public Rect(final int x, final int y, final int width, final int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
    }
}
