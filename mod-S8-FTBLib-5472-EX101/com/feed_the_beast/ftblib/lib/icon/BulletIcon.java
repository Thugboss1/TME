// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.BufferBuilder;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;

public class BulletIcon extends Icon
{
    private static final MutableColor4I DEFAULT_COLOR;
    private static final MutableColor4I DEFAULT_COLOR_B;
    private static final MutableColor4I DEFAULT_COLOR_D;
    private Color4I color;
    private Color4I colorB;
    private Color4I colorD;
    private boolean inverse;
    
    public BulletIcon() {
        this.color = Icon.EMPTY;
        this.colorB = Icon.EMPTY;
        this.colorD = Icon.EMPTY;
        this.inverse = false;
    }
    
    @Override
    public BulletIcon copy() {
        final BulletIcon icon = new BulletIcon();
        icon.color = this.color;
        icon.colorB = this.colorB;
        icon.colorD = this.colorD;
        icon.inverse = this.inverse;
        return icon;
    }
    
    public BulletIcon setColor(final Color4I col) {
        this.color = col;
        if (this.color.isEmpty()) {
            return this;
        }
        MutableColor4I c = this.color.mutable();
        c.addBrightness(18);
        this.colorB = c.copy();
        c = this.color.mutable();
        c.addBrightness(-18);
        this.colorD = c.copy();
        return this;
    }
    
    @Override
    public BulletIcon withColor(final Color4I col) {
        return this.copy().setColor(col);
    }
    
    @Override
    public BulletIcon withTint(final Color4I c) {
        return this.withColor(this.color.withTint(c));
    }
    
    public BulletIcon setInverse(final boolean v) {
        this.inverse = v;
        return this;
    }
    
    @Override
    protected void setProperties(final IconProperties properties) {
        super.setProperties(properties);
        this.inverse = properties.getBoolean("inverse", this.inverse);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        Color4I c;
        Color4I cb;
        Color4I cd;
        if (this.color.isEmpty()) {
            c = BulletIcon.DEFAULT_COLOR;
            cb = BulletIcon.DEFAULT_COLOR_B;
            cd = BulletIcon.DEFAULT_COLOR_D;
        }
        else {
            c = this.color;
            cb = this.colorB;
            cd = this.colorD;
        }
        GlStateManager.func_179090_x();
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder buffer = tessellator.func_178180_c();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181706_f);
        GuiHelper.addRectToBuffer(buffer, x, y + 1, 1, h - 2, this.inverse ? cd : cb);
        GuiHelper.addRectToBuffer(buffer, x + w - 1, y + 1, 1, h - 2, this.inverse ? cb : cd);
        GuiHelper.addRectToBuffer(buffer, x + 1, y, w - 2, 1, this.inverse ? cd : cb);
        GuiHelper.addRectToBuffer(buffer, x + 1, y + h - 1, w - 2, 1, this.inverse ? cb : cd);
        GuiHelper.addRectToBuffer(buffer, x + 1, y + 1, w - 2, h - 2, c);
        tessellator.func_78381_a();
        GlStateManager.func_179098_w();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public JsonElement getJson() {
        final JsonObject o = new JsonObject();
        o.addProperty("id", "bullet");
        if (!this.color.isEmpty()) {
            o.add("color", this.color.getJson());
        }
        return (JsonElement)o;
    }
    
    static {
        DEFAULT_COLOR = Color4I.rgb(15592941).mutable();
        DEFAULT_COLOR_B = Color4I.rgb(16777215).mutable();
        DEFAULT_COLOR_D = Color4I.rgb(14540253).mutable();
    }
}
