// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class PartIcon extends IconWithParent
{
    public final Icon parent;
    public int textureWidth;
    public int textureHeight;
    public int posX;
    public int posY;
    public int corner;
    public int width;
    public int height;
    private Icon all;
    private Icon middleU;
    private Icon middleD;
    private Icon middleL;
    private Icon middleR;
    private Icon cornerNN;
    private Icon cornerPN;
    private Icon cornerNP;
    private Icon cornerPP;
    private Icon center;
    
    public PartIcon(final Icon icon, final int x, final int y, final int w, final int h, final int c) {
        super(icon);
        this.parent = icon;
        this.textureWidth = 256;
        this.textureHeight = 256;
        this.posX = x;
        this.posY = y;
        this.width = w;
        this.height = h;
        this.corner = c;
        this.updateParts();
    }
    
    public PartIcon(final Icon icon) {
        this(icon, 0, 0, 256, 256, 6);
    }
    
    public PartIcon setTextureSize(final int w, final int h) {
        this.textureWidth = w;
        this.textureHeight = h;
        return this;
    }
    
    private Icon get(final int x, final int y, final int w, final int h) {
        return this.parent.withUV(this.posX + x, this.posY + y, w, h, this.textureWidth, this.textureHeight);
    }
    
    public void updateParts() {
        final int mw = this.width - this.corner * 2;
        final int mh = this.height - this.corner * 2;
        this.all = this.get(0, 0, this.width, this.height);
        this.middleU = this.get(this.corner, 0, mw, this.corner);
        this.middleD = this.get(this.corner, this.height - this.corner, mw, this.corner);
        this.middleL = this.get(0, this.corner, this.corner, mh);
        this.middleR = this.get(this.width - this.corner, this.corner, this.corner, mh);
        this.cornerNN = this.get(0, 0, this.corner, this.corner);
        this.cornerPN = this.get(this.width - this.corner, 0, this.corner, this.corner);
        this.cornerNP = this.get(0, this.height - this.corner, this.corner, this.corner);
        this.cornerPP = this.get(this.width - this.corner, this.height - this.corner, this.corner, this.corner);
        this.center = this.get(this.corner, this.corner, mw, mh);
    }
    
    @Override
    public PartIcon copy() {
        final PartIcon icon = new PartIcon(this.parent.copy());
        icon.posX = this.posX;
        icon.posY = this.posY;
        icon.width = this.width;
        icon.height = this.height;
        icon.corner = this.corner;
        icon.textureWidth = this.textureWidth;
        icon.textureHeight = this.textureHeight;
        return icon;
    }
    
    @Override
    protected void setProperties(final IconProperties properties) {
        super.setProperties(properties);
        this.posX = properties.getInt("x", this.posX);
        this.posY = properties.getInt("y", this.posY);
        this.width = properties.getInt("width", this.height);
        this.height = properties.getInt("height", this.height);
        this.corner = properties.getInt("corner", this.corner);
        this.textureWidth = properties.getInt("texture_w", this.textureWidth);
        this.textureHeight = properties.getInt("texture_h", this.textureHeight);
        final String s = properties.getString("pos", "");
        if (!s.isEmpty()) {
            final String[] s2 = s.split(",", 4);
            if (s2.length == 4) {
                this.posX = Integer.parseInt(s2[0]);
                this.posY = Integer.parseInt(s2[1]);
                this.width = Integer.parseInt(s2[2]);
                this.height = Integer.parseInt(s2[3]);
            }
        }
        this.updateParts();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void bindTexture() {
        this.parent.bindTexture();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        this.bindTexture();
        if (w == this.width && h == this.height) {
            this.all.draw(x, y, w, h);
            return;
        }
        final int c = this.corner;
        final int mw = w - c * 2;
        final int mh = h - c * 2;
        this.middleU.draw(x + c, y, mw, c);
        this.middleR.draw(x + w - c, y + c, c, mh);
        this.middleD.draw(x + c, y + h - c, mw, c);
        this.middleL.draw(x, y + c, c, mh);
        this.cornerNN.draw(x, y, c, c);
        this.cornerNP.draw(x, y + h - c, c, c);
        this.cornerPN.draw(x + w - c, y, c, c);
        this.cornerPP.draw(x + w - c, y + h - c, c, c);
        this.center.draw(x + c, y + c, mw, mh);
    }
    
    @Override
    public JsonElement getJson() {
        final JsonObject json = new JsonObject();
        json.addProperty("id", "part");
        json.add("parent", this.parent.getJson());
        json.addProperty("x", (Number)this.posX);
        json.addProperty("y", (Number)this.posY);
        json.addProperty("width", (Number)this.width);
        json.addProperty("height", (Number)this.height);
        json.addProperty("corner", (Number)this.corner);
        json.addProperty("texture_width", (Number)this.textureWidth);
        json.addProperty("texture_height", (Number)this.textureHeight);
        return (JsonElement)json;
    }
}
