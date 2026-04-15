// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import org.lwjgl.input.Mouse;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Iterator;
import com.google.common.collect.Iterables;
import java.util.ArrayList;
import com.google.common.collect.ImmutableList;
import java.util.List;

public abstract class aE extends L implements P, ar
{
    private final List<ar.a> a;
    private final List<as.a> e;
    private ImmutableList<K> f;
    private K g;
    private long h;
    protected K d;
    
    public aE(final K... widgets) {
        this.a = new ArrayList<ar.a>();
        this.e = new ArrayList<as.a>();
        this.f = (ImmutableList<K>)ImmutableList.of();
        this.a(widgets);
    }
    
    public aE b(final ar.a layoutManager) {
        this.a.add(layoutManager);
        return this;
    }
    
    public as a(final as.a layoutManager) {
        this.e.add(layoutManager);
        return (as)this;
    }
    
    public ImmutableList<K> t() {
        return this.f;
    }
    
    public aE c(final Iterable<K> widgets) {
        this.f = (ImmutableList<K>)ImmutableList.builder().addAll((Iterable)this.f).addAll((Iterable)widgets).build();
        this.a_();
        return this;
    }
    
    public aE d(final Iterable<K> widgets) {
        this.f = (ImmutableList<K>)ImmutableList.copyOf((Iterator)this.f.stream().filter(w -> !Iterables.contains(widgets, (Object)w)).iterator());
        this.a_();
        return this;
    }
    
    public aE u() {
        this.f = (ImmutableList<K>)ImmutableList.of();
        this.a_();
        return this;
    }
    
    @Override
    public List<K> q() {
        return (List<K>)((this.d == null) ? this.f : al.a((List<K>)this.f, this.d));
    }
    
    @Override
    protected void d_() {
        for (final ar.a layoutManager : this.a) {
            layoutManager.layout(this);
        }
    }
    
    @Override
    protected void a(final J viewport) {
        for (final as.a layoutManager : this.e) {
            layoutManager.a((as)this, viewport);
        }
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        this.d(viewport, mx, my);
        if (this.g instanceof R) {
            final int hoveredMillis = (int)((System.nanoTime() - this.h) / 1000L / 1000L);
            this.d = ((R)this.g).c(hoveredMillis);
        }
        else {
            this.d = null;
        }
    }
    
    private void d(final J viewport, final int mx, final int my) {
        for (final K widget : this.f) {
            if (widget.c(this.a(viewport, widget), mx, my)) {
                if (widget != this.g) {
                    this.g = widget;
                    this.h = System.nanoTime();
                }
                return;
            }
        }
        this.g = null;
    }
    
    @Override
    public J a(final J viewport, final K child) {
        if (child == this.d) {
            final int mx = (int)(viewport.a().a() * (Mouse.getX() / (float)aE.b.field_71443_c));
            final int my = (int)(viewport.a().b() * (1.0f - Mouse.getY() / (float)aE.b.field_71440_d)) - 1;
            return this.a(viewport, child, mx, my);
        }
        return super.a(viewport, child);
    }
    
    private J a(final J containerViewport, final K tooltip, final int mx, final int my) {
        H offset = new H(mx + 12, my - 12);
        if (offset.a() + tooltip.i() + 6 > containerViewport.a().a()) {
            offset = offset.a(offset.a() - 28 - tooltip.i());
        }
        if (offset.b() + tooltip.e() + 6 > containerViewport.a().b()) {
            offset = offset.b(containerViewport.a().b() - tooltip.e() - 6);
        }
        return containerViewport.a(offset).e();
    }
    
    @Override
    public boolean a(final J viewport, final int mx, final int my, final G mouseButton) {
        return this.c(viewport, mx, my);
    }
}
