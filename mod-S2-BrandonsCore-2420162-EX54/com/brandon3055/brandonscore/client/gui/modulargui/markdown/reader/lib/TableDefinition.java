// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib;

import java.util.LinkedList;
import java.util.List;

public class TableDefinition
{
    public boolean hasHeading;
    public List<ColumnDef> columns;
    public boolean isXML;
    public String rawMDDeliminator;
    
    public TableDefinition(final boolean isXML) {
        this.hasHeading = false;
        this.columns = new LinkedList<ColumnDef>();
        this.rawMDDeliminator = null;
        this.isXML = isXML;
    }
    
    public void addColumn(final int width, final boolean fixedWidth, final HAlign align) {
        this.columns.add(new ColumnDef(width, fixedWidth, align));
    }
    
    public TableDefinition setRawMDDeliminator(final String rawMDDeliminator) {
        this.rawMDDeliminator = rawMDDeliminator;
        return this;
    }
    
    public static class ColumnDef
    {
        public int width;
        public boolean fixedWidth;
        public HAlign align;
        
        public ColumnDef(final int width, final boolean fixedWidth, final HAlign align) {
            this.width = width;
            this.fixedWidth = fixedWidth;
            this.align = align;
        }
    }
}
