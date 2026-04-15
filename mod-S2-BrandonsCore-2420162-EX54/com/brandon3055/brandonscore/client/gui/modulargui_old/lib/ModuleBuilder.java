// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui_old.lib;

import java.util.Iterator;
import com.brandon3055.brandonscore.client.gui.modulargui_old.ModuleManager;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui_old.MGuiElementBase;
import java.util.LinkedList;

public class ModuleBuilder
{
    public static class EqualColumns
    {
        private final int xPos;
        private final int yPos;
        private final int columns;
        private final int elementWidth;
        private final int elementHeight;
        public int builderEndY;
        private int elementSpacing;
        private int index;
        private LinkedList<MGuiElementBase> elements;
        
        public EqualColumns(final int xPos, final int yPos, final int columns, final int elementWidth, final int elementHeight, final int elementSpacing) {
            this.index = 0;
            this.elements = new LinkedList<MGuiElementBase>();
            this.xPos = xPos;
            this.yPos = yPos;
            this.columns = columns;
            this.elementWidth = elementWidth;
            this.elementHeight = elementHeight;
            this.builderEndY = yPos;
            this.elementSpacing = elementSpacing;
        }
        
        public void add(final MGuiElementBase element) {
            final int column = this.index % this.columns;
            final int row = this.index / this.columns;
            element.xSize = this.elementWidth;
            element.ySize = this.elementHeight;
            element.xPos = this.xPos + column * this.elementWidth + column * this.elementSpacing;
            element.yPos = this.yPos + row * this.elementHeight + row * this.elementSpacing;
            this.builderEndY = element.yPos + element.ySize;
            this.elements.add(element);
            ++this.index;
        }
        
        public List<MGuiElementBase> finish() {
            return this.elements;
        }
        
        public void finish(final ModuleManager manager, final int level) {
            for (final MGuiElementBase elementBase : this.elements) {
                manager.add(elementBase, level);
            }
        }
    }
    
    public static class RawColumns
    {
        private final int xPos;
        private final int yPos;
        private final int columns;
        public int builderEndY;
        private int elementHeight;
        private int elementSpacing;
        private int index;
        private int lastLevelY;
        private LinkedList<MGuiElementBase> elements;
        
        public RawColumns(final int xPos, final int yPos, final int columns, final int elementHeight, final int elementSpacing) {
            this.index = 0;
            this.lastLevelY = 0;
            this.elements = new LinkedList<MGuiElementBase>();
            this.xPos = xPos;
            this.yPos = yPos;
            this.columns = columns;
            this.builderEndY = yPos;
            this.elementHeight = elementHeight;
            this.elementSpacing = elementSpacing;
        }
        
        public void add(final MGuiElementBase element) {
            final int column = this.index % this.columns;
            final int row = this.index / this.columns;
            int columnPos = this.xPos;
            if (column > 0) {
                columnPos = this.elements.getLast().xPos + this.elements.getLast().xSize;
            }
            element.moveBy(columnPos + this.elementSpacing - element.xPos, this.yPos + row * this.elementHeight + row * this.elementSpacing - element.yPos);
            this.builderEndY = element.yPos + this.elementHeight;
            this.elements.add(element);
            ++this.index;
        }
        
        public List<MGuiElementBase> finish() {
            return this.elements;
        }
        
        public void finish(final ModuleManager manager, final int level) {
            for (final MGuiElementBase elementBase : this.elements) {
                manager.add(elementBase, level);
            }
        }
    }
}
