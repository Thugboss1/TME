// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client;

import java.util.ArrayList;
import java.util.List;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;
import java.util.BitSet;
import net.minecraft.client.settings.KeyBinding;

public abstract class MekKeyHandler
{
    private KeyBinding[] keyBindings;
    private BitSet keyDown;
    private BitSet repeatings;
    
    public MekKeyHandler(final Builder bindings) {
        this.keyBindings = bindings.getBindings();
        this.repeatings = bindings.getRepeatFlags();
        this.keyDown = new BitSet();
    }
    
    public static boolean getIsKeyPressed(final KeyBinding keyBinding) {
        try {
            final int keyCode = keyBinding.func_151463_i();
            return (keyCode < 0) ? Mouse.isButtonDown(keyCode + 100) : Keyboard.isKeyDown(keyCode);
        }
        catch (final Exception e) {
            return false;
        }
    }
    
    public KeyBinding[] getKeyBindings() {
        return this.keyBindings;
    }
    
    public void keyTick() {
        for (int i = 0; i < this.keyBindings.length; ++i) {
            final KeyBinding keyBinding = this.keyBindings[i];
            final boolean state = keyBinding.func_151470_d();
            final boolean lastState = this.keyDown.get(i);
            if (state != lastState || (state && this.repeatings.get(i))) {
                if (state) {
                    this.keyDown(keyBinding, state == lastState);
                }
                else {
                    this.keyUp(keyBinding);
                }
                this.keyDown.set(i, state);
            }
        }
    }
    
    public abstract void keyDown(final KeyBinding p0, final boolean p1);
    
    public abstract void keyUp(final KeyBinding p0);
    
    protected static class Builder
    {
        private List<KeyBinding> bindings;
        private BitSet repeatFlags;
        
        protected Builder() {
            this.bindings = new ArrayList<KeyBinding>(4);
            this.repeatFlags = new BitSet();
        }
        
        protected Builder addBinding(final KeyBinding k, final boolean repeatFlag) {
            this.repeatFlags.set(this.bindings.size(), repeatFlag);
            this.bindings.add(k);
            return this;
        }
        
        protected BitSet getRepeatFlags() {
            return this.repeatFlags;
        }
        
        protected KeyBinding[] getBindings() {
            return this.bindings.toArray(new KeyBinding[0]);
        }
    }
}
