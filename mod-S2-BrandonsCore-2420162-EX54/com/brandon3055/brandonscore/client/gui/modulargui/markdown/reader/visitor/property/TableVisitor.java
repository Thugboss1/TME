// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property;

import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.MarkdownVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.CellData;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.PiMarkdownReader;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.VAlign;

public abstract class TableVisitor extends PropertyVisitor
{
    @Override
    public abstract void visitColour(final int p0);
    
    @Override
    public abstract void visitBorderColour(final int p0);
    
    public abstract void visitHeadingColour(final int p0);
    
    @Override
    public abstract void visitWidth(final int p0, final boolean p1);
    
    @Override
    public abstract void visitHeight(final int p0);
    
    @Override
    public abstract void visitVertAlign(final VAlign p0);
    
    public abstract void visitRenderCells(final boolean p0);
    
    public abstract void visitTableRow(final String p0);
    
    public void visitXMLTableRow(final int row, final PiMarkdownReader.XMLTableElement.Row rowData) {
    }
    
    @Override
    public abstract void visitLeftPad(final int p0);
    
    @Override
    public abstract void visitRightPad(final int p0);
    
    @Override
    public abstract void visitTopPad(final int p0);
    
    @Override
    public abstract void visitBottomPad(final int p0);
    
    public abstract MarkdownVisitor getCellVisitor(final CellData p0);
}
