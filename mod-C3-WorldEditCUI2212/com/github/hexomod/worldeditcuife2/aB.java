// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;

public abstract class aB extends S implements am
{
    private a a;
    private boolean d;
    
    public aB(final a handler) {
        this.d = true;
        this.a = handler;
    }
    
    @Override
    public a a() {
        return this.a;
    }
    
    public aB b(final a handler) {
        this.a = handler;
        return this;
    }
    
    @Override
    public boolean b() {
        return this.d;
    }
    
    public aB b(final boolean enabled) {
        this.d = enabled;
        return this;
    }
    
    @Override
    public boolean c(final J viewport, final int lmx, final int lmy, final G mouseButton) {
        if (this.d && mouseButton != G.UNKNOWN && this.b(viewport, lmx, lmy)) {
            aB.b.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            if (this.a != null) {
                this.a.buttonClicked(this, mouseButton);
            }
            return true;
        }
        return false;
    }
}
