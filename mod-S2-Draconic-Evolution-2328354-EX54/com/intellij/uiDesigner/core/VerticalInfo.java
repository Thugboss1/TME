// 
// Decompiled by Procyon v0.6.0
// 

package com.intellij.uiDesigner.core;

final class VerticalInfo extends DimensionInfo
{
    public VerticalInfo(final LayoutState layoutState, final int gap) {
        super(layoutState, gap);
    }
    
    @Override
    protected int getOriginalCell(final GridConstraints constraints) {
        return constraints.getRow();
    }
    
    @Override
    protected int getOriginalSpan(final GridConstraints constraints) {
        return constraints.getRowSpan();
    }
    
    @Override
    int getSizePolicy(final int componentIndex) {
        return this.myLayoutState.getConstraints(componentIndex).getVSizePolicy();
    }
    
    @Override
    int getChildLayoutCellCount(final GridLayoutManager childLayout) {
        return childLayout.getRowCount();
    }
    
    @Override
    public int getMinimumWidth(final int componentIndex) {
        return this.getMinimumSize(componentIndex).height;
    }
    
    @Override
    public DimensionInfo getDimensionInfo(final GridLayoutManager grid) {
        return grid.myVerticalInfo;
    }
    
    @Override
    public int getCellCount() {
        return this.myLayoutState.getRowCount();
    }
    
    @Override
    public int getPreferredWidth(final int componentIndex) {
        return this.getPreferredSize(componentIndex).height;
    }
}
