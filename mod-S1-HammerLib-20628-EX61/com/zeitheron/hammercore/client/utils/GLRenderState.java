// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.client.utils;

import net.minecraft.client.renderer.RenderHelper;
import net.minecraft.client.renderer.GlStateManager;
import org.lwjgl.opengl.GL11;

public enum GLRenderState
{
    BLEND, 
    STANDART_ITEM_LIGHTING, 
    STANDART_GUI_LIGHTING;
    
    private boolean isEnabled;
    
    private GLRenderState() {
        this.isEnabled = false;
    }
    
    private boolean isOn() {
        switch (this) {
            case BLEND: {
                return GL11.glIsEnabled(3042);
            }
            case STANDART_ITEM_LIGHTING: {
                return true;
            }
            case STANDART_GUI_LIGHTING: {
                return false;
            }
            default: {
                return false;
            }
        }
    }
    
    public boolean captureState() {
        return this.isEnabled = this.isOn();
    }
    
    public void on() {
        switch (this) {
            case BLEND: {
                GlStateManager.func_179147_l();
            }
            case STANDART_ITEM_LIGHTING: {
                RenderHelper.func_74519_b();
            }
            case STANDART_GUI_LIGHTING: {
                RenderHelper.func_74520_c();
                break;
            }
        }
    }
    
    public void off() {
        switch (this) {
            case BLEND: {
                GlStateManager.func_179084_k();
            }
            case STANDART_ITEM_LIGHTING: {
                RenderHelper.func_74518_a();
            }
            case STANDART_GUI_LIGHTING: {
                RenderHelper.func_74518_a();
                break;
            }
        }
    }
    
    public void reset() {
        if (this.isEnabled) {
            this.on();
        }
        else {
            this.off();
        }
    }
}
