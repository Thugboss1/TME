// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils.texture.gui;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import com.zeitheron.hammercore.client.utils.texture.gui.theme.GuiTheme;

public class DynGuiTex
{
    public GuiTheme theme;
    public List<TexElement> elements;
    
    public DynGuiTex() {
        this.theme = GuiTheme.current();
        this.elements = new ArrayList<TexElement>();
    }
    
    boolean intersects(final int x, final int y, final int w, final int h) {
        for (final TexElement elem : this.elements) {
            if (elem.intersects(x, y, w, h)) {
                return true;
            }
        }
        return false;
    }
    
    public void render(final int x, final int y) {
        for (int i = 0; i < this.elements.size(); ++i) {
            this.elements.get(i).render(x, y);
        }
    }
}
