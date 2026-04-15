// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;

public class HollowRectangleIcon extends Icon
{
    public Color4I color;
    public boolean roundEdges;
    
    public HollowRectangleIcon(final Color4I c, final boolean r) {
        this.color = c;
        this.roundEdges = r;
    }
    
    @Override
    public HollowRectangleIcon copy() {
        return new HollowRectangleIcon(this.color, this.roundEdges);
    }
    
    @Override
    public HollowRectangleIcon withColor(final Color4I color) {
        return new HollowRectangleIcon(color, this.roundEdges);
    }
    
    @Override
    public HollowRectangleIcon withTint(final Color4I c) {
        return this.withColor(this.color.withTint(c));
    }
    
    @Override
    protected void setProperties(final IconProperties properties) {
        super.setProperties(properties);
        this.roundEdges = properties.getBoolean("round_edges", this.roundEdges);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        GuiHelper.drawHollowRect(x, y, w, h, this.color, this.roundEdges);
    }
    
    @Override
    public JsonElement getJson() {
        final JsonObject o = new JsonObject();
        o.addProperty("id", "hollow_rectangle");
        o.add("color", this.color.getJson());
        if (this.roundEdges) {
            o.addProperty("round_edges", Boolean.valueOf(true));
        }
        return (JsonElement)o;
    }
}
