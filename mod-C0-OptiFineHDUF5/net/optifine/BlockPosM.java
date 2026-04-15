// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine;

import com.google.common.collect.AbstractIterator;
import java.util.Iterator;

public class BlockPosM extends et
{
    private int mx;
    private int my;
    private int mz;
    private int level;
    private BlockPosM[] facings;
    private boolean needsUpdate;
    
    public BlockPosM(final int x, final int y, final int z) {
        this(x, y, z, 0);
    }
    
    public BlockPosM(final double xIn, final double yIn, final double zIn) {
        this(rk.c(xIn), rk.c(yIn), rk.c(zIn));
    }
    
    public BlockPosM(final int x, final int y, final int z, final int level) {
        super(0, 0, 0);
        this.mx = x;
        this.my = y;
        this.mz = z;
        this.level = level;
    }
    
    public int p() {
        return this.mx;
    }
    
    public int q() {
        return this.my;
    }
    
    public int r() {
        return this.mz;
    }
    
    public void setXyz(final int x, final int y, final int z) {
        this.mx = x;
        this.my = y;
        this.mz = z;
        this.needsUpdate = true;
    }
    
    public void setXyz(final double xIn, final double yIn, final double zIn) {
        this.setXyz(rk.c(xIn), rk.c(yIn), rk.c(zIn));
    }
    
    public et a(final fa facing) {
        if (this.level <= 0) {
            return super.a(facing, 1).h();
        }
        if (this.facings == null) {
            this.facings = new BlockPosM[fa.n.length];
        }
        if (this.needsUpdate) {
            this.update();
        }
        final int index = facing.a();
        BlockPosM bpm = this.facings[index];
        if (bpm == null) {
            final int nx = this.mx + facing.g();
            final int ny = this.my + facing.h();
            final int nz = this.mz + facing.i();
            bpm = new BlockPosM(nx, ny, nz, this.level - 1);
            this.facings[index] = bpm;
        }
        return bpm;
    }
    
    public et a(final fa facing, final int n) {
        if (n == 1) {
            return this.a(facing);
        }
        return super.a(facing, n).h();
    }
    
    private void update() {
        for (int i = 0; i < 6; ++i) {
            final BlockPosM bpm = this.facings[i];
            if (bpm != null) {
                final fa facing = fa.n[i];
                final int nx = this.mx + facing.g();
                final int ny = this.my + facing.h();
                final int nz = this.mz + facing.i();
                bpm.setXyz(nx, ny, nz);
            }
        }
        this.needsUpdate = false;
    }
    
    public et h() {
        return new et(this.mx, this.my, this.mz);
    }
    
    public static Iterable getAllInBoxMutable(final et from, final et to) {
        final et posFrom = new et(Math.min(from.p(), to.p()), Math.min(from.q(), to.q()), Math.min(from.r(), to.r()));
        final et posTo = new et(Math.max(from.p(), to.p()), Math.max(from.q(), to.q()), Math.max(from.r(), to.r()));
        return new Iterable() {
            @Override
            public Iterator iterator() {
                return (Iterator)new AbstractIterator() {
                    private BlockPosM theBlockPosM = null;
                    
                    protected BlockPosM computeNext0() {
                        if (this.theBlockPosM == null) {
                            return this.theBlockPosM = new BlockPosM(posFrom.p(), posFrom.q(), posFrom.r(), 3);
                        }
                        if (this.theBlockPosM.equals((Object)posTo)) {
                            return (BlockPosM)this.endOfData();
                        }
                        int bx = this.theBlockPosM.p();
                        int by = this.theBlockPosM.q();
                        int bz = this.theBlockPosM.r();
                        if (bx < posTo.p()) {
                            ++bx;
                        }
                        else if (by < posTo.q()) {
                            bx = posFrom.p();
                            ++by;
                        }
                        else if (bz < posTo.r()) {
                            bx = posFrom.p();
                            by = posFrom.q();
                            ++bz;
                        }
                        this.theBlockPosM.setXyz(bx, by, bz);
                        return this.theBlockPosM;
                    }
                    
                    protected Object computeNext() {
                        return this.computeNext0();
                    }
                };
            }
        };
    }
}
