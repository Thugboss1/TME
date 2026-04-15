// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.lib.client;

import net.minecraft.util.math.AxisAlignedBB;
import com.feed_the_beast.ftblib.lib.math.MathUtils;
import net.minecraft.util.EnumFacing;
import java.util.Iterator;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.Tessellator;
import java.util.Collections;
import com.feed_the_beast.ftblib.lib.icon.Color4I;
import java.util.ArrayList;
import java.util.Collection;
import com.feed_the_beast.ftblib.lib.icon.MutableColor4I;
import java.util.List;
import net.minecraft.client.renderer.vertex.VertexFormat;

public class CachedVertexData
{
    private final int mode;
    private final VertexFormat format;
    private final List<CachedVertex> list;
    private final boolean hasTex;
    private final boolean hasColor;
    private final boolean hasNormal;
    public final MutableColor4I color;
    public double minU;
    public double minV;
    public double maxU;
    public double maxV;
    
    private CachedVertexData(final int m, final VertexFormat f, final Collection<CachedVertex> oldList) {
        this.minU = 0.0;
        this.minV = 0.0;
        this.maxU = 1.0;
        this.maxV = 1.0;
        this.mode = m;
        this.format = f;
        this.list = new ArrayList<CachedVertex>(oldList);
        this.hasTex = f.func_177347_a(0);
        this.hasColor = f.func_177346_d();
        this.hasNormal = f.func_177350_b();
        this.color = Color4I.WHITE.mutable();
    }
    
    public CachedVertexData(final int m, final VertexFormat f) {
        this(m, f, (Collection<CachedVertex>)Collections.emptyList());
    }
    
    public void reset() {
        this.list.clear();
    }
    
    public CachedVertexData copy() {
        return new CachedVertexData(this.mode, this.format, this.list);
    }
    
    public CachedVertex pos(final double x, final double y, final double z) {
        final CachedVertex v = new CachedVertex(x, y, z);
        this.list.add(v);
        return v;
    }
    
    public CachedVertex pos(final double x, final double y) {
        return this.pos(x, y, 0.0);
    }
    
    public void draw(final Tessellator tessellator, final BufferBuilder buffer) {
        if (this.list.isEmpty()) {
            return;
        }
        buffer.func_181668_a(this.mode, this.format);
        for (final CachedVertex v : this.list) {
            v.appendTo(buffer);
        }
        tessellator.func_78381_a();
    }
    
    public void rect(final int x, final int y, final int w, final int h) {
        this.pos(x, y + h, 0.0).tex(this.minU, this.maxV);
        this.pos(x + w, y + h, 0.0).tex(this.maxU, this.maxV);
        this.pos(x + w, y, 0.0).tex(this.maxU, this.minV);
        this.pos(x, y, 0.0).tex(this.minU, this.minV);
    }
    
    public void cubeFace(final EnumFacing facing, final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        final float normalX = MathUtils.NORMALS_X[facing.func_176745_a()];
        final float normalY = MathUtils.NORMALS_Y[facing.func_176745_a()];
        final float normalZ = MathUtils.NORMALS_Z[facing.func_176745_a()];
        switch (facing) {
            case DOWN: {
                this.pos(minX, minY, minZ).tex(this.minU, this.minV).normal(normalX, normalY, normalZ);
                this.pos(maxX, minY, minZ).tex(this.maxU, this.minV).normal(normalX, normalY, normalZ);
                this.pos(maxX, minY, maxZ).tex(this.maxU, this.maxV).normal(normalX, normalY, normalZ);
                this.pos(minX, minY, maxZ).tex(this.minU, this.maxV).normal(normalX, normalY, normalZ);
                break;
            }
            case UP: {
                this.pos(minX, maxY, minZ).tex(this.minU, this.minV).normal(normalX, normalY, normalZ);
                this.pos(minX, maxY, maxZ).tex(this.minU, this.maxV).normal(normalX, normalY, normalZ);
                this.pos(maxX, maxY, maxZ).tex(this.maxU, this.maxV).normal(normalX, normalY, normalZ);
                this.pos(maxX, maxY, minZ).tex(this.maxU, this.minV).normal(normalX, normalY, normalZ);
                break;
            }
            case NORTH: {
                this.pos(minX, minY, minZ).tex(this.maxU, this.maxV).normal(normalX, normalY, normalZ);
                this.pos(minX, maxY, minZ).tex(this.maxU, this.minV).normal(normalX, normalY, normalZ);
                this.pos(maxX, maxY, minZ).tex(this.minU, this.minV).normal(normalX, normalY, normalZ);
                this.pos(maxX, minY, minZ).tex(this.minU, this.maxV).normal(normalX, normalY, normalZ);
                break;
            }
            case SOUTH: {
                this.pos(minX, minY, maxZ).tex(this.minU, this.maxV).normal(normalX, normalY, normalZ);
                this.pos(maxX, minY, maxZ).tex(this.maxU, this.maxV).normal(normalX, normalY, normalZ);
                this.pos(maxX, maxY, maxZ).tex(this.maxU, this.minV).normal(normalX, normalY, normalZ);
                this.pos(minX, maxY, maxZ).tex(this.minU, this.minV).normal(normalX, normalY, normalZ);
                break;
            }
            case WEST: {
                this.pos(minX, minY, minZ).tex(this.minU, this.maxV).normal(normalX, normalY, normalZ);
                this.pos(minX, minY, maxZ).tex(this.maxU, this.maxV).normal(normalX, normalY, normalZ);
                this.pos(minX, maxY, maxZ).tex(this.maxU, this.minV).normal(normalX, normalY, normalZ);
                this.pos(minX, maxY, minZ).tex(this.minU, this.minV).normal(normalX, normalY, normalZ);
                break;
            }
            case EAST: {
                this.pos(maxX, minY, minZ).tex(this.maxU, this.maxV).normal(normalX, normalY, normalZ);
                this.pos(maxX, maxY, minZ).tex(this.maxU, this.minV).normal(normalX, normalY, normalZ);
                this.pos(maxX, maxY, maxZ).tex(this.minU, this.minV).normal(normalX, normalY, normalZ);
                this.pos(maxX, minY, maxZ).tex(this.minU, this.maxV).normal(normalX, normalY, normalZ);
                break;
            }
        }
    }
    
    public void cube(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            this.cubeFace(facing, minX, minY, minZ, maxX, maxY, maxZ);
        }
    }
    
    public void cubeSides(final double minX, final double minY, final double minZ, final double maxX, final double maxY, final double maxZ) {
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            if (facing.func_176740_k() != EnumFacing.Axis.Y) {
                this.cubeFace(facing, minX, minY, minZ, maxX, maxY, maxZ);
            }
        }
    }
    
    public void centeredCube(final double x, final double y, final double z, final double rx, final double ry, final double rz) {
        this.cube(x - rx, y - ry, z - rz, x + rx, y + ry, z + rz);
    }
    
    public void centeredCube(final double x, final double y, final double z, final double r) {
        this.centeredCube(x, y, z, r, r, r);
    }
    
    public void cube(final AxisAlignedBB aabb) {
        this.cube(aabb.field_72340_a, aabb.field_72338_b, aabb.field_72339_c, aabb.field_72336_d, aabb.field_72337_e, aabb.field_72334_f);
    }
    
    public class CachedVertex
    {
        private final double x;
        private final double y;
        private final double z;
        private double u;
        private double v;
        private int r;
        private int g;
        private int b;
        private int a;
        private float nx;
        private float ny;
        private float nz;
        
        private CachedVertex(final double _x, final double _y, final double _z) {
            this.r = CachedVertexData.this.color.redi();
            this.g = CachedVertexData.this.color.greeni();
            this.b = CachedVertexData.this.color.bluei();
            this.a = CachedVertexData.this.color.alphai();
            this.x = _x;
            this.y = _y;
            this.z = _z;
        }
        
        public CachedVertex tex(final double _u, final double _v) {
            this.u = _u;
            this.v = _v;
            return this;
        }
        
        public CachedVertex color(final int _r, final int _g, final int _b, final int _a) {
            this.r = _r;
            this.g = _g;
            this.b = _b;
            this.a = _a;
            return this;
        }
        
        public CachedVertex normal(final float x, final float y, final float z) {
            this.nx = x;
            this.ny = y;
            this.nz = z;
            return this;
        }
        
        private void appendTo(final BufferBuilder buffer) {
            buffer.func_181662_b(this.x, this.y, this.z);
            if (CachedVertexData.this.hasTex) {
                buffer.func_187315_a(this.u, this.v);
            }
            if (CachedVertexData.this.hasColor) {
                buffer.func_181669_b(this.r, this.g, this.b, this.a);
            }
            if (CachedVertexData.this.hasNormal) {
                buffer.func_181663_c(this.nx, this.ny, this.nz);
            }
            buffer.func_181675_d();
        }
    }
}
