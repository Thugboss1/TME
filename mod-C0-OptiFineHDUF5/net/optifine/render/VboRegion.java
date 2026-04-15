// 
// Decompiled by Procyon v0.6.0
// 

package net.optifine.render;

import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import net.optifine.util.LinkedList;

public class VboRegion
{
    private amm layer;
    private int glBufferId;
    private int capacity;
    private int positionTop;
    private int sizeUsed;
    private LinkedList<VboRange> rangeList;
    private VboRange compactRangeLast;
    private IntBuffer bufferIndexVertex;
    private IntBuffer bufferCountVertex;
    private int drawMode;
    private final int vertexBytes;
    
    public VboRegion(final amm layer) {
        this.layer = null;
        this.glBufferId = cii.e();
        this.capacity = 4096;
        this.positionTop = 0;
        this.rangeList = new LinkedList<VboRange>();
        this.compactRangeLast = null;
        this.bufferIndexVertex = Config.createDirectIntBuffer(this.capacity);
        this.bufferCountVertex = Config.createDirectIntBuffer(this.capacity);
        this.drawMode = 7;
        this.vertexBytes = cdy.a.g();
        this.layer = layer;
        this.bindBuffer();
        final long capacityBytes = this.toBytes(this.capacity);
        cii.glBufferData(cii.R, capacityBytes, cii.S);
        this.unbindBuffer();
    }
    
    public void bufferData(final ByteBuffer data, final VboRange range) {
        final int posOld = range.getPosition();
        final int sizeOld = range.getSize();
        final int sizeNew = this.toVertex(data.limit());
        if (sizeNew <= 0) {
            if (posOld >= 0) {
                range.setPosition(-1);
                range.setSize(0);
                this.rangeList.remove(range.getNode());
                this.sizeUsed -= sizeOld;
            }
            return;
        }
        if (sizeNew > sizeOld) {
            range.setPosition(this.positionTop);
            range.setSize(sizeNew);
            this.positionTop += sizeNew;
            if (posOld >= 0) {
                this.rangeList.remove(range.getNode());
            }
            this.rangeList.addLast(range.getNode());
        }
        range.setSize(sizeNew);
        this.sizeUsed += sizeNew - sizeOld;
        this.checkVboSize(range.getPositionNext());
        final long positionBytes = this.toBytes(range.getPosition());
        this.bindBuffer();
        cii.glBufferSubData(cii.R, positionBytes, data);
        this.unbindBuffer();
        if (this.positionTop > this.sizeUsed * 11 / 10) {
            this.compactRanges(1);
        }
    }
    
    private void compactRanges(final int countMax) {
        if (this.rangeList.isEmpty()) {
            return;
        }
        VboRange range = this.compactRangeLast;
        if (range == null || !this.rangeList.contains(range.getNode())) {
            range = this.rangeList.getFirst().getItem();
        }
        int posCompact = range.getPosition();
        final VboRange rangePrev = range.getPrev();
        if (rangePrev == null) {
            posCompact = 0;
        }
        else {
            posCompact = rangePrev.getPositionNext();
        }
        int count = 0;
        while (range != null && count < countMax) {
            ++count;
            if (range.getPosition() == posCompact) {
                posCompact += range.getSize();
                range = range.getNext();
            }
            else {
                final int sizeFree = range.getPosition() - posCompact;
                if (range.getSize() <= sizeFree) {
                    this.copyVboData(range.getPosition(), posCompact, range.getSize());
                    range.setPosition(posCompact);
                    posCompact += range.getSize();
                    range = range.getNext();
                }
                else {
                    this.checkVboSize(this.positionTop + range.getSize());
                    this.copyVboData(range.getPosition(), this.positionTop, range.getSize());
                    range.setPosition(this.positionTop);
                    this.positionTop += range.getSize();
                    final VboRange rangeNext = range.getNext();
                    this.rangeList.remove(range.getNode());
                    this.rangeList.addLast(range.getNode());
                    range = rangeNext;
                }
            }
        }
        if (range == null) {
            this.positionTop = this.rangeList.getLast().getItem().getPositionNext();
        }
        this.compactRangeLast = range;
    }
    
    private void checkRanges() {
        int count = 0;
        int size = 0;
        for (VboRange range = this.rangeList.getFirst().getItem(); range != null; range = range.getNext()) {
            ++count;
            size += range.getSize();
            if (range.getPosition() < 0 || range.getSize() <= 0 || range.getPositionNext() > this.positionTop) {
                throw new RuntimeException("Invalid range: " + range);
            }
            final VboRange rangePrev = range.getPrev();
            if (rangePrev != null && range.getPosition() < rangePrev.getPositionNext()) {
                throw new RuntimeException("Invalid range: " + range);
            }
            final VboRange rangeNext = range.getNext();
            if (rangeNext != null && range.getPositionNext() > rangeNext.getPosition()) {
                throw new RuntimeException("Invalid range: " + range);
            }
        }
        if (count != this.rangeList.getSize()) {
            throw new RuntimeException("Invalid count: " + count + " <> " + this.rangeList.getSize());
        }
        if (size != this.sizeUsed) {
            throw new RuntimeException("Invalid size: " + size + " <> " + this.sizeUsed);
        }
    }
    
    private void checkVboSize(final int sizeMin) {
        if (this.capacity < sizeMin) {
            this.expandVbo(sizeMin);
        }
    }
    
    private void copyVboData(final int posFrom, final int posTo, final int size) {
        final long posFromBytes = this.toBytes(posFrom);
        final long posToBytes = this.toBytes(posTo);
        final long sizeBytes = this.toBytes(size);
        cii.g(cii.GL_COPY_READ_BUFFER, this.glBufferId);
        cii.g(cii.GL_COPY_WRITE_BUFFER, this.glBufferId);
        cii.glCopyBufferSubData(cii.GL_COPY_READ_BUFFER, cii.GL_COPY_WRITE_BUFFER, posFromBytes, posToBytes, sizeBytes);
        Config.checkGlError("Copy VBO range");
        cii.g(cii.GL_COPY_READ_BUFFER, 0);
        cii.g(cii.GL_COPY_WRITE_BUFFER, 0);
    }
    
    private void expandVbo(final int sizeMin) {
        int capacityNew;
        for (capacityNew = this.capacity * 6 / 4; capacityNew < sizeMin; capacityNew = capacityNew * 6 / 4) {}
        final long capacityBytes = this.toBytes(this.capacity);
        final long capacityNewBytes = this.toBytes(capacityNew);
        final int glBufferIdNew = cii.e();
        cii.g(cii.R, glBufferIdNew);
        cii.glBufferData(cii.R, capacityNewBytes, cii.S);
        Config.checkGlError("Expand VBO");
        cii.g(cii.R, 0);
        cii.g(cii.GL_COPY_READ_BUFFER, this.glBufferId);
        cii.g(cii.GL_COPY_WRITE_BUFFER, glBufferIdNew);
        cii.glCopyBufferSubData(cii.GL_COPY_READ_BUFFER, cii.GL_COPY_WRITE_BUFFER, 0L, 0L, capacityBytes);
        Config.checkGlError("Copy VBO: " + capacityNewBytes);
        cii.g(cii.GL_COPY_READ_BUFFER, 0);
        cii.g(cii.GL_COPY_WRITE_BUFFER, 0);
        cii.g(this.glBufferId);
        this.bufferIndexVertex = Config.createDirectIntBuffer(capacityNew);
        this.bufferCountVertex = Config.createDirectIntBuffer(capacityNew);
        this.glBufferId = glBufferIdNew;
        this.capacity = capacityNew;
    }
    
    public void bindBuffer() {
        cii.g(cii.R, this.glBufferId);
    }
    
    public void drawArrays(final int drawMode, final VboRange range) {
        if (this.drawMode != drawMode) {
            if (this.bufferIndexVertex.position() > 0) {
                throw new IllegalArgumentException("Mixed region draw modes: " + this.drawMode + " != " + drawMode);
            }
            this.drawMode = drawMode;
        }
        this.bufferIndexVertex.put(range.getPosition());
        this.bufferCountVertex.put(range.getSize());
    }
    
    public void finishDraw(final bvf vboRenderList) {
        this.bindBuffer();
        vboRenderList.a();
        this.bufferIndexVertex.flip();
        this.bufferCountVertex.flip();
        bus.glMultiDrawArrays(this.drawMode, this.bufferIndexVertex, this.bufferCountVertex);
        this.bufferIndexVertex.limit(this.bufferIndexVertex.capacity());
        this.bufferCountVertex.limit(this.bufferCountVertex.capacity());
        if (this.positionTop > this.sizeUsed * 11 / 10) {
            this.compactRanges(1);
        }
    }
    
    public void unbindBuffer() {
        cii.g(cii.R, 0);
    }
    
    public void deleteGlBuffers() {
        if (this.glBufferId >= 0) {
            cii.g(this.glBufferId);
            this.glBufferId = -1;
        }
    }
    
    private long toBytes(final int vertex) {
        return vertex * (long)this.vertexBytes;
    }
    
    private int toVertex(final long bytes) {
        return (int)(bytes / this.vertexBytes);
    }
    
    public int getPositionTop() {
        return this.positionTop;
    }
}
