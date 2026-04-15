// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.client.gui.modulargui.markdown.mdelements;

import com.brandon3055.brandonscore.client.gui.modulargui.markdown.MDElementFactory;
import com.brandon3055.brandonscore.client.gui.modulargui.MGuiElementBase;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.visitor.MarkdownVisitor;
import com.brandon3055.brandonscore.client.gui.modulargui.guielements.GuiBorderedRect;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.HAlign;
import com.brandon3055.brandonscore.utils.DataUtils;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.CellData;
import net.minecraft.client.Minecraft;
import java.util.Iterator;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.VAlign;
import codechicken.lib.math.MathHelper;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.LayoutHelper;
import java.util.ArrayList;
import java.util.List;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.reader.lib.TableDefinition;
import com.brandon3055.brandonscore.client.gui.modulargui.markdown.MDElementContainer;

public class TableElement extends MDElementBase<TableElement>
{
    public int rows;
    public int columns;
    public boolean renderCells;
    private MDElementContainer container;
    public TableDefinition definition;
    private List<TableCellContainer> tableCells;
    private int[] rowLines;
    private int[] columnLines;
    
    public TableElement(final MDElementContainer container, final TableDefinition definition) {
        this.rows = 0;
        this.columns = 0;
        this.renderCells = true;
        this.tableCells = new ArrayList<TableCellContainer>();
        this.rowLines = new int[0];
        this.columnLines = new int[0];
        final int n = 1;
        this.topPad = n;
        this.rightPad = n;
        this.leftPad = n;
        this.bottomPad = n;
        this.container = container;
        this.definition = definition;
        this.width = 100;
        this.screenRelativeSize = true;
    }
    
    @Override
    public void layoutElement(final LayoutHelper layout, final List<MDElementBase> lineElement) {
        int width = this.screenRelativeSize ? ((int)(MathHelper.clip(this.width / 100.0, 0.0, 1.0) * layout.getWidth())) : MathHelper.clip(this.width, 0, layout.getWidth());
        this.rowLines = new int[this.rows + 1];
        this.columnLines = new int[this.columns + 1];
        final int cbw = this.renderCells ? 1 : 0;
        width -= cbw * (this.columns + 1);
        double dynamicWidth = width;
        double dynamicRange = 0.0;
        boolean dynamic = false;
        for (final TableDefinition.ColumnDef data : this.definition.columns) {
            if (data.fixedWidth) {
                dynamicWidth -= data.width;
            }
            else {
                dynamicRange += data.width;
                dynamic = true;
            }
        }
        final int[] xOffsets = new int[this.definition.columns.size()];
        int currentXOffset = 0;
        for (int i = 0; i < this.columns; ++i) {
            if (i < this.definition.columns.size()) {
                this.columnLines[i] = currentXOffset;
                currentXOffset += cbw;
                final TableDefinition.ColumnDef data2 = this.definition.columns.get(i);
                xOffsets[i] = currentXOffset;
                currentXOffset += (data2.fixedWidth ? data2.width : ((int)(data2.width / dynamicRange * dynamicWidth)));
            }
        }
        this.columnLines[this.columnLines.length - 1] = currentXOffset;
        if (!dynamic) {
            width -= (int)dynamicWidth;
        }
        int rowYPos = this.yPos() + cbw;
        int totalXSize = 0;
        int row;
        for (row = 0; row < this.rows; ++row) {
            this.rowLines[row] = rowYPos - cbw - this.yPos();
            int rowHeight = this.height;
            for (final TableCellContainer cell : this.tableCells) {
                if (cell.data.row == row && cell.data.column >= 0) {
                    if (cell.data.column >= xOffsets.length) {
                        continue;
                    }
                    final TableDefinition.ColumnDef column = cell.columnDef;
                    final int cellWidth = column.fixedWidth ? column.width : ((int)(column.width / dynamicRange * dynamicWidth));
                    cell.container.setXSize(cellWidth);
                    cell.container.setPos(this.xPos() + xOffsets[cell.data.column], rowYPos);
                    cell.container.layoutMarkdownElements();
                    totalXSize = Math.max(totalXSize, cell.container.maxXPos() - this.xPos());
                    rowHeight = Math.max(rowHeight, cell.container.ySize());
                    if (this.childElements.contains(cell.container)) {
                        continue;
                    }
                    this.addChild(cell.container);
                }
            }
            for (final TableCellContainer cell : this.tableCells) {
                if (cell.data.row == row && cell.data.column >= 0) {
                    if (cell.data.column >= xOffsets.length) {
                        continue;
                    }
                    if (cell.data.vAlign != VAlign.TOP) {
                        cell.container.translate(0, (rowHeight - cell.container.ySize()) / ((cell.data.vAlign == VAlign.MIDDLE) ? 2 : 1));
                    }
                    cell.background.setYSize(rowHeight);
                    cell.background.setYPos(rowYPos);
                }
            }
            rowYPos += rowHeight + cbw;
        }
        this.rowLines[row] = rowYPos - cbw - this.yPos();
        width = totalXSize + cbw;
        this.setSize(width, rowYPos - this.yPos());
        super.layoutElement(layout, (List<MDElementBase<TableElement>>)lineElement);
    }
    
    @Override
    public void renderElement(final Minecraft minecraft, final int mouseX, final int mouseY, final float partialTicks) {
        if (this.renderCells) {
            for (final int row : this.rowLines) {
                this.drawColouredRect(this.xPos(), this.yPos() + row, this.xSize(), 1.0, 0xFF000000 | this.colourBorder);
            }
            for (final int column : this.columnLines) {
                this.drawColouredRect(this.xPos() + column, this.yPos(), 1.0, this.ySize(), 0xFF000000 | this.colourBorder);
            }
        }
        super.renderElement(minecraft, mouseX, mouseY, partialTicks);
    }
    
    public TableCellContainer getCreateCell(final CellData data) {
        TableCellContainer cell = DataUtils.firstMatch(this.tableCells, c -> c.data.equals(data));
        if (cell == null) {
            if (data.column >= 0 && data.column < this.definition.columns.size()) {
                cell = new TableCellContainer(data, this.container, this.definition.columns.get(data.column), this.definition);
            }
            else {
                cell = new TableCellContainer(data, this.container, new TableDefinition.ColumnDef(10, true, HAlign.LEFT), this.definition);
                this.error("Invalid table layout! Attempt to assign cell in non-existent column");
            }
            this.tableCells.add(cell);
            this.columns = Math.max(this.columns, data.column + 1);
            this.rows = Math.max(this.rows, data.row + 1);
        }
        return cell;
    }
    
    public static class TableCellContainer
    {
        public MDElementContainer container;
        private CellData data;
        private MDElementContainer parentContainer;
        private TableDefinition.ColumnDef columnDef;
        public TableDefinition tableDefinition;
        public GuiBorderedRect background;
        
        public TableCellContainer(final CellData data, final MDElementContainer parentContainer, final TableDefinition.ColumnDef columnDef, final TableDefinition tableDefinition) {
            this.container = null;
            this.data = data;
            this.parentContainer = parentContainer;
            this.columnDef = columnDef;
            this.tableDefinition = tableDefinition;
        }
        
        public MarkdownVisitor createContainer() {
            (this.container = new MDElementContainer(this.parentContainer)).inherit(this.parentContainer);
            this.container.defaultAlignment = this.data.hAlign;
            (this.background = new GuiBorderedRect()).setFillColour(0);
            this.background.setPos((MGuiElementBase<GuiBorderedRect>)this.container);
            this.background.setXSizeMod((guiBorderedRect, integer) -> this.container.xSize());
            this.container.addChild(this.background);
            final MDElementFactory factory = new MDElementFactory(this.container);
            if (this.parentContainer.lastFactory != null) {
                factory.inherit(this.parentContainer.lastFactory);
            }
            return factory;
        }
    }
}
