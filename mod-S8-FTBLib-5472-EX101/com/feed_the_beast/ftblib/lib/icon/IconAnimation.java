// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import javax.annotation.Nullable;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class IconAnimation extends Icon
{
    public final List<Icon> list;
    
    public static Icon fromList(final List<Icon> icons, final boolean includeEmpty) {
        final List<Icon> list = new ArrayList<Icon>(icons.size());
        for (final Icon icon : icons) {
            if (icon instanceof IconAnimation) {
                for (final Icon icon2 : ((IconAnimation)icon).list) {
                    if (includeEmpty || !icon2.isEmpty()) {
                        list.add(icon2);
                    }
                }
            }
            else {
                if (!includeEmpty && icon.isEmpty()) {
                    continue;
                }
                list.add(icon);
            }
        }
        if (list.isEmpty()) {
            return IconAnimation.EMPTY;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        return new IconAnimation(list);
    }
    
    private IconAnimation(final List<Icon> l) {
        this.list = l;
    }
    
    @Override
    public boolean isEmpty() {
        return this.list.isEmpty();
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        if (!this.list.isEmpty()) {
            this.list.get((int)(System.currentTimeMillis() / 1000L % this.list.size())).draw(x, y, w, h);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawStatic(final int x, final int y, final int w, final int h) {
        if (!this.list.isEmpty()) {
            this.list.get(0).drawStatic(x, y, w, h);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw3D() {
        if (!this.list.isEmpty()) {
            this.list.get((int)(System.currentTimeMillis() / 1000L % this.list.size())).draw3D();
        }
    }
    
    @Override
    public JsonElement getJson() {
        final JsonObject json = new JsonObject();
        json.addProperty("id", "animation");
        final JsonArray array = new JsonArray();
        for (final Icon icon : this.list) {
            array.add(icon.getJson());
        }
        json.add("icons", (JsonElement)array);
        return (JsonElement)json;
    }
    
    @Override
    public int hashCode() {
        return this.list.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof IconAnimation && this.list.equals(((IconAnimation)o).list));
    }
    
    @Nullable
    @Override
    public Object getIngredient() {
        if (!this.list.isEmpty()) {
            return this.list.get((int)(System.currentTimeMillis() / 1000L % this.list.size())).getIngredient();
        }
        return null;
    }
}
