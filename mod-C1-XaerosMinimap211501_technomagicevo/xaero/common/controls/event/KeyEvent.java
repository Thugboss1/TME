// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.controls.event;

import net.minecraft.client.settings.KeyBinding;

public class KeyEvent
{
    private KeyBinding kb;
    private boolean tickEnd;
    private boolean isRepeat;
    private boolean keyDown;
    private boolean firedOnce;
    
    public KeyEvent(final KeyBinding kb, final boolean tickEnd, final boolean isRepeat, final boolean keyDown) {
        this.kb = kb;
        this.tickEnd = tickEnd;
        this.isRepeat = isRepeat;
        this.keyDown = keyDown;
    }
    
    public KeyBinding getKb() {
        return this.kb;
    }
    
    public boolean isTickEnd() {
        return this.tickEnd;
    }
    
    public boolean isRepeat() {
        return this.isRepeat;
    }
    
    public boolean isKeyDown() {
        return this.keyDown;
    }
    
    public boolean wasFiredOnce() {
        return this.firedOnce;
    }
    
    public void setFiredOnce() {
        this.firedOnce = true;
    }
}
