// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class IconWithPadding extends IconWithParent
{
    public int padding;
    
    IconWithPadding(final Icon p, final int b) {
        super(p);
        this.padding = b;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(int x, int y, int w, int h) {
        x += this.padding;
        y += this.padding;
        w -= this.padding * 2;
        h -= this.padding * 2;
        this.parent.draw(x, y, w, h);
    }
    
    @Override
    public JsonElement getJson() {
        if (this.padding == 0) {
            return this.parent.getJson();
        }
        final JsonObject json = new JsonObject();
        json.addProperty("id", "padding");
        json.addProperty("padding", (Number)this.padding);
        json.add("parent", this.parent.getJson());
        return (JsonElement)json;
    }
    
    @Override
    public IconWithPadding copy() {
        return new IconWithPadding(this.parent.copy(), this.padding);
    }
    
    @Override
    public IconWithPadding withTint(final Color4I color) {
        return new IconWithPadding(this.parent.withTint(color), this.padding);
    }
    
    @Override
    public IconWithPadding withColor(final Color4I color) {
        return new IconWithPadding(this.parent.withColor(color), this.padding);
    }
}
