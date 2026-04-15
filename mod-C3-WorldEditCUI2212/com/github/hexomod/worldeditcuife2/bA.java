// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.awt.Color;
import net.minecraft.util.math.Vec3d;

public class bA extends br<bA>
{
    private Vec3d h;
    double e;
    double f;
    double g;
    private bs i;
    private bs j;
    private bH k;
    private bH l;
    private double m;
    private int n;
    private double o;
    
    public bA() {
        this.m = 1.0;
        this.n = 72;
        this.o = 6.283185307179586;
    }
    
    public bA(final Vec3d centre, final double radX, final double radY, final double radZ) {
        this.m = 1.0;
        this.n = 72;
        this.o = 6.283185307179586;
        this.a(centre, radX, radY, radZ);
    }
    
    public bA a(final Vec3d centre, final double radX, final double radY, final double radZ) {
        this.h = centre;
        this.e = radX;
        this.f = radY;
        this.g = radZ;
        return this;
    }
    
    public bA a(final double e) {
        this.k = new bH(e, e);
        return this;
    }
    
    public bA a(final double e1, final double e2, final double min, final double max) {
        this.k = new bH(e1, e2);
        return this;
    }
    
    public bA a(final bH vec, final double min, final double max) {
        this.k = vec;
        return this;
    }
    
    public bA b(final double c) {
        this.l = new bH(c, c);
        return this;
    }
    
    public bA b(final double c1, final double c2, final double min, final double max) {
        this.l = new bH(c1, c2);
        return this;
    }
    
    public bA b(final bH vec, final double min, final double max) {
        this.l = vec;
        return this;
    }
    
    public bA a(final bs faceColor) {
        this.i = faceColor;
        return this;
    }
    
    public bA a(final Color color) {
        return this.a(new bs(new bt(color)));
    }
    
    public bA a(final float r, final float g, final float b, final float a) {
        return this.a(new bs(new bt(r, g, b, a)));
    }
    
    public bA b(final bs edgeColor) {
        this.j = edgeColor;
        return this;
    }
    
    public bA a(final float width, final Color color) {
        this.b(new bs(new bt(width, color)));
        return this;
    }
    
    public bA a(final float width, final float r, final float g, final float b, final float a) {
        return this.b(new bs(new bt(width, r, g, b, a)));
    }
    
    public Vec3d d() {
        return this.h;
    }
    
    public double e() {
        return this.e;
    }
    
    public double f() {
        return this.f;
    }
    
    public double g() {
        return this.g;
    }
    
    public bs h() {
        return this.i;
    }
    
    public bs i() {
        return this.j;
    }
    
    public int j() {
        return this.n;
    }
    
    public bA a(final int step) {
        this.n = step;
        return this;
    }
    
    public bA c(final double gridSpace) {
        this.m = gridSpace;
        return this;
    }
    
    public void a(final bI viewPos) {
        if (this.h == null) {
            return;
        }
        final Vec3d c1 = this.h;
        double rx = this.e;
        double ry = this.f;
        double rz = this.g;
        if (this.k != null) {
            if (rx == 0.0) {
                ry += this.k.a;
                rz += this.k.b;
            }
            else if (ry == 0.0) {
                rx += this.k.a;
                rz += this.k.b;
            }
            else if (rz == 0.0) {
                rx += this.k.a;
                ry += this.k.b;
            }
        }
        if (this.l != null) {
            if (rx == 0.0) {
                ry += this.l.a;
                rz += this.l.b;
            }
            else if (ry == 0.0) {
                rx += this.l.a;
                rz += this.l.b;
            }
            else if (rz == 0.0) {
                rx += this.l.a;
                ry += this.l.b;
            }
        }
        final double x1 = c1.field_72450_a - viewPos.field_72450_a;
        final double y1 = c1.field_72448_b - viewPos.field_72448_b;
        final double z1 = c1.field_72449_c - viewPos.field_72449_c;
        br.a((br<Object>)this);
        this.d = bF.Hidden;
        this.d(x1, y1, z1, rx, ry, rz, viewPos);
        this.e(x1, y1, z1, rx, ry, rz, viewPos);
        this.d = bF.Normal;
        this.d(x1, y1, z1, rx, ry, rz, viewPos);
        this.e(x1, y1, z1, rx, ry, rz, viewPos);
        br.b((br<Object>)this);
    }
    
    private void d(double x1, final double y1, final double z1, final double rx, final double ry, final double rz, final bI viewPos) {
        if (this.i == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.i)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.i))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        for (double xs = -rx + this.m; xs <= rx; xs += this.m) {
            vertexbuffer.func_181668_a(8, DefaultVertexFormats.field_181705_e);
            for (int i = 0; i <= this.n; ++i) {
                for (final double x2 : new double[] { xs - this.m, xs }) {
                    x1 = this.h.field_72450_a - x2 - viewPos.field_72450_a;
                    vertexbuffer.func_181662_b(x1, y1 + ry * Math.cos(i * this.o / this.n) * Math.sin(Math.acos(x2 / rx)), z1 + rz * Math.sin(i * this.o / this.n) * Math.sin(Math.acos(x2 / rx))).func_181675_d();
                }
            }
            tessellator.func_78381_a();
        }
    }
    
    private void e(final double x1, final double y1, final double z1, final double rx, final double ry, final double rz, final bI viewPos) {
        this.a(x1, y1, z1, rx, ry, rz, viewPos);
        this.b(x1, y1, z1, rx, ry, rz, viewPos);
        this.c(x1, y1, z1, rx, ry, rz, viewPos);
    }
    
    protected void a(double x1, final double y1, final double z1, final double rx, final double ry, final double rz, final bI viewPos) {
        if (this.j == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.j)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.j))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        for (double x2 = -rx; x2 <= rx; x2 += this.m) {
            vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
            x1 = this.h.field_72450_a - x2 - viewPos.field_72450_a;
            for (int i = 0; i <= this.n; ++i) {
                vertexbuffer.func_181662_b(x1, y1 + ry * Math.cos(i * this.o / this.n) * Math.sin(Math.acos(x2 / rx)), z1 + rz * Math.sin(i * this.o / this.n) * Math.sin(Math.acos(x2 / rx))).func_181675_d();
            }
            tessellator.func_78381_a();
        }
    }
    
    protected void b(final double x1, double y1, final double z1, final double rx, final double ry, final double rz, final bI viewPos) {
        if (this.j == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.j)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.j))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        for (double y2 = -ry; y2 <= ry; y2 += this.m) {
            vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
            y1 = this.h.field_72448_b - y2 - viewPos.field_72448_b;
            for (int i = 0; i <= this.n; ++i) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.o / this.n) * Math.cos(Math.asin(y2 / ry)), y1, z1 + rz * Math.sin(i * this.o / this.n) * Math.cos(Math.asin(y2 / ry))).func_181675_d();
            }
            tessellator.func_78381_a();
        }
    }
    
    protected void c(final double x1, final double y1, double z1, final double rx, final double ry, final double rz, final bI viewPos) {
        if (this.j == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.j)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.j))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        for (double z2 = -rz; z2 <= rz; z2 += this.m) {
            vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
            z1 = this.h.field_72449_c - z2 - viewPos.field_72449_c;
            for (int i = 0; i <= this.n; ++i) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.o / this.n) * Math.sin(Math.acos(z2 / rz)), y1 + ry * Math.sin(i * this.o / this.n) * Math.sin(Math.acos(z2 / rz)), z1).func_181675_d();
            }
            tessellator.func_78381_a();
        }
    }
}
