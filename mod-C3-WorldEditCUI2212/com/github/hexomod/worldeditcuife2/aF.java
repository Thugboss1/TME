// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import org.apache.commons.lang3.Validate;
import java.util.Collection;
import com.google.common.collect.ImmutableList;

public abstract class aF<O extends d<?>> extends S implements au<O>
{
    private a<O> a;
    private ImmutableList<O> d;
    private O e;
    private boolean f;
    
    public aF(final Collection<O> options) {
        this(options, null);
    }
    
    public aF(final Collection<O> options, final a<O> handler) {
        this.b(options);
        this.a = handler;
    }
    
    @Override
    public a<O> c() {
        return this.a;
    }
    
    public aF<O> b(final a<O> handler) {
        this.a = handler;
        return this;
    }
    
    @Override
    public ImmutableList<O> d() {
        return this.d;
    }
    
    public aF<O> b(final Collection<O> options) {
        this.d = (ImmutableList<O>)ImmutableList.copyOf((Collection)options);
        if (!options.contains(this.e)) {
            this.b(options.iterator().next());
        }
        this.a_();
        return this;
    }
    
    @Override
    public O p() {
        return this.e;
    }
    
    public aF<O> b(final O selectedOption) {
        Validate.isTrue(this.d.contains((Object)selectedOption), "You can't select an option which the dropdown doesn't even offer", new Object[0]);
        this.e = selectedOption;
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
            aF.b.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
            return true;
        }
        return false;
    }
}
