// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.GlStateManager;
import com.feed_the_beast.ftblib.lib.gui.GuiHelper;

public class IconWithBorder extends IconWithParent
{
    public static final Icon BUTTON_GRAY;
    public static final Icon BUTTON_RED;
    public static final Icon BUTTON_GREEN;
    public static final Icon BUTTON_BLUE;
    public static final Icon BUTTON_ROUND_GRAY;
    public static final Icon BUTTON_ROUND_RED;
    public static final Icon BUTTON_ROUND_GREEN;
    public static final Icon BUTTON_ROUND_BLUE;
    public Color4I color;
    public boolean roundEdges;
    
    IconWithBorder(final Icon i, final Color4I c, final boolean r) {
        super(i);
        this.color = c;
        this.roundEdges = r;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        this.parent.draw(x + 1, y + 1, w - 2, h - 2);
        GuiHelper.drawHollowRect(x, y, w, h, this.color, this.roundEdges);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
    }
    
    @Override
    public JsonElement getJson() {
        final JsonObject o = new JsonObject();
        o.addProperty("id", "border");
        o.add("icon", this.parent.getJson());
        o.add("color", this.color.getJson());
        if (this.roundEdges) {
            o.addProperty("round_edges", Boolean.valueOf(true));
        }
        return (JsonElement)o;
    }
    
    @Override
    public IconWithBorder copy() {
        return new IconWithBorder(this.parent.copy(), this.color.copy(), this.roundEdges);
    }
    
    @Override
    public IconWithBorder withTint(final Color4I c) {
        return new IconWithBorder(this.parent, this.color.withTint(c), this.roundEdges);
    }
    
    @Override
    public IconWithBorder withColor(final Color4I c) {
        return new IconWithBorder(this.parent, c, this.roundEdges);
    }
    
    static {
        BUTTON_GRAY = Color4I.rgb(2171169).withBorder(Color4I.rgb(1315860), false);
        BUTTON_RED = Color4I.rgb(1409462).withBorder(Color4I.rgb(12531494), false);
        BUTTON_GREEN = Color4I.rgb(10012160).withBorder(Color4I.rgb(4425472), false);
        BUTTON_BLUE = Color4I.rgb(8439794).withBorder(Color4I.rgb(1409462), false);
        BUTTON_ROUND_GRAY = Color4I.rgb(2171169).withBorder(Color4I.rgb(1315860), true);
        BUTTON_ROUND_RED = Color4I.rgb(1409462).withBorder(Color4I.rgb(12531494), true);
        BUTTON_ROUND_GREEN = Color4I.rgb(10012160).withBorder(Color4I.rgb(4425472), true);
        BUTTON_ROUND_BLUE = Color4I.rgb(8439794).withBorder(Color4I.rgb(1409462), true);
    }
}
