// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.utils.math;

import net.minecraft.util.math.AxisAlignedBB;
import java.util.function.Consumer;
import java.util.stream.Stream;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import com.zeitheron.hammercore.utils.AABBUtils;

public class VoxelShape implements AABBUtils.ILinable
{
    private final List<AABBUtils.Line> lines;
    
    public static VoxelShape start() {
        return new VoxelShape();
    }
    
    private VoxelShape(final List<AABBUtils.Line> lns) {
        (this.lines = new ArrayList<AABBUtils.Line>()).addAll(lns);
    }
    
    private VoxelShape(final Stream<AABBUtils.Line> lns) {
        this.lines = new ArrayList<AABBUtils.Line>();
        lns.forEach(this.lines::add);
    }
    
    private VoxelShape() {
        this.lines = new ArrayList<AABBUtils.Line>();
    }
    
    public VoxelShape add(final AABBUtils.Line line) {
        this.lines.add(line);
        return this;
    }
    
    public VoxelShape addAll(final AABBUtils.Line... lines) {
        for (final AABBUtils.Line ln : lines) {
            this.add(ln);
        }
        return this;
    }
    
    public VoxelShape add(final AxisAlignedBB aabb) {
        AABBUtils.Line.of(aabb).forEach(this.lines::add);
        return this;
    }
    
    public VoxelShape addAll(final AxisAlignedBB... aabbs) {
        for (final AxisAlignedBB aabb : aabbs) {
            this.add(aabb);
        }
        return this;
    }
    
    public VoxelShape add(final AABBUtils.ILinable linable) {
        this.lines.addAll(linable.asLines());
        return this;
    }
    
    public VoxelShape addAll(final AABBUtils.ILinable... linables) {
        for (final AABBUtils.ILinable lnb : linables) {
            this.add(lnb);
        }
        return this;
    }
    
    public VoxelShape grow(final double expand) {
        final List<AABBUtils.Line> nl = AABBUtils.Line.grow(this.lines, expand);
        this.lines.clear();
        this.lines.addAll(nl);
        return this;
    }
    
    @Override
    public List<AABBUtils.Line> asLines() {
        return AABBUtils.Line.dedupe(this.lines);
    }
    
    public VoxelShape offset(final double x, final double y, final double z) {
        return new VoxelShape(this.lines.stream().map(ln -> ln.offset(x, y, z)));
    }
}
