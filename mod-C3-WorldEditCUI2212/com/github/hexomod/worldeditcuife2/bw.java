// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.awt.Color;
import net.minecraft.util.math.Vec3d;

public class bw extends br<bw>
{
    private Vec3d h;
    double e;
    double f;
    double g;
    private bs i;
    private bs j;
    private bs k;
    private bH l;
    private bH m;
    private boolean n;
    private double o;
    private int p;
    private double q;
    
    public bw() {
        this.n = false;
        this.o = 1.0;
        this.p = 72;
        this.q = 6.283185307179586;
    }
    
    public bw a(final Vec3d centre, final double radX, final double radY) {
        this.h = centre;
        this.e = radX;
        this.f = radY;
        this.g = 0.0;
        return this;
    }
    
    public bw b(final Vec3d centre, final double radX, final double radZ) {
        this.h = centre;
        this.e = radX;
        this.f = 0.0;
        this.g = radZ;
        return this;
    }
    
    public bw c(final Vec3d centre, final double radY, final double radZ) {
        this.h = centre;
        this.e = 0.0;
        this.f = radY;
        this.g = radZ;
        return this;
    }
    
    public bw a(final double e) {
        this.l = new bH(e, e);
        return this;
    }
    
    public bw a(final double e1, final double e2) {
        this.l = new bH(e1, e2);
        return this;
    }
    
    public bw a(final bH vec) {
        this.l = vec;
        return this;
    }
    
    public bw b(final double c) {
        this.m = new bH(c, c);
        return this;
    }
    
    public bw b(final double c1, final double c2) {
        this.m = new bH(c1, c2);
        return this;
    }
    
    public bw b(final bH vec) {
        this.m = vec;
        return this;
    }
    
    public bw a(final bs faceColor) {
        this.i = faceColor;
        return this;
    }
    
    public bw a(final Color color) {
        return this.a(new bs(new bt(color)));
    }
    
    public bw a(final float r, final float g, final float b, final float a) {
        return this.a(new bs(new bt(r, g, b, a)));
    }
    
    public bw b(final bs faceColor) {
        this.k = faceColor;
        return this;
    }
    
    public bw b(final Color color) {
        return this.b(new bs(new bt(color)));
    }
    
    public bw a(final float width, final float r, final float g, final float b, final float a) {
        return this.b(new bs(new bt(width, r, g, b, a)));
    }
    
    public bw c(final bs edgeColor) {
        this.j = edgeColor;
        return this;
    }
    
    public bw a(final float width, final Color color) {
        return this.c(new bs(new bt(width, color)));
    }
    
    public bw b(final float width, final float r, final float g, final float b, final float a) {
        return this.c(new bs(new bt(width, r, g, b, a)));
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
    
    public bs j() {
        return this.k;
    }
    
    public int k() {
        return this.p;
    }
    
    public bw a(final int step) {
        this.p = step;
        return this;
    }
    
    public boolean l() {
        return this.n;
    }
    
    public bw d(final boolean grid) {
        this.n = grid;
        return this;
    }
    
    public bw c(final double gridSpace) {
        this.d(true);
        this.o = gridSpace;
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
        if (this.m != null) {
            if (rx == 0.0) {
                ry += this.m.a;
                rz += this.m.b;
            }
            else if (ry == 0.0) {
                rx += this.m.a;
                rz += this.m.b;
            }
            else if (rz == 0.0) {
                rx += this.m.a;
                ry += this.m.b;
            }
        }
        final double x1 = c1.field_72450_a - viewPos.field_72450_a;
        final double y1 = c1.field_72448_b - viewPos.field_72448_b;
        final double z1 = c1.field_72449_c - viewPos.field_72449_c;
        br.a((br<Object>)this);
        if (this.i != null && br.a((br<Object>)this, this.i)) {
            this.a(x1, y1, z1, rx, ry, rz);
        }
        if (this.l() && this.k != null && br.a((br<Object>)this, this.k)) {
            this.a(this.k.c(), x1, y1, z1, rx, ry, rz);
        }
        if (this.j != null && br.a((br<Object>)this, this.j)) {
            this.b(x1, y1, z1, rx, ry, rz);
        }
        if (this.i != null && br.b((br<Object>)this, this.i)) {
            this.a(x1, y1, z1, rx, ry, rz);
        }
        if (this.l() && this.k != null && br.b((br<Object>)this, this.k)) {
            this.a(this.k.b(), x1, y1, z1, rx, ry, rz);
        }
        if (this.j != null && br.b((br<Object>)this, this.j)) {
            this.b(x1, y1, z1, rx, ry, rz);
        }
        br.b((br<Object>)this);
    }
    
    private void a(final double x1, final double y1, final double z1, final double rx, final double ry, final double rz) {
        if (rx == 0.0) {
            this.a(x1, y1, z1, ry, rz);
        }
        else if (ry == 0.0) {
            this.b(x1, y1, z1, rx, rz);
        }
        else if (rz == 0.0) {
            this.c(x1, y1, z1, rx, ry);
        }
    }
    
    private void a(final double x1, final double y1, final double z1, final double ry, final double rz) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(6, DefaultVertexFormats.field_181705_e);
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        for (int i = 0; i <= this.p; ++i) {
            vertexbuffer.func_181662_b(x1, y1 + ry * Math.cos(i * this.q / this.p), z1 + rz * Math.sin(i * this.q / this.p)).func_181675_d();
        }
        for (int i = 0; i >= -this.p; --i) {
            vertexbuffer.func_181662_b(x1, y1 + ry * Math.cos(i * this.q / this.p), z1 + rz * Math.sin(i * this.q / this.p)).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void b(final double x1, final double y1, final double z1, final double rx, final double rz) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(6, DefaultVertexFormats.field_181705_e);
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        for (int i = 0; i <= this.p; ++i) {
            vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.q / this.p), y1, z1 + rz * Math.sin(i * this.q / this.p)).func_181675_d();
        }
        for (int i = 0; i >= -this.p; --i) {
            vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.q / this.p), y1, z1 + rz * Math.sin(i * this.q / this.p)).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void c(final double x1, final double y1, final double z1, final double rx, final double ry) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(6, DefaultVertexFormats.field_181705_e);
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        for (int i = 0; i <= this.p; ++i) {
            vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.q / this.p), y1 + ry * Math.sin(i * this.q / this.p), z1).func_181675_d();
        }
        for (int i = 0; i >= -this.p; --i) {
            vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.q / this.p), y1 + ry * Math.sin(i * this.q / this.p), z1).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void b(final double x1, final double y1, final double z1, final double rx, final double ry, final double rz) {
        if (rx == 0.0) {
            this.d(x1, y1, z1, ry, rz);
        }
        else if (ry == 0.0) {
            this.e(x1, y1, z1, rx, rz);
        }
        else if (rz == 0.0) {
            this.f(x1, y1, z1, rx, ry);
        }
    }
    
    private void d(final double x1, final double y1, final double z1, final double ry, final double rz) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
        for (int i = 0; i <= this.p; ++i) {
            vertexbuffer.func_181662_b(x1, y1 + ry * Math.cos(i * this.q / this.p), z1 + rz * Math.sin(i * this.q / this.p)).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void e(final double x1, final double y1, final double z1, final double rx, final double rz) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
        for (int i = 0; i <= this.p; ++i) {
            vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.q / this.p), y1, z1 + rz * Math.sin(i * this.q / this.p)).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void f(final double x1, final double y1, final double z1, final double rx, final double ry) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
        for (int i = 0; i <= this.p; ++i) {
            vertexbuffer.func_181662_b(x1 + rx * Math.cos(i * this.q / this.p), y1 + ry * Math.sin(i * this.q / this.p), z1).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void a(final bt gridColor, final double x1, final double y1, final double z1, final double rx, final double ry, final double rz) {
        if (rx == 0.0) {
            this.a(gridColor, x1, y1, z1, ry, rz);
        }
        else if (ry == 0.0) {
            this.b(gridColor, x1, y1, z1, rx, rz);
        }
        else if (rz == 0.0) {
            this.c(gridColor, x1, y1, z1, rx, ry);
        }
    }
    
    private void a(final bt gridColor, final double x1, final double y1, final double z1, final double ry, final double rz) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181706_f);
        final float r = gridColor.c();
        final float g = gridColor.d();
        final float b = gridColor.e();
        final float a = gridColor.f();
        final int posRadiusY = (int)Math.ceil(ry);
        final int negRadiusY = (int)(-Math.ceil(ry));
        final int posRadiusZ = (int)Math.ceil(rz);
        final int negRadiusZ = (int)(-Math.ceil(rz));
        for (double tempY = negRadiusY; tempY <= posRadiusY; tempY += this.o) {
            final double tempZ = rz * Math.cos(Math.asin(tempY / ry));
            vertexbuffer.func_181662_b(x1, y1 + tempY, z1 + tempZ).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY, z1 - tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY, z1 - tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY, z1 + tempZ).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        for (double tempZ2 = negRadiusZ; tempZ2 <= posRadiusZ; tempZ2 += this.o) {
            final double tempY2 = ry * Math.sin(Math.acos(tempZ2 / rz));
            vertexbuffer.func_181662_b(x1, y1 + tempY2, z1 + tempZ2).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY2, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 - tempY2, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 - tempY2, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY2, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1 + tempY2, z1 + tempZ2).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void b(final bt gridColor, final double x1, final double y1, final double z1, final double rx, final double rz) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181706_f);
        final float r = gridColor.c();
        final float g = gridColor.d();
        final float b = gridColor.e();
        final float a = gridColor.f();
        final int posRadiusX = (int)Math.ceil(rx);
        final int negRadiusX = (int)(-Math.ceil(rx));
        final int posRadiusZ = (int)Math.ceil(rz);
        final int negRadiusZ = (int)(-Math.ceil(rz));
        for (double tempX = negRadiusX; tempX <= posRadiusX; tempX += this.o) {
            final double tempZ = rz * Math.cos(Math.asin(tempX / rx));
            vertexbuffer.func_181662_b(x1 + tempX, y1, z1 + tempZ).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1, z1 - tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1, z1 - tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1, z1 + tempZ).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1, z1 + tempZ).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        for (double tempZ2 = negRadiusZ; tempZ2 <= posRadiusZ; tempZ2 += this.o) {
            final double tempX2 = rx * Math.sin(Math.acos(tempZ2 / rz));
            vertexbuffer.func_181662_b(x1 + tempX2, y1, z1 + tempZ2).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 - tempX2, y1, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 - tempX2, y1, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1, z1 + tempZ2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1, z1 + tempZ2).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void c(final bt gridColor, final double x1, final double y1, final double z1, final double rx, final double ry) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181706_f);
        final float r = gridColor.c();
        final float g = gridColor.d();
        final float b = gridColor.e();
        final float a = gridColor.f();
        final int posRadiusX = (int)Math.ceil(rx);
        final int negRadiusX = (int)(-Math.ceil(rx));
        final int posRadiusY = (int)Math.ceil(ry);
        final int negRadiusY = (int)(-Math.ceil(ry));
        for (double tempX = negRadiusX; tempX <= posRadiusX; tempX += this.o) {
            final double tempY = ry * Math.cos(Math.asin(tempX / rx));
            vertexbuffer.func_181662_b(x1 + tempX, y1 + tempY, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 + tempY, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 - tempY, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 - tempY, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 + tempY, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX, y1 + tempY, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        for (double tempY2 = negRadiusY; tempY2 <= posRadiusY; tempY2 += this.o) {
            final double tempX2 = rx * Math.sin(Math.acos(tempY2 / ry));
            vertexbuffer.func_181662_b(x1 + tempX2, y1 + tempY2, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1 + tempY2, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 - tempX2, y1 + tempY2, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 - tempX2, y1 + tempY2, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1 + tempY2, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1 + tempX2, y1 + tempY2, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
}
