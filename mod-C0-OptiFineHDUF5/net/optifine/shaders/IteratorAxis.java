// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.shaders;

import java.util.NoSuchElementException;
import net.optifine.BlockPosM;
import java.util.Iterator;

public class IteratorAxis implements Iterator<et>
{
    private double yDelta;
    private double zDelta;
    private int xStart;
    private int xEnd;
    private double yStart;
    private double yEnd;
    private double zStart;
    private double zEnd;
    private int xNext;
    private double yNext;
    private double zNext;
    private BlockPosM pos;
    private boolean hasNext;
    
    public IteratorAxis(final et posStart, final et posEnd, final double yDelta, final double zDelta) {
        this.pos = new BlockPosM(0, 0, 0);
        this.hasNext = false;
        this.yDelta = yDelta;
        this.zDelta = zDelta;
        this.xStart = posStart.p();
        this.xEnd = posEnd.p();
        this.yStart = posStart.q();
        this.yEnd = posEnd.q() - 0.5;
        this.zStart = posStart.r();
        this.zEnd = posEnd.r() - 0.5;
        this.xNext = this.xStart;
        this.yNext = this.yStart;
        this.zNext = this.zStart;
        this.hasNext = (this.xNext < this.xEnd && this.yNext < this.yEnd && this.zNext < this.zEnd);
    }
    
    @Override
    public boolean hasNext() {
        return this.hasNext;
    }
    
    @Override
    public et next() {
        if (!this.hasNext) {
            throw new NoSuchElementException();
        }
        this.pos.setXyz(this.xNext, this.yNext, this.zNext);
        this.nextPos();
        this.hasNext = (this.xNext < this.xEnd && this.yNext < this.yEnd && this.zNext < this.zEnd);
        return this.pos;
    }
    
    private void nextPos() {
        ++this.zNext;
        if (this.zNext < this.zEnd) {
            return;
        }
        this.zNext = this.zStart;
        ++this.yNext;
        if (this.yNext < this.yEnd) {
            return;
        }
        this.yNext = this.yStart;
        this.yStart += this.yDelta;
        this.yEnd += this.yDelta;
        this.yNext = this.yStart;
        this.zStart += this.zDelta;
        this.zEnd += this.zDelta;
        this.zNext = this.zStart;
        ++this.xNext;
        if (this.xNext < this.xEnd) {
            return;
        }
    }
    
    @Override
    public void remove() {
        throw new RuntimeException("Not implemented");
    }
    
    public static void main(final String[] args) throws Exception {
        final et posStart = new et(-2, 10, 20);
        final et posEnd = new et(2, 12, 22);
        final double yDelta = -0.5;
        final double zDelta = 0.5;
        final IteratorAxis it = new IteratorAxis(posStart, posEnd, yDelta, zDelta);
        System.out.println("Start: " + posStart + ", end: " + posEnd + ", yDelta: " + yDelta + ", zDelta: " + zDelta);
        while (it.hasNext()) {
            final et blockPos = it.next();
            System.out.println("" + blockPos);
        }
    }
}
