// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib;

public class CellData
{
    public final int column;
    public final int row;
    public int colour;
    public boolean colourSet;
    public int lPad;
    public int rPad;
    public int tPad;
    public int bPad;
    public HAlign hAlign;
    public VAlign vAlign;
    public String readerCellContent;
    
    public CellData(final int column, final int row) {
        this.colour = 0;
        this.colourSet = false;
        this.lPad = -9999;
        this.rPad = -9999;
        this.tPad = -9999;
        this.bPad = -9999;
        this.hAlign = HAlign.LEFT;
        this.vAlign = null;
        this.column = column;
        this.row = row;
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof CellData && (obj == this || (((CellData)obj).column == this.column && ((CellData)obj).row == this.row));
    }
}
