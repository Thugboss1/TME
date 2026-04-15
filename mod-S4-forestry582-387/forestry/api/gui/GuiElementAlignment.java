// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.gui;

public enum GuiElementAlignment
{
    TOP_LEFT(0.0f, 0.0f), 
    TOP_CENTER(0.5f, 0.0f), 
    TOP_RIGHT(1.0f, 0.0f), 
    MIDDLE_LEFT(0.0f, 0.5f), 
    MIDDLE_CENTER(0.5f, 0.5f), 
    MIDDLE_RIGHT(1.0f, 0.5f), 
    BOTTOM_LEFT(0.0f, 1.0f), 
    BOTTOM_CENTER(0.5f, 1.0f), 
    BOTTOM_RIGHT(1.0f, 1.0f);
    
    private final float xOffset;
    private final float yOffset;
    
    private GuiElementAlignment(final float xOffset, final float yOffset) {
        this.xOffset = xOffset;
        this.yOffset = yOffset;
    }
    
    public float getXOffset() {
        return this.xOffset;
    }
    
    public float getYOffset() {
        return this.yOffset;
    }
}
