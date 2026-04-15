// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import java.util.NoSuchElementException;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import java.util.Iterator;

public class bC implements Iterator<BlockPos>
{
    private final int a;
    private static final int b = 16777216;
    private boolean c;
    private BlockPos[] d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private EnumFacing l;
    private EnumFacing m;
    private EnumFacing n;
    
    public bC(final Vec3d start, final Vec3d direction, final double yOffset, final int maxDistance) {
        this.c = false;
        this.d = new BlockPos[3];
        this.e = 0;
        this.f = 0;
        this.a = maxDistance;
        final Vec3d startClone = new Vec3d(start.field_72450_a, start.field_72448_b + yOffset, start.field_72449_c);
        this.f = 0;
        double mainDirection = 0.0;
        double secondDirection = 0.0;
        double thirdDirection = 0.0;
        double mainPosition = 0.0;
        double secondPosition = 0.0;
        double thirdPosition = 0.0;
        final BlockPos startBlock = new BlockPos(startClone);
        if (this.d(direction) > mainDirection) {
            this.l = this.a(direction);
            mainDirection = this.d(direction);
            mainPosition = this.a(direction, startClone, startBlock);
            this.m = this.b(direction);
            secondDirection = this.e(direction);
            secondPosition = this.b(direction, startClone, startBlock);
            this.n = this.c(direction);
            thirdDirection = this.f(direction);
            thirdPosition = this.c(direction, startClone, startBlock);
        }
        if (this.e(direction) > mainDirection) {
            this.l = this.b(direction);
            mainDirection = this.e(direction);
            mainPosition = this.b(direction, startClone, startBlock);
            this.m = this.c(direction);
            secondDirection = this.f(direction);
            secondPosition = this.c(direction, startClone, startBlock);
            this.n = this.a(direction);
            thirdDirection = this.d(direction);
            thirdPosition = this.a(direction, startClone, startBlock);
        }
        if (this.f(direction) > mainDirection) {
            this.l = this.c(direction);
            mainDirection = this.f(direction);
            mainPosition = this.c(direction, startClone, startBlock);
            this.m = this.a(direction);
            secondDirection = this.d(direction);
            secondPosition = this.a(direction, startClone, startBlock);
            this.n = this.b(direction);
            thirdDirection = this.e(direction);
            thirdPosition = this.b(direction, startClone, startBlock);
        }
        final double d = mainPosition / mainDirection;
        final double secondd = secondPosition - secondDirection * d;
        final double thirdd = thirdPosition - thirdDirection * d;
        this.h = (int)Math.floor(secondd * 1.6777216E7);
        this.j = (int)Math.round(secondDirection / mainDirection * 1.6777216E7);
        this.i = (int)Math.floor(thirdd * 1.6777216E7);
        this.k = (int)Math.round(thirdDirection / mainDirection * 1.6777216E7);
        if (this.h + this.j <= 0) {
            this.h = -this.j + 1;
        }
        if (this.i + this.k <= 0) {
            this.i = -this.k + 1;
        }
        BlockPos lastBlock = startBlock.func_177972_a(this.l.func_176734_d());
        if (this.h < 0) {
            this.h += 16777216;
            lastBlock = lastBlock.func_177972_a(this.m.func_176734_d());
        }
        if (this.i < 0) {
            this.i += 16777216;
            lastBlock = lastBlock.func_177972_a(this.n.func_176734_d());
        }
        this.h -= 16777216;
        this.i -= 16777216;
        this.d[0] = lastBlock;
        this.e = -1;
        this.b();
        boolean startBlockFound = false;
        for (int cnt = this.e; cnt >= 0; --cnt) {
            if (this.a(this.d[cnt], startBlock)) {
                this.e = cnt;
                startBlockFound = true;
                break;
            }
        }
        if (!startBlockFound) {
            throw new IllegalStateException("Start block missed in BlockPosIterator");
        }
        this.g = (int)Math.round(maxDistance / (Math.sqrt(mainDirection * mainDirection + secondDirection * secondDirection + thirdDirection * thirdDirection) / mainDirection));
    }
    
    public bC(final Vec3d start, final Vec3d end) {
        this(start, end.func_178788_d(start), 0.0, (int)start.func_72438_d(end));
    }
    
    public bC(final BlockPos start, final BlockPos end) {
        this(new Vec3d((Vec3i)start), new Vec3d((Vec3i)end));
    }
    
    private boolean a(final BlockPos a, final BlockPos b) {
        return a.func_177958_n() == b.func_177958_n() && a.func_177956_o() == b.func_177956_o() && a.func_177952_p() == b.func_177952_p();
    }
    
    private EnumFacing a(final Vec3d direction) {
        return (direction.field_72450_a > 0.0) ? EnumFacing.EAST : EnumFacing.WEST;
    }
    
    private EnumFacing b(final Vec3d direction) {
        return (direction.field_72448_b > 0.0) ? EnumFacing.UP : EnumFacing.DOWN;
    }
    
    private EnumFacing c(final Vec3d direction) {
        return (direction.field_72449_c > 0.0) ? EnumFacing.SOUTH : EnumFacing.NORTH;
    }
    
    private double d(final Vec3d direction) {
        return Math.abs(direction.field_72450_a);
    }
    
    private double e(final Vec3d direction) {
        return Math.abs(direction.field_72448_b);
    }
    
    private double f(final Vec3d direction) {
        return Math.abs(direction.field_72449_c);
    }
    
    private double a(final double direction, final double position, final int blockPosition) {
        return (direction > 0.0) ? (position - blockPosition) : (blockPosition + 1 - position);
    }
    
    private double a(final Vec3d direction, final Vec3d position, final BlockPos block) {
        return this.a(direction.field_72450_a, position.field_72450_a, block.func_177958_n());
    }
    
    private double b(final Vec3d direction, final Vec3d position, final BlockPos block) {
        return this.a(direction.field_72448_b, position.field_72448_b, block.func_177956_o());
    }
    
    private double c(final Vec3d direction, final Vec3d position, final BlockPos block) {
        return this.a(direction.field_72449_c, position.field_72449_c, block.func_177952_p());
    }
    
    @Override
    public boolean hasNext() {
        this.b();
        return this.e != -1;
    }
    
    public BlockPos a() {
        this.b();
        if (this.e <= -1) {
            throw new NoSuchElementException();
        }
        return this.d[this.e--];
    }
    
    @Override
    public void remove() {
        throw new UnsupportedOperationException("[BlockPosIterator] doesn't support block removal");
    }
    
    private void b() {
        if (this.e >= 0) {
            return;
        }
        if (this.a != 0 && this.f > this.g) {
            this.c = true;
            return;
        }
        if (this.c) {
            return;
        }
        ++this.f;
        this.h += this.j;
        this.i += this.k;
        if (this.h > 0 && this.i > 0) {
            this.d[2] = this.d[0].func_177972_a(this.l);
            if (this.j * (long)this.i < this.k * (long)this.h) {
                this.d[1] = this.d[2].func_177972_a(this.m);
                this.d[0] = this.d[1].func_177972_a(this.n);
            }
            else {
                this.d[1] = this.d[2].func_177972_a(this.n);
                this.d[0] = this.d[1].func_177972_a(this.m);
            }
            this.i -= 16777216;
            this.h -= 16777216;
            this.e = 2;
            return;
        }
        if (this.h > 0) {
            this.d[1] = this.d[0].func_177972_a(this.l);
            this.d[0] = this.d[1].func_177972_a(this.m);
            this.h -= 16777216;
            this.e = 1;
            return;
        }
        if (this.i > 0) {
            this.d[1] = this.d[0].func_177972_a(this.l);
            this.d[0] = this.d[1].func_177972_a(this.n);
            this.i -= 16777216;
            this.e = 1;
            return;
        }
        this.d[0] = this.d[0].func_177972_a(this.l);
        this.e = 0;
    }
}
