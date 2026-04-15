// 
// Decompiled by Procyon v0.6.0
// 

package mcp.mobius.waila.gui.events;

import org.lwjgl.input.Mouse;
import mcp.mobius.waila.gui.interfaces.IWidget;
import net.minecraft.client.Minecraft;

public class MouseEvent
{
    public static int buttonCount;
    public long timestamp;
    public Minecraft mc;
    public IWidget srcwidget;
    public IWidget trgwidget;
    public double x;
    public double y;
    public int z;
    public boolean[] buttonState;
    public EventType type;
    public int button;
    
    public MouseEvent(final IWidget widget) {
        this.buttonState = new boolean[MouseEvent.buttonCount];
        this.button = -1;
        this.srcwidget = widget;
        this.timestamp = System.nanoTime();
        this.mc = Minecraft.func_71410_x();
        this.x = Mouse.getEventX() * (double)this.srcwidget.getSize().getX() / this.mc.field_71443_c;
        this.y = this.srcwidget.getSize().getY() - Mouse.getEventY() * (double)this.srcwidget.getSize().getY() / this.mc.field_71440_d - 1.0;
        this.z = Mouse.getDWheel();
        for (int i = 0; i < MouseEvent.buttonCount; ++i) {
            this.buttonState[i] = Mouse.isButtonDown(i);
        }
        this.trgwidget = this.srcwidget.getWidgetAtCoordinates(this.x, this.y);
    }
    
    @Override
    public String toString() {
        String retstring = String.format("MOUSE %s :  [%s] [ %.2f %.2f %d ] [", this.type, this.timestamp, this.x, this.y, this.z);
        if (MouseEvent.buttonCount < 5) {
            for (int i = 0; i < MouseEvent.buttonCount; ++i) {
                retstring += String.format(" %s ", this.buttonState[i]);
            }
        }
        else {
            for (int i = 0; i < 5; ++i) {
                retstring += String.format(" %s ", this.buttonState[i]);
            }
        }
        retstring += "]";
        if (this.button != -1) {
            retstring += String.format(" Button %s", this.button);
        }
        return retstring;
    }
    
    public EventType getEventType(final MouseEvent me) {
        this.type = EventType.NONE;
        if (this.trgwidget != me.trgwidget) {
            return this.type = EventType.ENTER;
        }
        if (this.z != 0) {
            return this.type = EventType.WHEEL;
        }
        for (int i = 0; i < MouseEvent.buttonCount; ++i) {
            if (this.buttonState[i] != me.buttonState[i]) {
                if (this.buttonState[i]) {
                    this.type = EventType.CLICK;
                }
                else {
                    this.type = EventType.RELEASED;
                }
                this.button = i;
                return this.type;
            }
        }
        if (this.x != me.x || this.y != me.y) {
            if (this.buttonState[0]) {
                this.type = EventType.DRAG;
            }
            else {
                this.type = EventType.MOVE;
            }
            return this.type;
        }
        return this.type;
    }
    
    static {
        MouseEvent.buttonCount = Mouse.getButtonCount();
    }
    
    public enum EventType
    {
        NONE, 
        MOVE, 
        CLICK, 
        RELEASED, 
        DRAG, 
        WHEEL, 
        ENTER, 
        LEAVE;
    }
}
