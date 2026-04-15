// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.block;

import net.minecraft.util.math.AxisAlignedBB;

public class Cuboid
{
    public final double minX;
    public final double minY;
    public final double minZ;
    public final double maxX;
    public final double maxY;
    public final double maxZ;
    public final int identifier;
    public final boolean collidable;
    
    public Cuboid(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ, final int identifier) {
        this(minX, minY, minZ, maxX, maxY, maxZ, identifier, true);
    }
    
    public Cuboid(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        this(minX, minY, minZ, maxX, maxY, maxZ, -1, true);
    }
    
    public Cuboid(final Cuboid box) {
        this(box.minX, box.minY, box.minZ, box.maxX, box.maxY, box.maxZ, box.identifier, box.collidable);
    }
    
    public Cuboid(final AxisAlignedBB bb) {
        this(bb.field_72340_a, bb.field_72338_b, bb.field_72339_c, bb.field_72336_d, bb.field_72337_e, bb.field_72334_f, -1, true);
    }
    
    public Cuboid(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ, final int identifier, final boolean collidable) {
        this.minX = minX;
        this.minY = minY;
        this.minZ = minZ;
        this.maxX = maxX;
        this.maxY = maxY;
        this.maxZ = maxZ;
        this.identifier = identifier;
        this.collidable = collidable;
    }
    
    public AxisAlignedBB aabb() {
        return new AxisAlignedBB(this.minX, this.minY, this.minZ, this.maxX, this.maxY, this.maxZ);
    }
}
