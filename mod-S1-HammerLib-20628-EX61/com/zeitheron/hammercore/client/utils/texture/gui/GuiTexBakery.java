// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.gui;

import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;
import java.awt.Rectangle;

public class GuiTexBakery
{
    private final DynGuiTex tex;
    
    public GuiTexBakery() {
        this.tex = new DynGuiTex();
    }
    
    public static GuiTexBakery start() {
        return new GuiTexBakery();
    }
    
    public DynGuiTex bake() {
        return this.tex;
    }
    
    public GuiTexBakery body(final int x, final int y, final int w, final int h) {
        final TexElement e = new TexElement(this.tex);
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 2, y + 2, w - 3, h - 3), 3));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 1, y + 1, 1, 1), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 1, y + h - 3, 1, 1), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 2, y + h - 2, 1, 1), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + w - 2, y + h - 2, 1, 1), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + w - 3, y + 1, 1, 1), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + w - 2, y + 2, 1, 1), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 2, y, w - 5, 1), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x, y + 2, 1, h - 5), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 3, y + h - 1, w - 5, 1), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + w - 1, y + 3, 1, h - 5), 0));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 3, y + 3, 1, 1), 1));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 2, y + 1, w - 5, 2), 1));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 1, y + 2, 2, h - 5), 1));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + w - 4, y + h - 4, 1, 1), 2));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 3, y + h - 3, w - 5, 2), 2));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + w - 3, y + 3, 2, h - 5), 2));
        this.tex.elements.add(0, e);
        return this;
    }
    
    public GuiTexBakery slot(final int x, final int y) {
        return this.slot(x, y, 18, 18);
    }
    
    public GuiTexBakery slot(final int x, final int y, final int w, final int h) {
        TexElement e = null;
        for (int i = 0; i < this.tex.elements.size(); ++i) {
            final TexElement te = this.tex.elements.get(i);
            if (te.intersects(x, y, w, h)) {
                e = te;
                break;
            }
        }
        if (e == null) {
            e = new TexElement(this.tex);
        }
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + w - 1, y, 1, 1), 6));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x, y + h - 1, 1, 1), 6));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x, y, w - 1, h - 1), 5));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 1, y + 1, w - 1, h - 1), 4));
        e.parts.add(new TwoTuple<Rectangle, Integer>(new Rectangle(x + 1, y + 1, w - 2, h - 2), 6));
        if (!this.tex.elements.contains(e)) {
            this.tex.elements.add(e);
        }
        return this;
    }
}
