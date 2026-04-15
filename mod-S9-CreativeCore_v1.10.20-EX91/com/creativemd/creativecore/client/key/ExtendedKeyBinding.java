// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.client.key;

import net.minecraftforge.client.settings.KeyModifier;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraft.client.settings.KeyBinding;

public class ExtendedKeyBinding extends KeyBinding
{
    public static final int timeToWaitFirst = 500;
    public static final int timeToWait = 20;
    protected long lastTimePressed;
    protected boolean pressedBefore;
    protected boolean pressedFirst;
    
    public ExtendedKeyBinding(final String description, final int keyCode, final String category) {
        super(description, keyCode, category);
        this.lastTimePressed = -1L;
        this.pressedBefore = false;
        this.pressedFirst = false;
    }
    
    public ExtendedKeyBinding(final String description, final IKeyConflictContext keyConflictContext, final int keyCode, final String category) {
        super(description, keyConflictContext, keyCode, category);
        this.lastTimePressed = -1L;
        this.pressedBefore = false;
        this.pressedFirst = false;
    }
    
    public ExtendedKeyBinding(final String description, final IKeyConflictContext keyConflictContext, final KeyModifier keyModifier, final int keyCode, final String category) {
        super(description, keyConflictContext, keyModifier, keyCode, category);
        this.lastTimePressed = -1L;
        this.pressedBefore = false;
        this.pressedFirst = false;
    }
    
    public boolean isPressed(final boolean repeated) {
        if (repeated) {
            return this.func_151468_f();
        }
        return super.func_151468_f();
    }
    
    public boolean func_151468_f() {
        final boolean isKeyDown = this.func_151470_d();
        if (isKeyDown) {
            if (!this.pressedBefore) {
                this.lastTimePressed = System.currentTimeMillis();
                this.pressedFirst = false;
            }
            else {
                final long elapsed = System.currentTimeMillis() - this.lastTimePressed;
                if (!this.pressedFirst) {
                    if (elapsed >= 500L) {
                        this.pressedFirst = true;
                        this.lastTimePressed = System.currentTimeMillis();
                        return true;
                    }
                }
                else if (elapsed >= 20L) {
                    this.lastTimePressed = System.currentTimeMillis();
                    return true;
                }
            }
        }
        else {
            this.pressedFirst = false;
        }
        this.pressedBefore = isKeyDown;
        return super.func_151468_f();
    }
}
