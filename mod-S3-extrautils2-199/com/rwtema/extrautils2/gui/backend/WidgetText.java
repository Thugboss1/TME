// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.gui.backend;

import java.util.List;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.texture.TextureManager;
import com.rwtema.extrautils2.ExtraUtils2;

public class WidgetText extends WidgetBase implements IWidget
{
    public int align;
    public int color;
    public String msg;
    
    public WidgetText(final int x, final int y, final String msg) {
        this(x, y, msg, ExtraUtils2.proxy.apply(DynamicContainer.STRING_WIDTH_FUNCTION, msg));
    }
    
    public WidgetText(final int x, final int y, final String msg, final int w) {
        this(x, y, w, 9, 1, 4210752, msg);
    }
    
    public WidgetText(final int x, final int y, final int align, final int color, final String msg) {
        this(x, y, msg.length() * 12, 9, align, color, msg);
    }
    
    public WidgetText(final int x, final int y, final int w, final int h, final int align, final int color, final String msg) {
        super(x, y, w, h);
        this.align = align;
        this.color = color;
        this.msg = msg;
    }
    
    public <T extends WidgetText> T setAlign(final int align) {
        this.align = align;
        return (T)this;
    }
    
    public <T extends WidgetText> T setColor(final int color) {
        this.color = color;
        return (T)this;
    }
    
    @Override
    public int getX() {
        return this.x;
    }
    
    @Override
    public int getY() {
        return this.y;
    }
    
    @Override
    public int getW() {
        return this.w;
    }
    
    @Override
    public int getH() {
        return this.h;
    }
    
    public String getMsgClient() {
        return this.msg;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void renderBackground(final TextureManager manager, final DynamicGui gui, final int guiLeft, final int guiTop) {
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        final int x = this.getX() + (1 - this.align) * (this.getW() - gui.getFontRenderer().func_78256_a(this.getMsgClient())) / 2;
        gui.getFontRenderer().func_78276_b(this.getMsgClient(), guiLeft + x, guiTop + this.getY(), 4210752);
        manager.func_110577_a(gui.getWidgetTexture());
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public void addToContainer(final DynamicContainer container) {
    }
    
    @Override
    public List<String> getToolTip() {
        return null;
    }
    
    @Override
    public void addToGui(final DynamicGui gui) {
        super.addToGui(gui);
    }
}
