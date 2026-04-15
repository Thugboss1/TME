// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.client.gui.util;

public class Insets
{
    private static final Insets EMPTY;
    private final int top;
    private final int left;
    private final int bottom;
    private final int right;
    
    public static Insets empty() {
        return Insets.EMPTY;
    }
    
    public Insets(final int top, final int left, final int bottom, final int right) {
        this.top = top;
        this.left = left;
        this.bottom = bottom;
        this.right = right;
    }
    
    public int getTop() {
        return this.top;
    }
    
    public int getLeft() {
        return this.left;
    }
    
    public int getBottom() {
        return this.bottom;
    }
    
    public int getRight() {
        return this.right;
    }
    
    static {
        EMPTY = new Insets(0, 0, 0, 0);
    }
}
