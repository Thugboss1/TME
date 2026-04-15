// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.icon;

import javax.annotation.Nullable;
import com.feed_the_beast.ftblib.lib.client.IPixelBuffer;
import net.minecraft.util.math.MathHelper;
import com.google.gson.JsonObject;
import com.google.gson.JsonNull;
import com.google.gson.JsonElement;

public class MutableColor4I extends Color4I
{
    public static final Color4I TEMP;
    
    MutableColor4I(final int r, final int g, final int b, final int a) {
        super(r, g, b, a);
    }
    
    @Override
    public MutableColor4I copy() {
        return new MutableColor4I(this.red, this.green, this.blue, this.alpha);
    }
    
    @Override
    public boolean isMutable() {
        return true;
    }
    
    @Override
    public MutableColor4I mutable() {
        return this;
    }
    
    @Override
    public JsonElement getJson() {
        if (this.isEmpty()) {
            return (JsonElement)JsonNull.INSTANCE;
        }
        final JsonObject json = new JsonObject();
        json.addProperty("red", (Number)this.red);
        json.addProperty("green", (Number)this.green);
        json.addProperty("blue", (Number)this.blue);
        if (this.alpha < 255) {
            json.addProperty("alpha", (Number)this.alpha);
        }
        json.addProperty("mutable", Boolean.valueOf(true));
        return (JsonElement)json;
    }
    
    public Color4I set(final int r, final int g, final int b, final int a) {
        this.red = (r & 0xFF);
        this.green = (g & 0xFF);
        this.blue = (b & 0xFF);
        this.alpha = (a & 0xFF);
        return this;
    }
    
    public Color4I set(final Color4I col, final int a) {
        return this.set(col.red, col.green, col.blue, a);
    }
    
    public Color4I set(final Color4I col) {
        return this.set(col, col.alpha);
    }
    
    public Color4I set(final int col, final int a) {
        return this.set(col >> 16, col >> 8, col, a);
    }
    
    public Color4I set(final int col) {
        return this.set(col, col >> 24);
    }
    
    public Color4I setAlpha(final int a) {
        this.alpha = a;
        return this;
    }
    
    public Color4I addBrightness(final int b) {
        return this.set(MathHelper.func_76125_a(this.red + b, 0, 255), MathHelper.func_76125_a(this.green + b, 0, 255), MathHelper.func_76125_a(this.blue + b, 0, 255), this.alpha);
    }
    
    private static int toint(final float f) {
        return (int)(f * 255.0f + 0.5f);
    }
    
    public Color4I setFromHSB(final float h, float s, float b) {
        final int red = 0;
        this.blue = red;
        this.green = red;
        this.red = red;
        if (s <= 0.0f || b <= 0.0f) {
            final int toint = toint(b);
            this.blue = toint;
            this.green = toint;
            this.red = toint;
            return this;
        }
        if (s > 1.0f) {
            s = 1.0f;
        }
        if (b > 1.0f) {
            b = 1.0f;
        }
        final float h2 = (h - MathHelper.func_76141_d(h)) * 6.0f;
        final float f = h2 - MathHelper.func_76141_d(h2);
        final float p = b * (1.0f - s);
        final float q = b * (1.0f - s * f);
        final float t = b * (1.0f - s * (1.0f - f));
        switch ((int)h2) {
            case 0: {
                this.red = toint(b);
                this.green = toint(t);
                this.blue = toint(p);
                return this;
            }
            case 1: {
                this.red = toint(q);
                this.green = toint(b);
                this.blue = toint(p);
                return this;
            }
            case 2: {
                this.red = toint(p);
                this.green = toint(b);
                this.blue = toint(t);
                return this;
            }
            case 3: {
                this.red = toint(p);
                this.green = toint(q);
                this.blue = toint(b);
                return this;
            }
            case 4: {
                this.red = toint(t);
                this.green = toint(p);
                this.blue = toint(b);
                return this;
            }
            default: {
                this.red = toint(b);
                this.green = toint(p);
                this.blue = toint(q);
                return this;
            }
        }
    }
    
    static {
        TEMP = new MutableColor4I(255, 255, 255, 255);
    }
    
    static class None extends MutableColor4I
    {
        private boolean hasColor;
        
        None() {
            super(255, 255, 255, 255);
            this.hasColor = false;
        }
        
        @Override
        public Color4I set(final int r, final int g, final int b, final int a) {
            this.hasColor = true;
            return super.set(r, g, b, a);
        }
        
        @Override
        public boolean isEmpty() {
            return !this.hasColor;
        }
        
        @Nullable
        @Override
        public IPixelBuffer createPixelBuffer() {
            return null;
        }
        
        @Override
        public int hashCode() {
            return 0;
        }
        
        @Override
        public boolean equals(final Object o) {
            return o == this;
        }
    }
}
