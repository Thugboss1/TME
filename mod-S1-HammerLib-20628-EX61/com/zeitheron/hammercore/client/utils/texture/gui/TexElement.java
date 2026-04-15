// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.gui;

import net.minecraft.client.gui.Gui;
import java.util.Iterator;
import java.util.ArrayList;
import java.awt.Rectangle;
import com.zeitheron.hammercore.lib.zlib.tuple.TwoTuple;
import java.util.List;

public class TexElement
{
    public final List<TwoTuple<Rectangle, Integer>> parts;
    public final DynGuiTex tex;
    
    public TexElement(final DynGuiTex tex) {
        this.parts = new ArrayList<TwoTuple<Rectangle, Integer>>();
        this.tex = tex;
    }
    
    public boolean intersects(final int x, final int y, final int w, final int h) {
        final Rectangle rect = new Rectangle(x, y, w, h);
        for (final TwoTuple<Rectangle, Integer> p : this.parts) {
            if (p.get1().intersects(rect)) {
                return true;
            }
        }
        return false;
    }
    
    public void render(final int x, final int y) {
        for (int i = 0; i < this.parts.size(); ++i) {
            final TwoTuple<Rectangle, Integer> p = this.parts.get(i);
            final Rectangle r = p.get1();
            Gui.func_73734_a(x + r.x, y + r.y, x + r.x + r.width, y + r.y + r.height, this.tex.theme.getColor(p.get2()));
        }
    }
}
