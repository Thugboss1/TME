// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.awt.Color;
import net.minecraft.util.math.Vec3d;

public class bz extends br<bz>
{
    private Vec3d k;
    double e;
    double f;
    double g;
    double h;
    double i;
    private bs l;
    private bs m;
    private bs n;
    private bH o;
    private bH p;
    private boolean q;
    private double r;
    private int s;
    private double t;
    bw j;
    
    public bz() {
        this.q = false;
        this.r = 1.0;
        this.s = 72;
        this.t = 6.283185307179586;
        this.j = new bw();
    }
    
    public bz a(final Vec3d centre, final double radX, final double radY, final double minZ, final double maxZ) {
        this.k = centre;
        this.e = radX;
        this.f = radY;
        this.g = 0.0;
        this.h = Math.min(minZ, maxZ);
        this.i = Math.max(minZ, maxZ);
        this.j.a(new Vec3d(centre.field_72450_a, centre.field_72448_b, this.h), radX, radY);
        return this;
    }
    
    public bz b(final Vec3d centre, final double radX, final double radZ, final double minY, final double maxY) {
        this.k = centre;
        this.e = radX;
        this.f = 0.0;
        this.g = radZ;
        this.h = Math.min(minY, maxY);
        this.i = Math.max(minY, maxY);
        this.j.a(new Vec3d(centre.field_72450_a, this.h, centre.field_72449_c), radX, radZ);
        return this;
    }
    
    public bz c(final Vec3d centre, final double radY, final double radZ, final double minX, final double maxX) {
        this.k = centre;
        this.e = 0.0;
        this.f = radY;
        this.g = radZ;
        this.h = Math.min(minX, maxX);
        this.i = Math.max(minX, maxX);
        this.j.a(new Vec3d(this.h, centre.field_72448_b, centre.field_72449_c), radY, radZ);
        return this;
    }
    
    public bz a(final double e) {
        this.o = new bH(e, e);
        this.j.a(e);
        return this;
    }
    
    public bz a(final double e1, final double e2, final double min, final double max) {
        this.o = new bH(e1, e2);
        this.j.a(e1, e2);
        return this;
    }
    
    public bz a(final bH vec, final double min, final double max) {
        this.o = vec;
        this.j.a(vec);
        return this;
    }
    
    public bz b(final double c) {
        this.p = new bH(c, c);
        this.j.a(c);
        return this;
    }
    
    public bz b(final double c1, final double c2, final double min, final double max) {
        this.p = new bH(c1, c2);
        this.j.a(c1, c2);
        return this;
    }
    
    public bz b(final bH vec, final double min, final double max) {
        this.p = vec;
        this.j.a(vec);
        return this;
    }
    
    public bz a(final bs faceColor) {
        this.l = faceColor;
        this.j.a(faceColor);
        return this;
    }
    
    public bz a(final Color color) {
        return this.a(new bs(new bt(color)));
    }
    
    public bz a(final float r, final float g, final float b, final float a) {
        return this.a(new bs(new bt(r, g, b, a)));
    }
    
    public bz b(final bs faceColor) {
        this.n = faceColor;
        return this;
    }
    
    public bz b(final Color color) {
        return this.b(new bs(new bt(color)));
    }
    
    public bz a(final float width, final float r, final float g, final float b, final float a) {
        return this.b(new bs(new bt(width, r, g, b, a)));
    }
    
    public bz c(final bs edgeColor) {
        this.m = edgeColor;
        this.j.c(edgeColor);
        return this;
    }
    
    public bz a(final float width, final Color color) {
        this.c(new bs(new bt(width, color)));
        return this;
    }
    
    public bz b(final float width, final float r, final float g, final float b, final float a) {
        return this.c(new bs(new bt(width, r, g, b, a)));
    }
    
    public Vec3d d() {
        return this.k;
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
    
    public double h() {
        return this.h;
    }
    
    public double i() {
        return this.i;
    }
    
    public bs j() {
        return this.l;
    }
    
    public bs k() {
        return this.m;
    }
    
    public bs l() {
        return this.n;
    }
    
    public int m() {
        return this.s;
    }
    
    public bz a(final int step) {
        this.s = step;
        return this;
    }
    
    public boolean n() {
        return this.q;
    }
    
    public bz d(final boolean grid) {
        this.q = grid;
        return this;
    }
    
    public bz c(final double gridSpace) {
        this.d(true);
        this.r = gridSpace;
        return this;
    }
    
    public void a(final bI viewPos) {
        if (this.k == null) {
            return;
        }
        final Vec3d c1 = this.k;
        double rx = this.e;
        double ry = this.f;
        double rz = this.g;
        if (this.o != null) {
            if (rx == 0.0) {
                ry += this.o.a;
                rz += this.o.b;
            }
            else if (ry == 0.0) {
                rx += this.o.a;
                rz += this.o.b;
            }
            else if (rz == 0.0) {
                rx += this.o.a;
                ry += this.o.b;
            }
        }
        if (this.p != null) {
            if (rx == 0.0) {
                ry += this.p.a;
                rz += this.p.b;
            }
            else if (ry == 0.0) {
                rx += this.p.a;
                rz += this.p.b;
            }
            else if (rz == 0.0) {
                rx += this.p.a;
                ry += this.p.b;
            }
        }
        final double x1 = c1.field_72450_a - viewPos.field_72450_a;
        final double y1 = c1.field_72448_b - viewPos.field_72448_b;
        final double z1 = c1.field_72449_c - viewPos.field_72449_c;
        br.a((br<Object>)this);
        this.d = bF.Hidden;
        this.a(x1, y1, z1, rx, ry, rz, viewPos);
        if (this.n()) {
            this.b(x1, y1, z1, rx, ry, rz, viewPos);
        }
        this.c(x1, y1, z1, rx, ry, rz, viewPos);
        this.d = bF.Normal;
        this.a(x1, y1, z1, rx, ry, rz, viewPos);
        if (this.n()) {
            this.b(x1, y1, z1, rx, ry, rz, viewPos);
        }
        this.c(x1, y1, z1, rx, ry, rz, viewPos);
        br.b((br<Object>)this);
    }
    
    private void a(final double x1, final double y1, final double z1, final double rx, final double ry, final double rz, final bI viewPos) {
        if (rx == 0.0) {
            this.a(x1, y1, z1, ry, rz, viewPos);
        }
        else if (ry == 0.0) {
            this.b(x1, y1, z1, rx, rz, viewPos);
        }
        else if (rz == 0.0) {
            this.c(x1, y1, z1, rx, ry, viewPos);
        }
    }
    
    private void a(final double x1, final double y1, final double z1, final double ry, final double rz, final bI viewPos) {
        if (this.l == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.l)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.l))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        final double min = this.h - viewPos.field_72450_a;
        final double max = this.i - viewPos.field_72450_a;
        for (final double x2 : new double[] { min, max }) {
            vertexbuffer.func_181668_a(6, DefaultVertexFormats.field_181705_e);
            vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
            for (int i = 0; i <= this.s; ++i) {
                vertexbuffer.func_181662_b(x2, y1 + ry * Math.cos(i * this.t / this.s), z1 + rz * Math.sin(i * this.t / this.s)).func_181675_d();
            }
            for (int i = 0; i >= -this.s; --i) {
                vertexbuffer.func_181662_b(x2, y1 + ry * Math.cos(i * this.t / this.s), z1 + rz * Math.sin(i * this.t / this.s)).func_181675_d();
            }
            tessellator.func_78381_a();
        }
        vertexbuffer.func_181668_a(8, DefaultVertexFormats.field_181705_e);
        for (int j = 0; j <= this.s; ++j) {
            for (final double x3 : new double[] { min, max }) {
                vertexbuffer.func_181662_b(x3, y1 + ry * Math.cos(j * this.t / this.s), z1 + rz * Math.sin(j * this.t / this.s)).func_181675_d();
            }
        }
        for (int j = 0; j >= -this.s; --j) {
            for (final double x3 : new double[] { min, max }) {
                vertexbuffer.func_181662_b(x3, y1 + ry * Math.cos(j * this.t / this.s), z1 + rz * Math.sin(j * this.t / this.s)).func_181675_d();
            }
        }
        tessellator.func_78381_a();
    }
    
    private void b(final double x1, final double y1, final double z1, final double rx, final double rz, final bI viewPos) {
        if (this.l == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.l)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.l))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        final double min = this.h - viewPos.field_72448_b;
        final double max = this.i - viewPos.field_72448_b;
        for (final double y2 : new double[] { min, max }) {
            vertexbuffer.func_181668_a(6, DefaultVertexFormats.field_181705_e);
            for (int i = 0; i <= this.s; ++i) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.t / this.s), y2, z1 + rz * Math.sin(i * this.t / this.s)).func_181675_d();
            }
            for (int i = 0; i >= -this.s; --i) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.t / this.s), y2, z1 + rz * Math.sin(i * this.t / this.s)).func_181675_d();
            }
            tessellator.func_78381_a();
        }
        vertexbuffer.func_181668_a(8, DefaultVertexFormats.field_181705_e);
        for (int j = 0; j <= this.s; ++j) {
            for (final double y3 : new double[] { min, max }) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(j * this.t / this.s), y3, z1 + rz * Math.sin(j * this.t / this.s)).func_181675_d();
            }
        }
        for (int j = 0; j >= -this.s; --j) {
            for (final double y3 : new double[] { min, max }) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(j * this.t / this.s), y3, z1 + rz * Math.sin(j * this.t / this.s)).func_181675_d();
            }
        }
        tessellator.func_78381_a();
    }
    
    private void c(final double x1, final double y1, final double z1, final double rx, final double ry, final bI viewPos) {
        if (this.l == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.l)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.l))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        final double min = this.h - viewPos.field_72449_c;
        final double max = this.i - viewPos.field_72449_c;
        for (final double z2 : new double[] { min, max }) {
            vertexbuffer.func_181668_a(6, DefaultVertexFormats.field_181705_e);
            for (int i = 0; i <= this.s; ++i) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.t / this.s), y1 + ry * Math.sin(i * this.t / this.s), z2).func_181675_d();
            }
            for (int i = 0; i >= -this.s; --i) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.t / this.s), y1 + ry * Math.sin(i * this.t / this.s), z2).func_181675_d();
            }
            tessellator.func_78381_a();
        }
        vertexbuffer.func_181668_a(8, DefaultVertexFormats.field_181705_e);
        for (int j = 0; j <= this.s; ++j) {
            for (final double z3 : new double[] { min, max }) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(j * this.t / this.s), y1 + ry * Math.sin(j * this.t / this.s), z3).func_181675_d();
            }
        }
        for (int j = 0; j >= -this.s; --j) {
            for (final double z3 : new double[] { min, max }) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(j * this.t / this.s), y1 + ry * Math.sin(j * this.t / this.s), z3).func_181675_d();
            }
        }
        tessellator.func_78381_a();
    }
    
    private void b(final double x1, final double y1, final double z1, final double rx, final double ry, final double rz, final bI viewPos) {
        if (rx == 0.0) {
            this.d(x1, y1, z1, ry, rz, viewPos);
        }
        else if (ry == 0.0) {
            this.e(x1, y1, z1, rx, rz, viewPos);
        }
        else if (rz == 0.0) {
            this.f(x1, y1, z1, rx, ry, viewPos);
        }
    }
    
    private void d(final double x1, final double y1, final double z1, final double ry, final double rz, final bI viewPos) {
        if (this.n == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.n)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.n))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181706_f);
        final float r = (this.d == bF.Hidden) ? this.n.c().c() : this.n.b().c();
        final float g = (this.d == bF.Hidden) ? this.n.c().d() : this.n.b().d();
        final float b = (this.d == bF.Hidden) ? this.n.c().e() : this.n.b().e();
        final float a = (this.d == bF.Hidden) ? this.n.c().f() : this.n.b().f();
        final int posRadiusY = (int)Math.ceil(ry);
        final int negRadiusY = (int)(-Math.ceil(ry));
        final int posRadiusZ = (int)Math.ceil(rz);
        final int negRadiusZ = (int)(-Math.ceil(rz));
        final double min = this.h - viewPos.field_72450_a;
        final double max = this.i - viewPos.field_72450_a;
        for (double tempY = negRadiusY; tempY <= posRadiusY; tempY += this.r) {
            final double tempZ = rz * Math.cos(Math.asin(tempY / ry));
            vertexbuffer.func_181662_b(x1, y1 + tempY, z1 + tempZ).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(max, y1 + tempY, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(max, y1 + tempY, z1 - tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(min, y1 + tempY, z1 - tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(min, y1 + tempY, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(max, y1 + tempY, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY, z1 + tempZ).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        for (double tempZ2 = negRadiusZ; tempZ2 <= posRadiusZ; tempZ2 += this.r) {
            final double tempY2 = ry * Math.sin(Math.acos(tempZ2 / rz));
            vertexbuffer.func_181662_b(x1, y1 + tempY2, z1 + tempZ2).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(max, y1 + tempY2, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(max, y1 - tempY2, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(min, y1 - tempY2, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(min, y1 + tempY2, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(max, y1 + tempY2, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY2, z1 + tempZ2).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void e(final double x1, final double y1, final double z1, final double rx, final double rz, final bI viewPos) {
        if (this.n == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.n)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.n))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181706_f);
        final float r = (this.d == bF.Hidden) ? this.n.c().c() : this.n.b().c();
        final float g = (this.d == bF.Hidden) ? this.n.c().d() : this.n.b().d();
        final float b = (this.d == bF.Hidden) ? this.n.c().e() : this.n.b().e();
        final float a = (this.d == bF.Hidden) ? this.n.c().f() : this.n.b().f();
        final int posRadiusX = (int)Math.ceil(rx);
        final int negRadiusX = (int)(-Math.ceil(rx));
        final int posRadiusZ = (int)Math.ceil(rz);
        final int negRadiusZ = (int)(-Math.ceil(rz));
        final double min = this.h - viewPos.field_72448_b;
        final double max = this.i - viewPos.field_72448_b;
        for (double tempX = negRadiusX; tempX <= posRadiusX; tempX += this.r) {
            final double tempZ = rz * Math.cos(Math.asin(tempX / rx));
            vertexbuffer.func_181662_b(x1 + tempX, max, z1 + tempZ).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, max, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, max, z1 - tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, min, z1 - tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, min, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, max, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, max, z1 + tempZ).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        for (double tempZ2 = negRadiusZ; tempZ2 <= posRadiusZ; tempZ2 += this.r) {
            final double tempX2 = rx * Math.sin(Math.acos(tempZ2 / rz));
            vertexbuffer.func_181662_b(x1 + tempX2, max, z1 + tempZ2).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, max, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 - tempX2, max, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 - tempX2, min, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, min, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, max, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, max, z1 + tempZ2).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void f(final double x1, final double y1, final double z1, final double rx, final double ry, final bI viewPos) {
        if (this.n == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.n)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.n))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181706_f);
        final float r = (this.d == bF.Hidden) ? this.n.c().c() : this.n.b().c();
        final float g = (this.d == bF.Hidden) ? this.n.c().d() : this.n.b().d();
        final float b = (this.d == bF.Hidden) ? this.n.c().e() : this.n.b().e();
        final float a = (this.d == bF.Hidden) ? this.n.c().f() : this.n.b().f();
        final int posRadiusX = (int)Math.ceil(rx);
        final int negRadiusX = (int)(-Math.ceil(rx));
        final int posRadiusY = (int)Math.ceil(ry);
        final int negRadiusY = (int)(-Math.ceil(ry));
        final double min = this.h - viewPos.field_72449_c;
        final double max = this.i - viewPos.field_72449_c;
        for (double tempX = negRadiusX; tempX <= posRadiusX; tempX += this.r) {
            final double tempY = ry * Math.cos(Math.asin(tempX / rx));
            vertexbuffer.func_181662_b(x1 + tempX, y1 + tempY, max).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 + tempY, max).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 + tempY, min).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 - tempY, min).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 - tempY, max).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 + tempY, max).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 + tempY, max).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        for (double tempY2 = negRadiusY; tempY2 <= posRadiusY; tempY2 += this.r) {
            final double tempX2 = rx * Math.sin(Math.acos(tempY2 / ry));
            vertexbuffer.func_181662_b(x1 + tempX2, y1 + tempY2, max).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1 + tempY2, max).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1 + tempY2, min).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 - tempX2, y1 + tempY2, min).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 - tempX2, y1 + tempY2, max).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1 + tempY2, max).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1 + tempY2, max).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void c(final double x1, final double y1, final double z1, final double rx, final double ry, final double rz, final bI viewPos) {
        if (rx == 0.0) {
            this.g(x1, y1, z1, ry, rz, viewPos);
        }
        else if (ry == 0.0) {
            this.h(x1, y1, z1, rx, rz, viewPos);
        }
        else if (rz == 0.0) {
            this.i(x1, y1, z1, rx, ry, viewPos);
        }
    }
    
    private void g(final double x1, final double y1, final double z1, final double ry, final double rz, final bI viewPos) {
        if (this.m == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.m)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.m))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        final double min = this.h - viewPos.field_72450_a;
        for (double max = this.i - viewPos.field_72450_a, x2 = min; x2 <= max; x2 += this.r) {
            vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
            for (int i = 0; i <= this.s; ++i) {
                vertexbuffer.func_181662_b(x2, y1 + ry * Math.cos(i * this.t / this.s), z1 + rz * Math.sin(i * this.t / this.s)).func_181675_d();
            }
            tessellator.func_78381_a();
        }
    }
    
    private void h(final double x1, double y1, final double z1, final double rx, final double rz, final bI viewPos) {
        if (this.m == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.m)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.m))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        final double min = this.h - viewPos.field_72448_b;
        double max;
        int i;
        for (max = this.i - viewPos.field_72448_b, y1 = min; y1 <= max; y1 += this.r) {
            vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
            for (i = 0; i <= this.s; ++i) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.t / this.s), y1, z1 + rz * Math.sin(i * this.t / this.s)).func_181675_d();
            }
            tessellator.func_78381_a();
        }
    }
    
    private void i(final double x1, final double y1, double z1, final double rx, final double ry, final bI viewPos) {
        if (this.m == null || (this.d == bF.Hidden && !br.a((br<Object>)this, this.m)) || (this.d == bF.Normal && !br.b((br<Object>)this, this.m))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        final double min = this.h - viewPos.field_72449_c;
        double max;
        int i;
        for (max = this.i - viewPos.field_72449_c, z1 = min; z1 <= max; z1 += this.r) {
            vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
            for (i = 0; i <= this.s; ++i) {
                vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.t / this.s), y1 + ry * Math.sin(i * this.t / this.s), z1).func_181675_d();
            }
            tessellator.func_78381_a();
        }
    }
}
