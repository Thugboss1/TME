// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.proxy;

import org.lwjgl.input.Keyboard;

public class NativeProxy_Client extends NativeProxy_Common
{
    @Override
    public boolean npCallb(final int pointer, final int... params) {
        switch (pointer) {
            case 1: {
                return this.isKeyPressed(params);
            }
            default: {
                throw new IllegalArgumentException("Invalid pointer key");
            }
        }
    }
    
    private boolean isKeyPressed(final int... params) {
        return Keyboard.isKeyDown(params[0]);
    }
}
