// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.math.MathHelper;
import org.apache.commons.lang3.Validate;

public abstract class aI<V> extends S implements ay<V>
{
    private a<V> d;
    private V e;
    private V f;
    private E g;
    private b<V> h;
    private float i;
    protected boolean a;
    
    public aI(final V minValue, final V maxValue, final b<V> labelFormatter, final V value) {
        this.e = minValue;
        this.f = maxValue;
        this.b(labelFormatter);
        this.f(value);
    }
    
    @Override
    public a<V> a() {
        return this.d;
    }
    
    public aI<V> b(final a<V> handler) {
        this.d = handler;
        return this;
    }
    
    @Override
    public V b() {
        return this.e;
    }
    
    public aI<V> d(final V minValue) {
        this.e = minValue;
        return this;
    }
    
    @Override
    public V c() {
        return this.f;
    }
    
    public aI<V> e(final V maxValue) {
        this.f = maxValue;
        return this;
    }
    
    @Override
    public E d() {
        return this.g;
    }
    
    public aI<V> d(final E draggingAxis) {
        Validate.notNull((Object)draggingAxis, "Slider dragging axis cannot be null", new Object[0]);
        this.g = draggingAxis;
        return this;
    }
    
    @Override
    public b<V> o() {
        return this.h;
    }
    
    public aI<V> b(final b<V> textFormatter) {
        Validate.notNull((Object)textFormatter, "Slider label formatter cannot be null", new Object[0]);
        this.h = textFormatter;
        return this;
    }
    
    @Override
    public V p() {
        return this.a(this.i);
    }
    
    public aI<V> f(final V value) {
        this.i = MathHelper.func_76131_a(this.g(value), 0.0f, 1.0f);
        return this;
    }
    
    protected abstract V a(final float p0);
    
    protected abstract float g(final V p0);
    
    public float q() {
        return this.i;
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        if (this.a) {
            final int mPos = (this.g == E.X) ? lmx : lmy;
            float newDegree = (mPos - (this.a(this.g) + 4)) / (float)(this.b(this.g) - 8);
            newDegree = MathHelper.func_76131_a(newDegree, 0.0f, 1.0f);
            if (newDegree != this.i) {
                this.i = newDegree;
                if (this.d != null) {
                    this.d.sliderMoved(this);
                }
            }
        }
    }
    
    @Override
    public boolean c(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        if (mouseButton == G.LEFT && this.b(viewport, lmx, lmy)) {
            this.a = true;
            aI.b.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            return true;
        }
        return false;
    }
    
    @Override
    public void e(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        if (mouseButton == G.LEFT) {
            this.a = false;
        }
    }
}
