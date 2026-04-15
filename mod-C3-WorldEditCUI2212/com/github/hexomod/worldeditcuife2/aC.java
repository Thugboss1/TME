// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;

public abstract class aC extends S implements ap
{
    private a a;
    private String d;
    private boolean e;
    
    public aC(final String label) {
        this(label, false);
    }
    
    public aC(final String label, final boolean checked) {
        this.b(label);
        this.e = checked;
    }
    
    @Override
    public a a() {
        return this.a;
    }
    
    public aC b(final a handler) {
        this.a = handler;
        return this;
    }
    
    @Override
    public String b() {
        return this.d;
    }
    
    public aC b(final String label) {
        this.d = label;
        this.a_();
        return this;
    }
    
    @Override
    public boolean c() {
        return this.e;
    }
    
    public aC c(final boolean checked) {
        this.e = checked;
        return this;
    }
    
    @Override
    public boolean c(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        if (mouseButton == G.LEFT && this.b(viewport, lmx, lmy)) {
            aC.b.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            this.e = !this.e;
            if (this.a() != null) {
                this.a().checkboxChanged(this, this.e);
            }
            return true;
        }
        return false;
    }
}
