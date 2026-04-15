// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.gui.modwiki.elements;

import java.util.LinkedList;
import net.minecraft.client.gui.Gui;

@Deprecated
public class ElementBase extends Gui
{
    protected LinkedList<ElementBase> childElements;
    public int ySize;
    public int xSize;
    
    public ElementBase() {
        this.childElements = new LinkedList<ElementBase>();
    }
    
    public <T extends ElementBase> T addChiled(final T element) {
        this.childElements.add(element);
        return element;
    }
    
    public int getXSize() {
        return this.xSize;
    }
    
    public int getYSize() {
        return this.ySize;
    }
}
