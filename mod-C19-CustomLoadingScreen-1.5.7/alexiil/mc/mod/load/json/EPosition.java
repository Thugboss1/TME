// 
// Decompiled by Procyon v0.6.0
// 

package alexiil.mc.mod.load.json;

public enum EPosition
{
    TOP_LEFT(-1, -1), 
    TOP_CENTER(0, -1), 
    TOP_RIGHT(1, -1), 
    CENTER_LEFT(-1, 0), 
    CENTER(0, 0), 
    CENTER_RIGHT(1, 0), 
    BOTTOM_LEFT(-1, 1), 
    BOTTOM_CENTER(0, 1), 
    BOTTOM_RIGHT(1, 1);
    
    private final int x;
    private final int y;
    
    private EPosition(final int x, final int y) {
        this.x = x;
        this.y = y;
    }
    
    public String getPositionFunctionX(final String width, final String argument) {
        if (this.x == -1) {
            return argument;
        }
        if (this.x == 0) {
            return "(" + width + ") / 2 + (" + argument + ")";
        }
        return "(" + width + ") + (" + argument + ")";
    }
    
    public String getPositionFunctionY(final String height, final String argument) {
        if (this.y == -1) {
            return argument;
        }
        if (this.y == 0) {
            return "(" + height + ") / 2 + (" + argument + ")";
        }
        return "(" + height + ") + (" + argument + ")";
    }
    
    public String getOffsetFunctionX(final String width) {
        if (this.x == -1) {
            return "0";
        }
        if (this.x == 0) {
            return "-(" + width + ")/2";
        }
        return "-(" + width + ")";
    }
    
    public String getOffsetFunctionY(final String height) {
        if (this.y == -1) {
            return "0";
        }
        if (this.y == 0) {
            return "-(" + height + ")/2";
        }
        return "-(" + height + ")";
    }
}
