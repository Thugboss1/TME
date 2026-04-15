// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.brandonscore.lib;

import org.lwjgl.opengl.GL11;
import com.brandon3055.brandonscore.utils.LogHelperBC;
import net.minecraft.client.Minecraft;
import java.util.LinkedList;

public class ScissorHelper
{
    private static LinkedList<ScissorState> prevStates;
    private static ScissorState currentState;
    
    public static void pushGuiScissor(final Minecraft mc, final double x, final double y, final double width, final double height, final int screenWidth, final int screenHeight) {
        final double yResScale = mc.field_71440_d / (double)screenHeight;
        final double xResScale = mc.field_71443_c / (double)screenWidth;
        final double scaledWidth = width * xResScale;
        final double scaledHeight = height * yResScale;
        final int screenX = (int)(x * xResScale);
        final int screenY = (int)(mc.field_71440_d - y * yResScale - scaledHeight);
        pushScissor(mc, screenX, screenY, (int)scaledWidth, (int)scaledHeight);
    }
    
    public static void pushScissor(final int x, final int y, final int width, final int height) {
        pushScissor(Minecraft.func_71410_x(), x, y, width, height);
    }
    
    public static void pushScissor(final Minecraft mc, final int x, final int y, final int width, final int height) {
        final int xMax = x + width;
        final int yMax = y + height;
        if (ScissorHelper.currentState == null) {
            ScissorHelper.prevStates.add(ScissorHelper.currentState = new ScissorState(false, 0, 0, mc.field_71443_c, mc.field_71440_d));
        }
        else {
            ScissorHelper.prevStates.add(ScissorHelper.currentState);
        }
        ScissorHelper.currentState = new ScissorState(true, x, y, xMax, yMax, ScissorHelper.currentState).apply();
    }
    
    public static void popScissor() {
        final ScissorState lastState = (ScissorHelper.prevStates.size() > 0) ? ScissorHelper.prevStates.removeLast() : null;
        if (lastState != null) {
            ScissorHelper.currentState = lastState.apply();
            if (!ScissorHelper.currentState.enabled) {
                ScissorHelper.currentState = null;
            }
        }
        else {
            LogHelperBC.bigError("ScissorHelper: Attempt to popScissor but Scissor state has not been set", new Object[0]);
        }
    }
    
    static {
        ScissorHelper.prevStates = new LinkedList<ScissorState>();
        ScissorHelper.currentState = null;
    }
    
    private static class ScissorState
    {
        private boolean enabled;
        private int x;
        private int y;
        private int xMax;
        private int yMax;
        
        private ScissorState(final boolean enabled, final int x, final int y, final int xMax, final int yMax, final ScissorState prevState) {
            this.enabled = enabled;
            this.x = Math.max(prevState.x, x);
            this.y = Math.max(prevState.y, y);
            this.xMax = Math.min(prevState.xMax, xMax);
            this.yMax = Math.min(prevState.yMax, yMax);
            final Minecraft mc = Minecraft.func_71410_x();
            if (this.x < 0) {
                this.x = 0;
            }
            if (this.y < 0) {
                this.y = 0;
            }
            if (this.xMax > mc.field_71443_c) {
                this.xMax = mc.field_71443_c;
            }
            if (this.yMax > mc.field_71440_d) {
                this.yMax = mc.field_71440_d;
            }
            if (this.xMax < this.x) {
                this.xMax = this.x;
            }
            if (this.yMax < this.y) {
                this.yMax = this.y;
            }
        }
        
        private ScissorState(final boolean enabled, final int x, final int y, final int xMax, final int yMax) {
            this.enabled = enabled;
            this.x = x;
            this.y = y;
            this.xMax = xMax;
            this.yMax = yMax;
        }
        
        private ScissorState apply() {
            if (this.enabled) {
                GL11.glEnable(3089);
            }
            else {
                GL11.glDisable(3089);
            }
            GL11.glScissor(this.x, this.y, this.xMax - this.x, this.yMax - this.y);
            return this;
        }
    }
}
