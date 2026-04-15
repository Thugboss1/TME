// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.util.misc;

public class MouseButton
{
    private static final MouseButton[] BUTTONS;
    public static final MouseButton LEFT;
    public static final MouseButton RIGHT;
    public static final MouseButton MIDDLE;
    public static final MouseButton BACK;
    public static final MouseButton NEXT;
    public final int id;
    
    public static MouseButton get(final int i) {
        return (i >= 0 && i < MouseButton.BUTTONS.length) ? MouseButton.BUTTONS[i] : MouseButton.BUTTONS[MouseButton.BUTTONS.length - 1];
    }
    
    private MouseButton(final int b) {
        this.id = b;
    }
    
    @Override
    public int hashCode() {
        return this.id;
    }
    
    public boolean isLeft() {
        return this.id == MouseButton.LEFT.id;
    }
    
    public boolean isRight() {
        return this.id == MouseButton.RIGHT.id;
    }
    
    public boolean isMiddle() {
        return this.id == MouseButton.MIDDLE.id;
    }
    
    public int getId() {
        return this.id;
    }
    
    static {
        BUTTONS = new MouseButton[16];
        for (int i = 0; i < MouseButton.BUTTONS.length; ++i) {
            MouseButton.BUTTONS[i] = new MouseButton(i);
        }
        LEFT = get(0);
        RIGHT = get(1);
        MIDDLE = get(2);
        BACK = get(3);
        NEXT = get(4);
    }
}
