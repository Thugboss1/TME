// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import java.awt.Color;

public abstract class aD extends S implements aq
{
    private a a;
    private int d;
    private Color e;
    private boolean f;
    
    public aD() {
        this.d = 0;
    }
    
    @Override
    public a c() {
        return this.a;
    }
    
    public aD b(final a handler) {
        this.a = handler;
        return this;
    }
    
    @Override
    public Color d() {
        if (this.e == null) {
            this.e = new Color(this.d, true);
        }
        return this.e;
    }
    
    @Override
    public int p() {
        return this.d;
    }
    
    public aD b(final Color color) {
        this.d = color.getRGB();
        this.e = color;
        return this;
    }
    
    public aD f(final int colorBits) {
        this.d = colorBits;
        this.e = null;
        return this;
    }
    
    public boolean c_() {
        return this.f;
    }
    
    @Override
    public void a() {
        this.f = true;
    }
    
    @Override
    public void b() {
        this.f = false;
    }
    
    @Override
    public boolean c(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        if (mouseButton == G.LEFT && this.b(viewport, lmx, lmy)) {
            aD.b.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            return true;
        }
        return false;
    }
}
