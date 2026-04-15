// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.audio.ISound;
import net.minecraft.client.audio.PositionedSoundRecord;
import net.minecraft.init.SoundEvents;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.client.config.GuiUtils;
import java.util.function.Supplier;
import net.minecraft.util.math.MathHelper;
import org.apache.logging.log4j.core.util.Integers;
import java.awt.Color;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;

class aP extends aE implements at
{
    private static final int a = 0;
    private static final int e = 1;
    private static final int f = 2;
    private static final ResourceLocation g;
    private static final ResourceLocation h;
    private final aO i;
    private float[] j;
    private float k;
    private final a l;
    private final ay<Float> m;
    private final ay<Float> n;
    private final az o;
    private final az p;
    private final az q;
    private final az r;
    private final ao s;
    private final ao t;
    
    public aP(final aO parent) {
        super(new K[0]);
        this.i = parent;
        this.l = new a();
        this.m = new b(I18n.func_135052_a("gui.colorPicker.brightness", new Object[0]), () -> Color.HSBtoRGB(this.j[0], this.j[1], 1.0f)).d(E.Y).b(sl -> this.w());
        this.n = new b(I18n.func_135052_a("gui.colorPicker.alpha", new Object[0]), () -> -1).d(E.Y).b(sl -> this.w());
        this.o = new ba().m(-65536).j(3).b(Character::isDigit).b((txt, ch, code) -> this.x());
        this.p = new ba().m(-16711936).j(3).b(Character::isDigit).b((txt, ch, code) -> this.x());
        this.q = new ba().m(-16776961).j(3).b(Character::isDigit).b((txt, ch, code) -> this.x());
        this.r = new ba().m(-6250336).j(3).b(Character::isDigit).b((txt, ch, code) -> this.x());
        this.s = new aM(I18n.func_135052_a("gui.done", new Object[0]), new am.b(G.LEFT, (b, mb) -> {
            parent.f(this.v());
            parent.b();
            if (parent.c() != null) {
                parent.c().colorPicked(parent);
            }
            return;
        }));
        this.t = new aM(I18n.func_135052_a("gui.cancel", new Object[0]), new am.b(G.LEFT, (b, mb) -> parent.b()));
        this.a(this.o, this.p, this.q, this.r, this.l, this.m, this.n, this.s, this.t);
        this.b(c -> {
            this.b(229, 174);
            this.l.a(9, 9);
            this.m.a(142, 9, 17, 130);
            this.n.a(162, 9, 17, 130);
            this.o.a(188, 10, 32, 16);
            this.p.a(188, 30, 32, 16);
            this.q.a(188, 50, 32, 16);
            this.r.a(188, 70, 32, 16);
            this.s.a(9, 145, 55, 20);
            this.t.a(70, 145, 65, 20);
        });
    }
    
    private int[] d() {
        final int rgba = this.v();
        return new int[] { rgba >> 16 & 0xFF, rgba >> 8 & 0xFF, rgba & 0xFF, rgba >> 24 & 0xFF };
    }
    
    private int v() {
        return (int)(this.k * 255.0f) << 24 | (0xFFFFFF & Color.HSBtoRGB(this.j[0], this.j[1], this.j[2]));
    }
    
    public void a() {
        final Color color = this.i.d();
        this.b(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
    }
    
    private void w() {
        this.j[2] = this.m.p();
        this.k = this.n.p();
        this.y();
    }
    
    private void x() {
        final int red = MathHelper.func_76125_a(Integers.parseInt(this.o.q(), 0), 0, 255);
        final int green = MathHelper.func_76125_a(Integers.parseInt(this.p.q(), 0), 0, 255);
        final int blue = MathHelper.func_76125_a(Integers.parseInt(this.q.q(), 0), 0, 255);
        final int alpha = MathHelper.func_76125_a(Integers.parseInt(this.r.q(), 0), 0, 255);
        this.b(red, green, blue, alpha);
    }
    
    private void b(final int red, final int green, final int blue, final int alpha) {
        this.j = Color.RGBtoHSB(red, green, blue, null);
        this.k = alpha / 255.0f;
        this.y();
    }
    
    private void y() {
        this.m.c(this.j[2]);
        this.n.c(this.k);
        final int[] rgba = this.d();
        this.o.a(Integer.toString(rgba[0]));
        this.p.a(Integer.toString(rgba[1]));
        this.q.a(Integer.toString(rgba[2]));
        this.r.a(Integer.toString(rgba[3]));
    }
    
    @Override
    public void a(final J viewport, final int mx, final int my) {
        super.a(viewport, mx, my);
        viewport.a(mx, my, new J.a() {
            @Override
            public void a(final int lmx, final int lmy) {
                aP.this.d(viewport, lmx, lmy);
            }
        });
    }
    
    private void d(final J viewport, final int lmx, final int lmy) {
        func_73734_a(this.f(), this.g(), this.j(), this.k(), -1442840576);
        func_73734_a(this.f() + 187, this.g() + 105, this.f() + 221, this.g() + 139, -6250336);
        aO.b(this.f() + 188, this.g() + 106, this.f() + 220, this.g() + 138);
        func_73734_a(this.f() + 188, this.g() + 106, this.f() + 220, this.g() + 138, this.v());
    }
    
    static {
        g = new ResourceLocation("textures/gui/widgets.png");
        h = new ResourceLocation("guilib", "textures/gui/color_picker.png");
    }
    
    private static class b extends aI<Float>
    {
        private static final int d = 8;
        private final Supplier<Integer> e;
        
        public b(final String label, final Supplier<Integer> upperColorSupplier) {
            super(0.0f, 1.0f, s -> label, 0.0f);
            this.e = upperColorSupplier;
        }
        
        protected Float b(final float degree) {
            return 1.0f - (degree * (this.c() - this.b()) + this.b());
        }
        
        protected float a(final Float value) {
            return 1.0f - (value - this.b()) / (this.c() - this.b());
        }
        
        @Override
        public void d(final J viewport, final int lmx, final int lmy) {
            super.d(viewport, lmx, lmy);
            func_73734_a(this.f(), this.g(), this.j(), this.k(), -6250336);
            this.func_73733_a(this.f() + 1, this.g() + 1, this.j() - 1, this.k() - 1, (int)this.e.get(), -16777216);
            final int handleCoord = this.g() + 1 + (int)(this.q() * (this.e() - 2 - 8));
            GuiUtils.drawContinuousTexturedBox(aP.g, this.f() + 1, handleCoord, 0, 66, this.i() - 2, 8, 200, 20, 2, 3, 2, 2, this.field_73735_i);
            GlStateManager.func_179094_E();
            GlStateManager.func_179109_b((float)(this.f() + (this.i() - b.b.field_71466_p.field_78288_b) / 2), (float)(this.g() + this.e() / 2), 0.0f);
            GlStateManager.func_179114_b(-90.0f, 0.0f, 0.0f, 1.0f);
            this.func_73732_a(b.b.field_71466_p, this.o().formatLabel(this), 0, 0, this.b(viewport, lmx, lmy) ? 16777120 : 16777215);
            GlStateManager.func_179121_F();
        }
    }
    
    private class a extends S implements Q
    {
        private static final int d = 5;
        private boolean e;
        
        public a() {
            this.b(130, 130);
        }
        
        private float a() {
            return aP.this.j[0];
        }
        
        private void a(final float degreeX) {
            aP.this.j[0] = degreeX;
        }
        
        private float b() {
            return 1.0f - aP.this.j[1];
        }
        
        private void b(final float degreeY) {
            aP.this.j[1] = 1.0f - degreeY;
        }
        
        @Override
        public void d(final J viewport, final int lmx, final int lmy) {
            if (this.e) {
                this.a(MathHelper.func_76131_a((lmx - (this.f() + 1)) / (float)(this.i() - 2), 0.0f, 1.0f));
                this.b(MathHelper.func_76131_a((lmy - (this.g() + 1)) / (float)(this.e() - 2), 0.0f, 1.0f));
                aP.this.y();
            }
            func_73734_a(this.f(), this.g(), this.j(), this.k(), -6250336);
            aP.a.b.field_71446_o.func_110577_a(aP.h);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
            func_152125_a(this.f() + 1, this.g() + 1, 0.0f, 0.0f, 64, 64, this.i() - 2, this.e() - 2, 64.0f, 64.0f);
            GlStateManager.func_179131_c(0.0f, 0.0f, 0.0f, 1.0f);
            this.c((int)(this.f() + 1 + (this.i() - 2) * this.a()), (int)(this.g() + 1 + (this.e() - 2) * this.b()));
        }
        
        private void c(final int x, final int y) {
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            GlStateManager.func_179147_l();
            GlStateManager.func_179090_x();
            GlStateManager.func_179140_f();
            GlStateManager.func_179115_u();
            GlStateManager.func_187422_a(GlStateManager.LogicOp.OR_REVERSE);
            final Tessellator tes = Tessellator.func_178181_a();
            final BufferBuilder buf = tes.func_178180_c();
            buf.func_181668_a(1, DefaultVertexFormats.field_181705_e);
            buf.func_181662_b((double)(x - 5), (double)y, 0.0).func_181675_d();
            buf.func_181662_b((double)(x + 5), (double)y, 0.0).func_181675_d();
            tes.func_78381_a();
            buf.func_181668_a(1, DefaultVertexFormats.field_181705_e);
            buf.func_181662_b((double)x, (double)(y - 5), 0.0).func_181675_d();
            buf.func_181662_b((double)x, (double)(y + 5), 0.0).func_181675_d();
            tes.func_78381_a();
            GlStateManager.func_179134_v();
            GlStateManager.func_179098_w();
        }
        
        @Override
        public boolean c(final J viewport, final int lmx, final int lmy, final G mouseButton) {
            if (mouseButton == G.LEFT && this.b(viewport, lmx, lmy)) {
                this.e = true;
                aP.a.b.func_147118_V().func_147682_a((ISound)PositionedSoundRecord.func_184371_a(SoundEvents.field_187909_gi, 1.0f));
                return true;
            }
            return false;
        }
        
        @Override
        public void e(final J viewport, final int lmx, final int lmy, final G mouseButton) {
            if (mouseButton == G.LEFT) {
                this.e = false;
            }
        }
    }
}
