// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.visitorimpl;

import java.util.Collection;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.MDElementContainer;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.MarkdownVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.CellData;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.VAlign;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements.TableElement;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.property.TableVisitor;

public class TableVisitorImpl extends TableVisitor
{
    private TableElement element;
    private int cellColour;
    private boolean hasCellColour;
    private int headingColour;
    private boolean hasHeadingColour;
    private int leftPadding;
    private int rightPadding;
    private int topPadding;
    private int bottomPadding;
    private VAlign vertAlignment;
    
    public TableVisitorImpl(final TableElement element) {
        this.cellColour = 0;
        this.hasCellColour = false;
        this.headingColour = 0;
        this.hasHeadingColour = false;
        this.leftPadding = 0;
        this.rightPadding = 0;
        this.topPadding = 0;
        this.bottomPadding = 0;
        this.vertAlignment = VAlign.TOP;
        this.element = element;
    }
    
    @Override
    public void visitColour(final int cellColour) {
        this.cellColour = cellColour;
        this.hasCellColour = true;
    }
    
    @Override
    public void visitBorderColour(final int borderColour) {
        this.element.setColourBorder(borderColour);
    }
    
    @Override
    public void visitHeadingColour(final int headingColour) {
        this.headingColour = headingColour;
        this.hasHeadingColour = true;
    }
    
    @Override
    public void visitWidth(final int width, final boolean screenRelative) {
        this.element.width = width;
        this.element.screenRelativeSize = screenRelative;
    }
    
    @Override
    public void visitHeight(final int height) {
        this.element.height = height;
    }
    
    @Override
    public void visitVertAlign(final VAlign vertAlignment) {
        this.vertAlignment = vertAlignment;
    }
    
    @Override
    public void visitRenderCells(final boolean renderCells) {
        this.element.renderCells = renderCells;
    }
    
    @Override
    public void visitTableRow(final String row) {
    }
    
    @Override
    public void visitLeftPad(final int leftPadding) {
        this.leftPadding = leftPadding;
    }
    
    @Override
    public void visitRightPad(final int rightPadding) {
        this.rightPadding = rightPadding;
    }
    
    @Override
    public void visitTopPad(final int topPadding) {
        this.topPadding = topPadding;
    }
    
    @Override
    public void visitBottomPad(final int bottomPadding) {
        this.bottomPadding = bottomPadding;
    }
    
    @Override
    public MarkdownVisitor getCellVisitor(final CellData data) {
        final TableElement.TableCellContainer tableCell = this.element.getCreateCell(data);
        final MarkdownVisitor visitor = tableCell.createContainer();
        final MDElementContainer container = tableCell.container;
        final int lPad = (data.lPad != -9999) ? data.lPad : this.leftPadding;
        final int rPad = (data.rPad != -9999) ? data.rPad : this.rightPadding;
        final int tPad = (data.tPad != -9999) ? data.tPad : this.topPadding;
        final int bPad = (data.bPad != -9999) ? data.bPad : this.bottomPadding;
        container.setInsets(tPad, lPad, bPad, rPad);
        if (data.colourSet) {
            tableCell.background.setFillColour(0xFF000000 | data.colour);
        }
        else if (this.hasHeadingColour && data.row == 0) {
            tableCell.background.setFillColour(0xFF000000 | this.headingColour);
        }
        else if (this.hasCellColour) {
            tableCell.background.setFillColour(0xFF000000 | this.cellColour);
        }
        if (data.vAlign == null) {
            data.vAlign = this.vertAlignment;
        }
        return visitor;
    }
    
    @Override
    public void endVisit() {
        this.element.invalidProps.addAll(this.invalidCalls.keySet());
    }
}
