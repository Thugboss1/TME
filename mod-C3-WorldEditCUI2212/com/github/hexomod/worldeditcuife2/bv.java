// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.awt.Color;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class bv extends br<bv>
{
    private Vec3d f;
    private Vec3d g;
    int e;
    private bs h;
    private bs i;
    private bs j;
    private bH k;
    private bH l;
    private boolean m;
    private double n;
    
    public bv() {
        this.m = false;
        this.n = 1.0;
    }
    
    public bv a(final bH corner1, final bH corner2, final double x) {
        this.f = new Vec3d(x, Math.min(corner1.a, corner2.a), Math.min(corner1.b, corner2.b));
        this.g = new Vec3d(x, Math.max(corner1.a, corner2.a), Math.max(corner1.b, corner2.b));
        this.e = 1;
        return this;
    }
    
    public bv b(final bH corner1, final bH corner2, final double y) {
        this.f = new Vec3d(Math.min(corner1.a, corner2.a), y, Math.min(corner1.b, corner2.b));
        this.g = new Vec3d(Math.max(corner1.a, corner2.a), y, Math.max(corner1.b, corner2.b));
        this.e = 2;
        return this;
    }
    
    public bv c(final bH corner1, final bH corner2, final double z) {
        this.f = new Vec3d(Math.min(corner1.a, corner2.a), Math.min(corner1.b, corner2.b), z);
        this.g = new Vec3d(Math.max(corner1.a, corner2.a), Math.max(corner1.b, corner2.b), z);
        this.e = 3;
        return this;
    }
    
    public bv a(final double e) {
        this.k = new bH(e, e);
        return this;
    }
    
    public bv a(final double e1, final double e2) {
        this.k = new bH(e1, e2);
        return this;
    }
    
    public bv a(final bH vec) {
        this.k = vec;
        return this;
    }
    
    public bv b(final double c) {
        this.l = new bH(c, c);
        return this;
    }
    
    public bv b(final double c1, final double c2) {
        this.l = new bH(c1, c2);
        return this;
    }
    
    public bv b(final bH vec) {
        this.l = vec;
        return this;
    }
    
    public bv a(final bs faceColor) {
        this.h = faceColor;
        return this;
    }
    
    public bv a(final Color color) {
        return this.a(new bs(new bt(color)));
    }
    
    public bv a(final float r, final float g, final float b, final float a) {
        return this.a(new bs(new bt(r, g, b, a)));
    }
    
    public bv b(final bs faceColor) {
        this.j = faceColor;
        return this;
    }
    
    public bv b(final Color color) {
        return this.b(new bs(new bt(color)));
    }
    
    public bv a(final float width, final float r, final float g, final float b, final float a) {
        return this.b(new bs(new bt(width, r, g, b, a)));
    }
    
    public bv c(final bs edgeColor) {
        this.i = edgeColor;
        return this;
    }
    
    public bv a(final float width, final Color color) {
        return this.c(new bs(new bt(width, color)));
    }
    
    public bv b(final float width, final float r, final float g, final float b, final float a) {
        return this.c(new bs(new bt(width, r, g, b, a)));
    }
    
    public Vec3d d() {
        return this.f;
    }
    
    public Vec3d e() {
        return this.g;
    }
    
    public bs f() {
        return this.h;
    }
    
    public bs g() {
        return this.i;
    }
    
    public bs h() {
        return this.j;
    }
    
    public boolean i() {
        return this.m;
    }
    
    public bv d(final boolean grid) {
        this.m = grid;
        return this;
    }
    
    public bv c(final double gridSpace) {
        this.d(true);
        this.n = gridSpace;
        return this;
    }
    
    public void a(final bI viewPos) {
        if (this.f == null || this.g == null) {
            return;
        }
        Vec3d p1 = this.f;
        Vec3d p2 = this.g;
        if (this.k != null) {
            switch (this.e) {
                case 1: {
                    p1 = this.f.func_72441_c(0.0, -this.k.a, -this.k.b);
                    p2 = this.g.func_72441_c(0.0, this.k.a, this.k.b);
                    break;
                }
                case 2: {
                    p1 = this.f.func_72441_c(-this.k.a, 0.0, -this.k.b);
                    p2 = this.g.func_72441_c(this.k.a, 0.0, this.k.b);
                    break;
                }
                case 3: {
                    p1 = this.f.func_72441_c(-this.k.a, -this.k.b, 0.0);
                    p2 = this.g.func_72441_c(this.k.a, this.k.b, 0.0);
                    break;
                }
            }
        }
        if (this.l != null) {
            switch (this.e) {
                case 1: {
                    p1 = this.f.func_72441_c(0.0, this.l.a, this.l.b);
                    p2 = this.g.func_72441_c(0.0, -this.l.a, -this.l.b);
                    break;
                }
                case 2: {
                    p1 = this.f.func_72441_c(this.l.a, 0.0, this.l.b);
                    p2 = this.g.func_72441_c(-this.l.a, 0.0, -this.l.b);
                    break;
                }
                case 3: {
                    p1 = this.f.func_72441_c(this.l.a, this.l.b, 0.0);
                    p2 = this.g.func_72441_c(-this.l.a, -this.l.b, 0.0);
                    break;
                }
            }
        }
        final double x1 = p1.field_72450_a - viewPos.field_72450_a;
        final double y1 = p1.field_72448_b - viewPos.field_72448_b;
        final double z1 = p1.field_72449_c - viewPos.field_72449_c;
        final double x2 = p2.field_72450_a - viewPos.field_72450_a;
        final double y2 = p2.field_72448_b - viewPos.field_72448_b;
        final double z2 = p2.field_72449_c - viewPos.field_72449_c;
        br.a((br<Object>)this);
        if (this.h != null && br.a((br<Object>)this, this.h)) {
            this.a(x1, y1, z1, x2, y2, z2);
            this.b(x1, y1, z1, x2, y2, z2);
        }
        if (this.i() && this.j != null && br.a((br<Object>)this, this.j)) {
            this.a(this.j.c(), x1, y1, z1, x2, y2, z2);
        }
        if (this.i != null && br.a((br<Object>)this, this.i)) {
            this.c(x1, y1, z1, x2, y2, z2);
        }
        if (this.h != null && br.b((br<Object>)this, this.h)) {
            this.a(x1, y1, z1, x2, y2, z2);
            this.b(x1, y1, z1, x2, y2, z2);
        }
        if (this.i() && this.j != null && br.b((br<Object>)this, this.j)) {
            this.a(this.j.b(), x1, y1, z1, x2, y2, z2);
        }
        if (this.i != null && br.b((br<Object>)this, this.i)) {
            this.c(x1, y1, z1, x2, y2, z2);
        }
        br.b((br<Object>)this);
    }
    
    private void a(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        switch (this.e) {
            case 1:
            case 2: {
                vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
                vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
                break;
            }
            case 3: {
                vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
                vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
                break;
            }
        }
        tessellator.func_78381_a();
    }
    
    private void b(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        switch (this.e) {
            case 1:
            case 2: {
                vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
                vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
                break;
            }
            case 3: {
                vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
                vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
                break;
            }
        }
        tessellator.func_78381_a();
    }
    
    private void c(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(2, DefaultVertexFormats.field_181705_e);
        switch (this.e) {
            case 1:
            case 2: {
                vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
                vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
                break;
            }
            case 3: {
                vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
                vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
                break;
            }
        }
        tessellator.func_78381_a();
    }
    
    private void a(final bt gridColor, final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        final float r = gridColor.c();
        final float g = gridColor.d();
        final float b = gridColor.e();
        final float a = gridColor.f();
        switch (this.e) {
            case 1: {
                for (double z3 = z1; z3 <= z2; z3 += this.n) {
                    vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z3).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                }
                for (double y3 = y1; y3 <= y2; y3 += this.n) {
                    vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                }
                break;
            }
            case 2: {
                for (double z3 = z1; z3 <= z2; z3 += this.n) {
                    vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z3).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                }
                for (double x3 = x1; x3 <= x2; x3 += this.n) {
                    vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x3, y2, z2).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x3, y2, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                }
                break;
            }
            case 3: {
                for (double x3 = x1; x3 <= x2; x3 += this.n) {
                    vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x3, y2, z2).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x3, y2, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                }
                for (double y3 = y1; y3 <= y2; y3 += this.n) {
                    vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                }
                break;
            }
        }
        tessellator.func_78381_a();
    }
    
    public static void a(final bv box2d, final bI viewPos) {
        box2d.a(viewPos);
    }
}
