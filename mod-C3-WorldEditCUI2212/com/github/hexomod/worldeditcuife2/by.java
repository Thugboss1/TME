// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.util.Iterator;
import java.awt.Color;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import java.util.HashMap;
import net.minecraft.util.EnumFacing;
import java.util.Map;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class by extends br<by>
{
    private Vec3d e;
    private Vec3d f;
    private Map<EnumFacing, bs> g;
    private Map<EnumFacing, bs> h;
    private boolean i;
    private Map<bE, bs> j;
    private boolean k;
    private double l;
    private double m;
    private double n;
    private double o;
    private double p;
    private double q;
    private boolean r;
    private double s;
    private bF t;
    
    public by() {
        this.g = new HashMap<EnumFacing, bs>(6);
        this.h = new HashMap<EnumFacing, bs>(6);
        this.j = new HashMap<bE, bs>(12);
        this.l = 0.0;
        this.m = 0.0;
        this.n = 0.0;
        this.o = 0.0;
        this.p = 0.0;
        this.q = 0.0;
        this.r = false;
        this.s = 1.0;
        this.t = bF.Hidden;
        this.e = null;
        this.f = null;
    }
    
    public by(final Vec3d corner1, final Vec3d corner2) {
        this.g = new HashMap<EnumFacing, bs>(6);
        this.h = new HashMap<EnumFacing, bs>(6);
        this.j = new HashMap<bE, bs>(12);
        this.l = 0.0;
        this.m = 0.0;
        this.n = 0.0;
        this.o = 0.0;
        this.p = 0.0;
        this.q = 0.0;
        this.r = false;
        this.s = 1.0;
        this.t = bF.Hidden;
        this.a(corner1, corner2);
    }
    
    public by(final BlockPos blockPos) {
        this.g = new HashMap<EnumFacing, bs>(6);
        this.h = new HashMap<EnumFacing, bs>(6);
        this.j = new HashMap<bE, bs>(12);
        this.l = 0.0;
        this.m = 0.0;
        this.n = 0.0;
        this.o = 0.0;
        this.p = 0.0;
        this.q = 0.0;
        this.r = false;
        this.s = 1.0;
        this.t = bF.Hidden;
        this.a(blockPos);
    }
    
    public by(final bD boundingBox) {
        this.g = new HashMap<EnumFacing, bs>(6);
        this.h = new HashMap<EnumFacing, bs>(6);
        this.j = new HashMap<bE, bs>(12);
        this.l = 0.0;
        this.m = 0.0;
        this.n = 0.0;
        this.o = 0.0;
        this.p = 0.0;
        this.q = 0.0;
        this.r = false;
        this.s = 1.0;
        this.t = bF.Hidden;
        this.a(boundingBox.a());
    }
    
    public by(final AxisAlignedBB axisAlignedBB) {
        this.g = new HashMap<EnumFacing, bs>(6);
        this.h = new HashMap<EnumFacing, bs>(6);
        this.j = new HashMap<bE, bs>(12);
        this.l = 0.0;
        this.m = 0.0;
        this.n = 0.0;
        this.o = 0.0;
        this.p = 0.0;
        this.q = 0.0;
        this.r = false;
        this.s = 1.0;
        this.t = bF.Hidden;
        this.a(axisAlignedBB);
    }
    
    public by a(final Vec3d corner1, final Vec3d corner2) {
        this.e = ((corner1 == null) ? null : ((corner2 == null) ? null : new Vec3d(Math.min(corner1.field_72450_a, corner2.field_72450_a), Math.min(corner1.field_72448_b, corner2.field_72448_b), Math.min(corner1.field_72449_c, corner2.field_72449_c))));
        this.f = ((corner2 == null) ? null : ((corner1 == null) ? null : new Vec3d(Math.max(corner1.field_72450_a, corner2.field_72450_a), Math.max(corner1.field_72448_b, corner2.field_72448_b), Math.max(corner1.field_72449_c, corner2.field_72449_c))));
        return this;
    }
    
    public by a(final BlockPos blockPos) {
        final Vec3d corner1 = (blockPos == null) ? null : new Vec3d((double)blockPos.func_177958_n(), (double)blockPos.func_177956_o(), (double)blockPos.func_177952_p());
        final Vec3d corner2 = (blockPos == null) ? null : corner1.func_72441_c(1.0, 1.0, 1.0);
        this.a(corner1, corner2);
        return this;
    }
    
    public by a(final bD boundingBox) {
        return this.a(boundingBox.a());
    }
    
    public by a(final AxisAlignedBB axisAlignedBB) {
        final Vec3d corner1 = new Vec3d(axisAlignedBB.field_72340_a, axisAlignedBB.field_72338_b, axisAlignedBB.field_72339_c);
        final Vec3d corner2 = new Vec3d(axisAlignedBB.field_72336_d, axisAlignedBB.field_72337_e, axisAlignedBB.field_72334_f);
        this.a(corner1, corner2);
        return this;
    }
    
    public by a(final double e) {
        this.n = e;
        this.m = e;
        this.l = e;
        return this;
    }
    
    public by a(final double eX, final double eY, final double eZ) {
        this.l = eX;
        this.m = eY;
        this.n = eZ;
        return this;
    }
    
    public by a(final Vec3d vec) {
        this.l = vec.field_72450_a;
        this.m = vec.field_72448_b;
        this.n = vec.field_72449_c;
        return this;
    }
    
    public by b(final double c) {
        this.q = c;
        this.p = c;
        this.o = c;
        return this;
    }
    
    public by b(final double cX, final double cY, final double cZ) {
        this.o = cX;
        this.p = cY;
        this.q = cZ;
        return this;
    }
    
    public by b(final Vec3d vec) {
        this.o = vec.field_72450_a;
        this.p = vec.field_72448_b;
        this.q = vec.field_72449_c;
        return this;
    }
    
    public by a(final EnumFacing face, final bs faceColor) {
        this.g.put(face, faceColor);
        this.i = false;
        return this;
    }
    
    public by a(final EnumFacing face, final Color color) {
        return this.a(face, new bs(new bt(color)));
    }
    
    public by a(final bs faceColor) {
        for (final EnumFacing face : EnumFacing.values()) {
            this.g.put(face, faceColor);
        }
        this.i = true;
        return this;
    }
    
    public by a(final Color color) {
        return this.a(new bs(new bt(color)));
    }
    
    public by a(final EnumFacing face) {
        this.g.remove(face);
        return this;
    }
    
    public by d() {
        this.g.clear();
        return this;
    }
    
    public by b(final EnumFacing face, final bs gridColor) {
        this.h.put(face, gridColor);
        this.i = false;
        return this;
    }
    
    public by b(final EnumFacing face, final Color color) {
        return this.b(face, new bs(new bt(color)));
    }
    
    public by b(final bs faceColor) {
        for (final EnumFacing face : EnumFacing.values()) {
            this.h.put(face, faceColor);
        }
        this.i = true;
        return this;
    }
    
    public by a(final float width, final Color color) {
        return this.b(new bs(new bt(width, color)));
    }
    
    public by b(final EnumFacing face) {
        this.h.remove(face);
        return this;
    }
    
    public by e() {
        this.h.clear();
        return this;
    }
    
    public by a(final bE edge, final bs edgeColor) {
        this.j.put(bE.a(edge), edgeColor);
        this.k = false;
        return this;
    }
    
    public by a(final bE edge, final float width, final Color color) {
        return this.a(bE.a(edge), new bs(new bt(width, color)));
    }
    
    public by c(final bs edgeColor) {
        this.a(bE.DOWN_NORTH, edgeColor);
        this.a(bE.DOWN_SOUTH, edgeColor);
        this.a(bE.DOWN_WEST, edgeColor);
        this.a(bE.DOWN_EAST, edgeColor);
        return this;
    }
    
    public by b(final float width, final Color color) {
        return this.c(new bs(new bt(width, color)));
    }
    
    public by d(final bs edgeColor) {
        this.a(bE.UP_NORTH, edgeColor);
        this.a(bE.UP_SOUTH, edgeColor);
        this.a(bE.UP_WEST, edgeColor);
        this.a(bE.UP_EAST, edgeColor);
        return this;
    }
    
    public by c(final float width, final Color color) {
        return this.d(new bs(new bt(width, color)));
    }
    
    public by e(final bs edgeColor) {
        this.a(bE.NORTH_DOWN, edgeColor);
        this.a(bE.NORTH_UP, edgeColor);
        this.a(bE.NORTH_WEST, edgeColor);
        this.a(bE.NORTH_EAST, edgeColor);
        return this;
    }
    
    public by d(final float width, final Color color) {
        return this.e(new bs(new bt(width, color)));
    }
    
    public by f(final bs edgeColor) {
        this.a(bE.SOUTH_DOWN, edgeColor);
        this.a(bE.SOUTH_UP, edgeColor);
        this.a(bE.SOUTH_WEST, edgeColor);
        this.a(bE.SOUTH_EAST, edgeColor);
        return this;
    }
    
    public by e(final float width, final Color color) {
        return this.f(new bs(new bt(width, color)));
    }
    
    public by g(final bs edgeColor) {
        this.a(bE.WEST_DOWN, edgeColor);
        this.a(bE.WEST_UP, edgeColor);
        this.a(bE.WEST_NORTH, edgeColor);
        this.a(bE.WEST_SOUTH, edgeColor);
        return this;
    }
    
    public by f(final float width, final Color color) {
        return this.g(new bs(new bt(width, color)));
    }
    
    public by h(final bs edgeColor) {
        this.a(bE.EAST_DOWN, edgeColor);
        this.a(bE.EAST_UP, edgeColor);
        this.a(bE.EAST_NORTH, edgeColor);
        this.a(bE.EAST_SOUTH, edgeColor);
        return this;
    }
    
    public by g(final float width, final Color color) {
        return this.h(new bs(new bt(width, color)));
    }
    
    public by i(final bs edgeColor) {
        for (final bE edge : bE.UNIQUE_EDGES) {
            this.j.put(edge, edgeColor);
        }
        this.k = true;
        return this;
    }
    
    public by h(final float width, final Color color) {
        return this.i(new bs(new bt(width, color)));
    }
    
    public by a(final bE edge) {
        this.j.remove(edge);
        return this;
    }
    
    public by f() {
        this.j.clear();
        return this;
    }
    
    public Vec3d g() {
        return this.e;
    }
    
    public Vec3d h() {
        return this.f;
    }
    
    public bs c(final EnumFacing face) {
        return this.g.get(face);
    }
    
    public bs d(final EnumFacing face) {
        return this.h.get(face);
    }
    
    public bs b(final bE edge) {
        return this.j.get(edge);
    }
    
    public boolean i() {
        return this.r;
    }
    
    public by d(final boolean grid) {
        this.r = grid;
        return this;
    }
    
    public by c(final double gridSpace) {
        this.d(true);
        this.s = gridSpace;
        return this;
    }
    
    public void a(final bI viewPos) {
        if (this.e == null || this.f == null) {
            return;
        }
        Vec3d p1 = this.e;
        Vec3d p2 = this.f;
        if (this.l > 0.0 || this.m > 0.0 || this.n > 0.0) {
            p1 = this.e.func_72441_c(-this.l, -this.m, -this.n);
            p2 = this.f.func_72441_c(this.l, this.m, this.n);
        }
        if (this.o > 0.0 || this.p > 0.0 || this.q > 0.0) {
            p1 = this.e.func_72441_c(this.o, this.p, this.q);
            p2 = this.f.func_72441_c(-this.o, -this.p, -this.q);
        }
        final double x1 = p1.field_72450_a - viewPos.field_72450_a;
        final double y1 = p1.field_72448_b - viewPos.field_72448_b;
        final double z1 = p1.field_72449_c - viewPos.field_72449_c;
        final double x2 = p2.field_72450_a - viewPos.field_72450_a;
        final double y2 = p2.field_72448_b - viewPos.field_72448_b;
        final double z2 = p2.field_72449_c - viewPos.field_72449_c;
        br.a((br<Object>)this);
        this.t = bF.Hidden;
        this.a(x1, y1, z1, x2, y2, z2);
        this.d(x1, y1, z1, x2, y2, z2);
        this.h(x1, y1, z1, x2, y2, z2);
        this.t = bF.Normal;
        this.a(x1, y1, z1, x2, y2, z2);
        this.d(x1, y1, z1, x2, y2, z2);
        this.h(x1, y1, z1, x2, y2, z2);
        br.b((br<Object>)this);
    }
    
    private void a(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        if (this.i) {
            this.b(x1, y1, z1, x2, y2, z2);
        }
        else {
            this.c(x1, y1, z1, x2, y2, z2);
        }
    }
    
    private void b(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        if (this.g == null || this.g.size() == 0) {
            return;
        }
        final Map.Entry<EnumFacing, bs> faceEntry = this.g.entrySet().iterator().next();
        final bs faceColor = faceEntry.getValue();
        if (faceColor == null || (this.t == bF.Hidden && !br.a((br<Object>)this, faceColor)) || (this.t == bF.Normal && !br.b((br<Object>)this, faceColor))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
        tessellator.func_78381_a();
    }
    
    private void c(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        for (final Map.Entry<EnumFacing, bs> faceEntry : this.g.entrySet()) {
            final EnumFacing face = faceEntry.getKey();
            final bs faceColor = faceEntry.getValue();
            if (faceColor != null && (this.t != bF.Hidden || br.a((br<Object>)this, faceColor))) {
                if (this.t == bF.Normal && !br.b((br<Object>)this, faceColor)) {
                    continue;
                }
                if (face.equals((Object)EnumFacing.DOWN)) {
                    vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
                    vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
                    tessellator.func_78381_a();
                }
                else if (face.equals((Object)EnumFacing.UP)) {
                    vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
                    vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                    tessellator.func_78381_a();
                }
                else if (face.equals((Object)EnumFacing.NORTH)) {
                    vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
                    vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
                    tessellator.func_78381_a();
                }
                else if (face.equals((Object)EnumFacing.SOUTH)) {
                    vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
                    vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                    tessellator.func_78381_a();
                }
                else if (face.equals((Object)EnumFacing.WEST)) {
                    vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
                    vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
                    tessellator.func_78381_a();
                }
                else {
                    if (!face.equals((Object)EnumFacing.EAST)) {
                        continue;
                    }
                    vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181705_e);
                    vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
                    tessellator.func_78381_a();
                }
            }
        }
    }
    
    private void d(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        if (this.i()) {
            this.e(x1, y1, z1, x2, y2, z2);
        }
    }
    
    private void e(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        if (this.i) {
            this.f(x1, y1, z1, x2, y2, z2);
        }
        else {
            this.g(x1, y1, z1, x2, y2, z2);
        }
    }
    
    private void f(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        if (this.h == null || this.h.size() == 0) {
            return;
        }
        final Map.Entry<EnumFacing, bs> edgeEntry = this.h.entrySet().iterator().next();
        final bs gridColor = edgeEntry.getValue();
        if (gridColor == null || (this.t == bF.Hidden && !br.a((br<Object>)this, gridColor)) || (this.t == bF.Normal && !br.b((br<Object>)this, gridColor))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        final float r = (this.t == bF.Hidden) ? gridColor.c().c() : gridColor.b().c();
        final float g = (this.t == bF.Hidden) ? gridColor.c().d() : gridColor.b().d();
        final float b = (this.t == bF.Hidden) ? gridColor.c().e() : gridColor.b().e();
        final float a = (this.t == bF.Hidden) ? gridColor.c().f() : gridColor.b().f();
        for (double x3 = x1; x3 <= x2; x3 += this.s) {
            vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x3, y2, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x3, y2, z2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x3, y1, z2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, a).func_181675_d();
        }
        for (double y3 = y1; y3 <= y2; y3 += this.s) {
            vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x2, y3, z1).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, a).func_181675_d();
        }
        for (double z3 = z1; z3 <= z2; z3 += this.s) {
            vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x2, y1, z3).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x2, y2, z3).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y2, z3).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, a).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void g(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        for (final Map.Entry<EnumFacing, bs> faceEntry : this.g.entrySet()) {
            final EnumFacing face = faceEntry.getKey();
            final bs gridColor = faceEntry.getValue();
            if (gridColor != null && (this.t != bF.Hidden || br.a((br<Object>)this, gridColor))) {
                if (this.t == bF.Normal && !br.b((br<Object>)this, gridColor)) {
                    continue;
                }
                final float r = (this.t == bF.Hidden) ? gridColor.c().c() : gridColor.b().c();
                final float g = (this.t == bF.Hidden) ? gridColor.c().d() : gridColor.b().d();
                final float b = (this.t == bF.Hidden) ? gridColor.c().e() : gridColor.b().e();
                final float a = (this.t == bF.Hidden) ? gridColor.c().f() : gridColor.b().f();
                if (face.equals((Object)EnumFacing.DOWN)) {
                    for (double x3 = x1; x3 <= x2; x3 += this.s) {
                        vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y1, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y1, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                    for (double z3 = z1; z3 <= z2; z3 += this.s) {
                        vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y1, z3).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y1, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                }
                else if (face.equals((Object)EnumFacing.UP)) {
                    for (double x3 = x1; x3 <= x2; x3 += this.s) {
                        vertexbuffer.func_181662_b(x3, y2, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y2, z1).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y2, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y2, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                    for (double z3 = z1; z3 <= z2; z3 += this.s) {
                        vertexbuffer.func_181662_b(x1, y2, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y2, z3).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y2, z3).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y2, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                }
                else if (face.equals((Object)EnumFacing.NORTH)) {
                    for (double x3 = x1; x3 <= x2; x3 += this.s) {
                        vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y1, z1).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y2, z1).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y2, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                    for (double y3 = y1; y3 <= y2; y3 += this.s) {
                        vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y3, z1).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y3, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                }
                else if (face.equals((Object)EnumFacing.SOUTH)) {
                    for (double x3 = x1; x3 <= x2; x3 += this.s) {
                        vertexbuffer.func_181662_b(x3, y1, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y1, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y2, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x3, y2, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                    for (double y3 = y1; y3 <= y2; y3 += this.s) {
                        vertexbuffer.func_181662_b(x1, y3, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                }
                else if (face.equals((Object)EnumFacing.WEST)) {
                    for (double z3 = z1; z3 <= z2; z3 += this.s) {
                        vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y1, z3).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y2, z3).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y2, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                    for (double y3 = y1; y3 <= y2; y3 += this.s) {
                        vertexbuffer.func_181662_b(x1, y3, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x1, y3, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                }
                else {
                    if (!face.equals((Object)EnumFacing.EAST)) {
                        continue;
                    }
                    for (double z3 = z1; z3 <= z2; z3 += this.s) {
                        vertexbuffer.func_181662_b(x2, y1, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y1, z3).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y2, z3).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y2, z3).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                    for (double y3 = y1; y3 <= y2; y3 += this.s) {
                        vertexbuffer.func_181662_b(x2, y3, z1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, a).func_181675_d();
                        vertexbuffer.func_181662_b(x2, y3, z2).func_181666_a(r, g, b, 0.0f).func_181675_d();
                    }
                }
            }
        }
        tessellator.func_78381_a();
    }
    
    private void h(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        this.i(x1, y1, z1, x2, y2, z2);
    }
    
    private void i(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        if (this.k) {
            this.j(x1, y1, z1, x2, y2, z2);
        }
        else {
            this.k(x1, y1, z1, x2, y2, z2);
        }
    }
    
    private void j(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        if (this.j == null || this.j.size() == 0) {
            return;
        }
        final Map.Entry<bE, bs> edgeEntry = this.j.entrySet().iterator().next();
        final bs edgeColor = edgeEntry.getValue();
        if (edgeColor == null || (this.t == bF.Hidden && !br.a((br<Object>)this, edgeColor)) || (this.t == bF.Normal && !br.b((br<Object>)this, edgeColor))) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(1, DefaultVertexFormats.field_181705_e);
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
        vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
        vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
        tessellator.func_78381_a();
    }
    
    private void k(final double x1, final double y1, final double z1, final double x2, final double y2, final double z2) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        for (final Map.Entry<bE, bs> edgeEntry : this.j.entrySet()) {
            final bE edge = edgeEntry.getKey();
            final bs edgeColor = edgeEntry.getValue();
            if (edgeColor != null && (this.t != bF.Hidden || br.a((br<Object>)this, edgeColor))) {
                if (this.t == bF.Normal && !br.b((br<Object>)this, edgeColor)) {
                    continue;
                }
                vertexbuffer.func_181668_a(1, DefaultVertexFormats.field_181705_e);
                if (edge.equals(bE.DOWN_NORTH) || edge.equals(bE.NORTH_DOWN)) {
                    vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
                }
                else if (edge.equals(bE.DOWN_SOUTH) || edge.equals(bE.SOUTH_DOWN)) {
                    vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
                }
                else if (edge.equals(bE.DOWN_WEST) || edge.equals(bE.WEST_DOWN)) {
                    vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
                }
                else if (edge.equals(bE.DOWN_EAST) || edge.equals(bE.EAST_DOWN)) {
                    vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
                }
                else if (edge.equals(bE.UP_NORTH) || edge.equals(bE.NORTH_UP)) {
                    vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
                }
                else if (edge.equals(bE.UP_SOUTH) || edge.equals(bE.SOUTH_UP)) {
                    vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                }
                else if (edge.equals(bE.UP_WEST) || edge.equals(bE.WEST_UP)) {
                    vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
                }
                else if (edge.equals(bE.UP_EAST) || edge.equals(bE.EAST_UP)) {
                    vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                }
                else if (edge.equals(bE.NORTH_WEST) || edge.equals(bE.WEST_NORTH)) {
                    vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y2, z1).func_181675_d();
                }
                else if (edge.equals(bE.NORTH_EAST) || edge.equals(bE.EAST_NORTH)) {
                    vertexbuffer.func_181662_b(x2, y1, z1).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z1).func_181675_d();
                }
                else if (edge.equals(bE.SOUTH_WEST) || edge.equals(bE.WEST_SOUTH)) {
                    vertexbuffer.func_181662_b(x1, y1, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x1, y2, z2).func_181675_d();
                }
                else if (edge.equals(bE.SOUTH_EAST) || edge.equals(bE.EAST_SOUTH)) {
                    vertexbuffer.func_181662_b(x2, y1, z2).func_181675_d();
                    vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
                }
                tessellator.func_78381_a();
            }
        }
    }
    
    public static void a(final by box3d, final bI viewPos) {
        box3d.a(viewPos);
    }
}
