// 
// Decompiled by Procyon v0.6.0
// 

package com.intellij.uiDesigner.core;

final class HorizontalInfo extends DimensionInfo
{
    public HorizontalInfo(final LayoutState layoutState, final int gap) {
        super(layoutState, gap);
    }
    
    @Override
    protected int getOriginalCell(final GridConstraints constraints) {
        return constraints.getColumn();
    }
    
    @Override
    protected int getOriginalSpan(final GridConstraints constraints) {
        return constraints.getColSpan();
    }
    
    @Override
    int getSizePolicy(final int componentIndex) {
        return this.myLayoutState.getConstraints(componentIndex).getHSizePolicy();
    }
    
    @Override
    int getChildLayoutCellCount(final GridLayoutManager childLayout) {
        return childLayout.getColumnCount();
    }
    
    @Override
    public int getMinimumWidth(final int componentIndex) {
        return this.getMinimumSize(componentIndex).width;
    }
    
    @Override
    public DimensionInfo getDimensionInfo(final GridLayoutManager grid) {
        return grid.myHorizontalInfo;
    }
    
    @Override
    public int getCellCount() {
        return this.myLayoutState.getColumnCount();
    }
    
    @Override
    public int getPreferredWidth(final int componentIndex) {
        return this.getPreferredSize(componentIndex).width;
    }
}
