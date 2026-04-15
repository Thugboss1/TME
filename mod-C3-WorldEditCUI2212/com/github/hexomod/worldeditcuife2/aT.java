// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import com.google.common.collect.ImmutableList;
import java.util.List;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.client.config.GuiUtils;
import net.minecraft.util.math.MathHelper;
import java.util.Iterator;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Collection;
import net.minecraft.util.ResourceLocation;

public class aT<O extends au.d<String>> extends aF<O> implements P
{
    private static final int a = 10;
    private static final int d = 14;
    private static final int e = 6;
    private static final ResourceLocation f;
    private static final ResourceLocation g;
    private as h;
    private ax i;
    
    public aT(final Collection<O> options) {
        this(options, null);
    }
    
    public aT(final Collection<O> options, final au.a<O> handler) {
        super(options, handler);
        this.b(200, 20);
    }
    
    public int s() {
        int maxOptionWidth = 0;
        for (final O option : this.d()) {
            maxOptionWidth = Math.max(maxOptionWidth, aT.b.field_71466_p.func_78256_a((String)option.a()));
        }
        return maxOptionWidth;
    }
    
    public int t() {
        return this.s() + 12 + this.i.i();
    }
    
    public aT<O> c(final Collection<O> options) {
        super.b(options);
        this.u();
        this.a_();
        return this;
    }
    
    private void u() {
        this.i = new aW(0);
        this.h = new aS(this.i);
        this.h.a(c -> {
            this.i.a(this.h.i() - this.i.i(), 0);
            this.h.o().iterator();
            final Iterator iterator2;
            while (iterator2.hasNext()) {
                final K widget = iterator2.next();
                ((ao)widget).b(this.s() + 12, 14);
            }
            return;
        }).a(new X(E.Y, 0, 0));
        for (final O option : this.d()) {
            final am optionButton = new aM(option.a(), new am.a() {
                @Override
                public void buttonClicked(final am button, final G mouseButton) {
                    aT.this.b(option);
                    aT.this.b();
                    if (aT.this.c() != null) {
                        aT.this.c().a(aT.this, option);
                    }
                }
            });
            this.h.a(optionButton);
        }
    }
    
    @Override
    protected void a(final J viewport) {
        this.h.b(this.k());
        this.h.a_(this.t());
        final int maxX = viewport.a(viewport.a().a() - 10 - this.h.i());
        this.h.a(MathHelper.func_76125_a(this.f(), 0, maxX));
        final int maxHeight = viewport.a().b() - 10 - viewport.d(this.g() + this.h.g());
        this.h.b_(MathHelper.func_76125_a(this.d().size() * 14, 0, maxHeight));
    }
    
    @Override
    public void d(final J viewport, final int lmx, final int lmy) {
        final boolean hover = this.b(viewport, lmx, lmy);
        int u = 0;
        int v = 46 + (hover ? 40 : 20);
        GuiUtils.drawContinuousTexturedBox(aT.f, this.f(), this.g(), u, v, this.i(), this.e(), 200, 20, 2, 3, 2, 2, this.field_73735_i);
        aT.b.field_71446_o.func_110577_a(aT.g);
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        u = 82;
        v = 20 + (hover ? 32 : 0);
        func_146110_a(this.j() - 16, this.g() + this.e() / 2 - 3, (float)u, (float)v, 11, 7, 256.0f, 256.0f);
        final String actualLabel = aj.a(aT.b.field_71466_p, this.p().a(), this.i() - 6);
        this.func_73732_a(aT.b.field_71466_p, actualLabel, this.f() + this.i() / 2, this.g() + (this.e() - 8) / 2, hover ? 16777120 : 14737632);
    }
    
    @Override
    public List<K> q() {
        return (List<K>)(this.c_() ? ImmutableList.of((Object)this.h) : ImmutableList.of());
    }
    
    @Override
    public J a(final J viewport, final K child) {
        if (child == this.h) {
            return viewport.e();
        }
        throw new P.a(this, child);
    }
    
    static {
        f = new ResourceLocation("textures/gui/widgets.png");
        g = new ResourceLocation("textures/gui/resource_packs.png");
    }
}
