// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.Iterator;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;

public class bV extends br<bV>
{
    private BlockPos e;
    private double f;
    private double g;
    private int h;
    private int i;
    private BlockPos j;
    private BlockPos k;
    private int l;
    private bU m;
    private bU n;
    private bU o;
    private bU p;
    private bU q;
    private bX r;
    private bW s;
    private bT t;
    private List<BlockPos> u;
    
    public bV() {
        this.e = null;
        this.f = 0.0;
        this.g = 0.0;
        this.h = 0;
        this.i = 0;
        this.m = new bU();
        this.n = new bU();
        this.o = new bU();
        this.p = new bU();
        this.q = new bU();
        this.r = new bX();
        this.s = new bW();
        this.t = new bT();
        this.u = Collections.synchronizedList(new ArrayList<BlockPos>());
    }
    
    public bV(final BlockPos center, final double radiusX, final double radiusZ, final int min, final int max) {
        this.e = null;
        this.f = 0.0;
        this.g = 0.0;
        this.h = 0;
        this.i = 0;
        this.m = new bU();
        this.n = new bU();
        this.o = new bU();
        this.p = new bU();
        this.q = new bU();
        this.r = new bX();
        this.s = new bW();
        this.t = new bT();
        this.u = Collections.synchronizedList(new ArrayList<BlockPos>());
        this.a(center, radiusX, radiusZ, min, max);
    }
    
    public bV a(final BlockPos center, final double radiusX, final double radiusZ, final int min, final int max) {
        this.e = center;
        this.f = radiusX;
        this.g = radiusZ;
        this.h = min;
        this.i = max;
        this.l();
        return this;
    }
    
    public bV a(final BlockPos center) {
        this.e = center;
        this.l();
        return this;
    }
    
    public bV a(final double radiusX, final double radiusZ) {
        this.f = radiusX;
        this.g = radiusZ;
        this.l();
        return this;
    }
    
    public bV a(final int min, final int max) {
        this.h = min;
        this.i = max;
        this.l();
        return this;
    }
    
    private void l() {
        if (this.e == null) {
            return;
        }
        this.j = new BlockPos(this.e.func_177958_n(), this.h, this.e.func_177952_p());
        this.k = new BlockPos(this.e.func_177958_n(), this.i, this.e.func_177952_p());
        this.l = this.i - this.h;
        this.m.b(this.e);
        this.n.b(this.j);
        this.o.b(this.k);
        this.p.b((this.f > 0.0) ? this.e.func_177965_g((int)this.f) : this.e.func_177985_f((int)(-this.f)));
        this.q.b((this.g > 0.0) ? this.e.func_177970_e((int)this.g) : this.e.func_177964_d((int)(-this.g)));
        synchronized (this.u) {
            this.u.clear();
            if (this.l > 2) {
                this.b(this.k.func_177956_o());
                this.b(this.j.func_177956_o());
                for (int y = this.j.func_177956_o() + 1; y <= this.k.func_177956_o() - 1; ++y) {
                    this.b(y);
                }
            }
            else {
                this.b(this.e.func_177956_o());
            }
        }
    }
    
    private void a(final int yCoord) {
        final double radX = Math.abs(this.f);
        final double radZ = Math.abs(this.g);
        this.a(this.e, radX, radZ, yCoord, true);
    }
    
    private void b(final int yCoord) {
        final double radX = Math.abs(this.f);
        final double radZ = Math.abs(this.g);
        this.a(this.e, radX, radZ, yCoord, false);
    }
    
    private void a(final BlockPos pos, double radiusX, double radiusZ, final int height, final boolean filled) {
        radiusX += 0.5;
        radiusZ += 0.5;
        final double invRadiusX = 1.0 / radiusX;
        final double invRadiusZ = 1.0 / radiusZ;
        final int ceilRadiusX = (int)Math.ceil(radiusX);
        final int ceilRadiusZ = (int)Math.ceil(radiusZ);
        double nextXn = 0.0;
    Label_0270:
        for (int x = 0; x <= ceilRadiusX; ++x) {
            final double xn = nextXn;
            nextXn = (x + 1) * invRadiusX;
            double nextZn = 0.0;
            int z = 0;
            while (z <= ceilRadiusZ) {
                final double zn = nextZn;
                nextZn = (z + 1) * invRadiusZ;
                final double distanceSq = bG.b(xn, zn);
                if (distanceSq > 1.0) {
                    if (z == 0) {
                        break Label_0270;
                    }
                    break;
                }
                else {
                    if (filled || bG.b(nextXn, zn) > 1.0 || bG.b(xn, nextZn) > 1.0) {
                        this.u.add(pos.func_177982_a(x, -pos.func_177956_o() + height, z));
                        this.u.add(pos.func_177982_a(-x, -pos.func_177956_o() + height, z));
                        this.u.add(pos.func_177982_a(x, -pos.func_177956_o() + height, -z));
                        this.u.add(pos.func_177982_a(-x, -pos.func_177956_o() + height, -z));
                    }
                    ++z;
                }
            }
        }
    }
    
    public bU d() {
        return this.m;
    }
    
    public bU e() {
        return this.n;
    }
    
    public bU f() {
        return this.o;
    }
    
    public bU g() {
        return this.p;
    }
    
    public bU h() {
        return this.q;
    }
    
    public bX i() {
        return this.r;
    }
    
    public bW j() {
        return this.s;
    }
    
    public bT k() {
        return this.t;
    }
    
    public void a(final bI viewPos) {
        synchronized (this.u) {
            for (final BlockPos blockPos : this.u) {
                if (this.l > 2) {
                    if (blockPos.func_177956_o() == this.k.func_177956_o()) {
                        this.r.b(blockPos).a(viewPos);
                    }
                    else if (blockPos.func_177956_o() == this.j.func_177956_o()) {
                        this.t.b(blockPos).a(viewPos);
                    }
                    else {
                        this.s.b(blockPos).a(viewPos);
                    }
                }
                else {
                    this.s.b(blockPos).a(viewPos);
                }
            }
        }
        if (this.e != null) {
            this.m.a(viewPos);
        }
        if (this.e != null && this.f != 0.0) {
            this.n.a(viewPos);
        }
        if (this.e != null && this.g != 0.0) {
            this.o.a(viewPos);
        }
        if (this.e != null && this.f != 0.0) {
            this.p.a(viewPos);
        }
        if (this.e != null && this.g != 0.0) {
            this.q.a(viewPos);
        }
    }
}
