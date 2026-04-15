// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;

public class bZ extends br<bZ>
{
    private BlockPos e;
    private Vec3d f;
    private bY g;
    private bY h;
    private bY i;
    private bY j;
    private ca k;
    private List<BlockPos> l;
    
    public bZ() {
        this.g = new bY();
        this.h = new bY();
        this.i = new bY();
        this.j = new bY();
        this.k = new ca();
        this.l = Collections.synchronizedList(new ArrayList<BlockPos>());
    }
    
    public bZ(final BlockPos center, final Vec3d radius) {
        this.g = new bY();
        this.h = new bY();
        this.i = new bY();
        this.j = new bY();
        this.k = new ca();
        this.l = Collections.synchronizedList(new ArrayList<BlockPos>());
        this.a(center, radius);
    }
    
    public bZ a(final BlockPos center, final Vec3d radius) {
        this.e = center;
        this.f = radius;
        this.i();
        return this;
    }
    
    public bZ a(final BlockPos center) {
        this.e = center;
        this.i();
        return this;
    }
    
    public bZ a(final Vec3d radius) {
        this.f = radius;
        this.i();
        return this;
    }
    
    private void i() {
        this.g.b(this.e);
        if (this.e == null) {
            return;
        }
        if (this.f == null) {
            return;
        }
        this.h.b((this.f.field_72450_a > 0.0) ? this.e.func_177965_g((int)this.f.field_72450_a) : this.e.func_177985_f((int)(-this.f.field_72450_a)));
        this.i.b((this.f.field_72448_b > 0.0) ? this.e.func_177981_b((int)this.f.field_72448_b) : this.e.func_177979_c((int)(-this.f.field_72448_b)));
        this.j.b((this.f.field_72449_c > 0.0) ? this.e.func_177970_e((int)this.f.field_72449_c) : this.e.func_177964_d((int)(-this.f.field_72449_c)));
        synchronized (this.l) {
            this.l.clear();
            this.k();
        }
    }
    
    private void j() {
        final double radX = Math.abs(this.f.field_72450_a);
        final double radY = Math.abs(this.f.field_72448_b);
        final double radZ = Math.abs(this.f.field_72449_c);
        this.a(this.e, radX, radY, radZ, true);
    }
    
    private void k() {
        final double radX = Math.abs(this.f.field_72450_a);
        final double radY = Math.abs(this.f.field_72448_b);
        final double radZ = Math.abs(this.f.field_72449_c);
        this.a(this.e, radX, radY, radZ, false);
    }
    
    private void a(final BlockPos pos, double radiusX, double radiusY, double radiusZ, final boolean filled) {
        radiusX += 0.5;
        radiusY += 0.5;
        radiusZ += 0.5;
        final double invRadiusX = 1.0 / radiusX;
        final double invRadiusY = 1.0 / radiusY;
        final double invRadiusZ = 1.0 / radiusZ;
        final int ceilRadiusX = (int)Math.ceil(radiusX);
        final int ceilRadiusY = (int)Math.ceil(radiusY);
        final int ceilRadiusZ = (int)Math.ceil(radiusZ);
        double nextXn = 0.0;
        double xn;
        double nextYn;
        double yn;
        double nextZn;
        int z;
        double zn;
        double distanceSq;
        Label_0414:Label_0408:
        for (int x = 0; x <= ceilRadiusX; ++x) {
            xn = nextXn;
            nextXn = (x + 1) * invRadiusX;
            nextYn = 0.0;
            for (int y = 0; y <= ceilRadiusY; ++y) {
                yn = nextYn;
                nextYn = (y + 1) * invRadiusY;
                nextZn = 0.0;
                z = 0;
                while (z <= ceilRadiusZ) {
                    zn = nextZn;
                    nextZn = (z + 1) * invRadiusZ;
                    distanceSq = bG.b(xn, yn, zn);
                    if (distanceSq > 1.0) {
                        if (z != 0) {
                            break;
                        }
                        if (y == 0) {
                            break Label_0414;
                        }
                        continue Label_0408;
                    }
                    else {
                        if (filled || bG.b(nextXn, yn, zn) > 1.0 || bG.b(xn, nextYn, zn) > 1.0 || bG.b(xn, yn, nextZn) > 1.0) {
                            this.l.add(pos.func_177982_a(x, y, z));
                            this.l.add(pos.func_177982_a(-x, y, z));
                            this.l.add(pos.func_177982_a(x, -y, z));
                            this.l.add(pos.func_177982_a(x, y, -z));
                            this.l.add(pos.func_177982_a(-x, -y, z));
                            this.l.add(pos.func_177982_a(x, -y, -z));
                            this.l.add(pos.func_177982_a(-x, y, -z));
                            this.l.add(pos.func_177982_a(-x, -y, -z));
                        }
                        ++z;
                    }
                }
            }
        }
    }
    
    public bY d() {
        return this.g;
    }
    
    public bY e() {
        return this.h;
    }
    
    public bY f() {
        return this.i;
    }
    
    public bY g() {
        return this.j;
    }
    
    public ca h() {
        return this.k;
    }
    
    public void a(final bI viewPos) {
        synchronized (this.l) {
            for (final BlockPos blockPos : this.l) {
                this.k.b(blockPos).a(viewPos);
            }
        }
        if (this.e != null) {
            this.g.a(viewPos);
        }
        if (this.e != null) {
            this.h.a(viewPos);
        }
        if (this.e != null) {
            this.i.a(viewPos);
        }
        if (this.e != null) {
            this.j.a(viewPos);
        }
    }
}
