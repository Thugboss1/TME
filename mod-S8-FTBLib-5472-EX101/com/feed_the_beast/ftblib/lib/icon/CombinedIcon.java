// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class CombinedIcon extends Icon
{
    public final List<Icon> list;
    
    public static Icon getCombined(final Collection<Icon> icons) {
        final List<Icon> list = new ArrayList<Icon>(icons.size());
        for (final Icon icon : icons) {
            if (!icon.isEmpty()) {
                list.add(icon);
            }
        }
        if (list.isEmpty()) {
            return CombinedIcon.EMPTY;
        }
        if (list.size() == 1) {
            return list.get(0);
        }
        return new CombinedIcon(list);
    }
    
    CombinedIcon(final Collection<Icon> icons) {
        this.list = new ArrayList<Icon>(icons.size());
        for (final Icon icon : icons) {
            if (!icon.isEmpty()) {
                this.list.add(icon);
            }
        }
    }
    
    CombinedIcon(final Icon o1, final Icon o2) {
        (this.list = new ArrayList<Icon>(2)).add(o1);
        this.list.add(o2);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw(final int x, final int y, final int w, final int h) {
        for (final Icon icon : this.list) {
            icon.draw(x, y, w, h);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void drawStatic(final int x, final int y, final int w, final int h) {
        for (final Icon icon : this.list) {
            icon.drawStatic(x, y, w, h);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void draw3D() {
        for (final Icon icon : this.list) {
            icon.draw3D();
        }
    }
    
    @Override
    public JsonElement getJson() {
        final JsonArray json = new JsonArray();
        for (final Icon o : this.list) {
            json.add(o.getJson());
        }
        return (JsonElement)json;
    }
    
    @Override
    public int hashCode() {
        return this.list.hashCode();
    }
    
    @Override
    public boolean equals(final Object o) {
        return o == this || (o instanceof CombinedIcon && this.list.equals(((CombinedIcon)o).list));
    }
}
