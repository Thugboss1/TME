// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.client.hud;

import javax.vecmath.Vector2f;

public class ElementInfo
{
    public static final ElementInfo DUMMY;
    private final Vector2f defaultPosition;
    private final int boxColor;
    private Vector2f currentPosition;
    
    public ElementInfo(final Vector2f defaultPosition, final int boxColor) {
        this.defaultPosition = defaultPosition;
        this.boxColor = boxColor;
        this.currentPosition = defaultPosition;
    }
    
    public Vector2f getDefaultPosition() {
        return this.defaultPosition;
    }
    
    public int getBoxColor() {
        return this.boxColor;
    }
    
    public ElementInfo setPosition(final Vector2f position) {
        this.currentPosition = position;
        return this;
    }
    
    public Vector2f getPosition() {
        return this.currentPosition;
    }
    
    public void resetPosition() {
        this.currentPosition = this.defaultPosition;
    }
    
    static {
        DUMMY = new ElementInfo(new Vector2f(0.0f, 0.0f), ElementRegistry.getRandomColor());
    }
}
