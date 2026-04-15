// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.awt.Color;

public class bs
{
    private String a;
    private bt b;
    private bt c;
    
    public bs() {
    }
    
    public bs(final String name, final bt visible, final bt hidden) {
        this.a = name;
        this.b = visible;
        this.c = hidden;
    }
    
    public bs(final bt visible, final bt hidden) {
        this(null, visible, hidden);
    }
    
    public bs(final float visibleWidth, final Color visibleColor, final float hiddenWidth, final Color hiddenColor) {
        this(null, new bt(visibleWidth, visibleColor), new bt(hiddenWidth, hiddenColor));
    }
    
    public bs(final Color visibleColor, final Color hiddenColor) {
        this(null, new bt(visibleColor), new bt(hiddenColor));
    }
    
    public bs(final bt visible) {
        this(null, visible, null);
        this.e();
    }
    
    public bs(final float visibleWidth, final Color visibleColor) {
        this(new bt(visibleWidth, visibleColor));
    }
    
    public bs(final Color visibleColor) {
        this(new bt(visibleColor));
    }
    
    public String a() {
        return this.a;
    }
    
    public bt b() {
        return this.b;
    }
    
    public bt c() {
        return this.c;
    }
    
    public bt[] d() {
        return new bt[] { this.c, this.b };
    }
    
    public bs a(final String name) {
        this.a = name;
        return this;
    }
    
    public bs a(final bt visible) {
        this.b = visible;
        return this;
    }
    
    public bs a(final float width, final float r, final float g, final float b, final float a) {
        this.b = new bt(width, r, g, b, a);
        return this;
    }
    
    public bs b(final bt hidden) {
        this.c = hidden;
        return this;
    }
    
    public bs b(final float width, final float r, final float g, final float b, final float a) {
        this.c = new bt(width, r, g, b, a);
        return this;
    }
    
    public bs e() {
        this.a(1.0f, 0.8f, 0.3f);
        return this;
    }
    
    public bs a(final float widthfactor, final float colorFactor, final float alphaFactor) {
        if (this.b == null || this.b.b() == null) {
            return this;
        }
        this.b(this.b.a() * widthfactor, this.b.c() * colorFactor, this.b.d() * colorFactor, this.b.e() * colorFactor, this.b.f() * alphaFactor);
        return this;
    }
    
    public bs a(final float width) {
        this.b.a(width);
        this.c.a(width);
        return this;
    }
    
    public bs b(final float width) {
        this.b.a(width);
        return this;
    }
    
    public bs c(final float width) {
        this.c.a(width);
        return this;
    }
}
