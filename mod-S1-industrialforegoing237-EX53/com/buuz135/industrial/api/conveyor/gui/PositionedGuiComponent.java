// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.api.conveyor.gui;

public abstract class PositionedGuiComponent implements IGuiComponent
{
    private final int x;
    private final int y;
    private final int xSize;
    private final int ySize;
    
    public PositionedGuiComponent(final int x, final int y, final int xSize, final int ySize) {
        this.x = x;
        this.y = y;
        this.xSize = xSize;
        this.ySize = ySize;
    }
    
    @Override
    public int getXPos() {
        return this.x;
    }
    
    @Override
    public int getYPos() {
        return this.y;
    }
    
    @Override
    public int getXSize() {
        return this.xSize;
    }
    
    @Override
    public int getYSize() {
        return this.ySize;
    }
}
