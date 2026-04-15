// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting.jei;

import javax.annotation.Nonnull;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import mezz.jei.api.gui.IDrawable;

public class DrawableConcat implements IDrawable
{
    final List<Entry> entryList;
    
    public DrawableConcat() {
        this(new ArrayList<Entry>());
    }
    
    public DrawableConcat(final List<Entry> entryList) {
        this.entryList = entryList;
    }
    
    public DrawableConcat add(final IDrawable drawable, final int x_offset, final int y_offset) {
        this.entryList.add(new Entry(drawable, x_offset, y_offset));
        return this;
    }
    
    public int getWidth() {
        int w = 0;
        for (final Entry entry : this.entryList) {
            w = Math.max(w, entry.offset_x + entry.drawable.getWidth());
        }
        return w;
    }
    
    public int getHeight() {
        int h = 0;
        for (final Entry entry : this.entryList) {
            h = Math.max(h, entry.offset_y + entry.drawable.getHeight());
        }
        return h;
    }
    
    public void draw(@Nonnull final Minecraft minecraft) {
        this.draw(minecraft, 0, 0);
    }
    
    public void draw(@Nonnull final Minecraft minecraft, final int xOffset, final int yOffset) {
        for (final Entry entry : this.entryList) {
            entry.drawable.draw(minecraft, entry.offset_x + xOffset, entry.offset_y + yOffset);
        }
    }
    
    public static class Entry
    {
        final IDrawable drawable;
        final int offset_x;
        final int offset_y;
        
        public Entry(final IDrawable drawable, final int offset_x, final int offset_y) {
            this.drawable = drawable;
            this.offset_x = offset_x;
            this.offset_y = offset_y;
        }
    }
}
