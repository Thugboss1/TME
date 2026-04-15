// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.backend.model;

import com.google.common.collect.ImmutableList;
import com.rwtema.extrautils2.utils.helpers.QuadHelper;
import net.minecraft.client.renderer.block.model.BakedQuad;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;

public class BoxSingleQuad extends Box
{
    private final UV[] vecs;
    public boolean addShading;
    boolean doubleSided;
    
    public BoxSingleQuad(final Vec3d pos0, final float u0, final float v0, final Vec3d pos1, final float u1, final float v1, final Vec3d pos2, final float u2, final float v2, final Vec3d pos3, final float u3, final float v3) {
        this(new UV[] { new UV(pos0, u0, v0), new UV(pos1, u1, v1), new UV(pos2, u2, v2), new UV(pos3, u3, v3) });
    }
    
    public BoxSingleQuad(final UV... vecs) {
        super(getBB(vecs, 0), getBB(vecs, 1), getBB(vecs, 2), getBB(vecs, 3), getBB(vecs, 4), getBB(vecs, 5));
        this.addShading = true;
        this.doubleSided = true;
        this.vecs = vecs;
    }
    
    public static float getBB(final UV[] vecs, final int i) {
        float k = (i >= 3) ? Float.MIN_VALUE : Float.MAX_VALUE;
        for (final UV vec : vecs) {
            float t = 0.0f;
            switch (i) {
                case 0:
                case 3: {
                    t = vec.x;
                    break;
                }
                case 1:
                case 4: {
                    t = vec.y;
                    break;
                }
                case 2:
                case 5: {
                    t = vec.z;
                    break;
                }
                default: {
                    throw new IllegalArgumentException("Wrong Arg: " + i);
                }
            }
            k = ((i >= 3) ? Math.max(k, t) : Math.min(k, t));
        }
        return k;
    }
    
    @Override
    public BoxSingleQuad copy() {
        final UV[] v = new UV[this.vecs.length];
        for (int i = 0; i < this.vecs.length; ++i) {
            v[i] = this.vecs[i].copy();
        }
        final BoxSingleQuad box = new BoxSingleQuad(v);
        box.doubleSided = this.doubleSided;
        box.addShading = this.addShading;
        return box;
    }
    
    @Override
    public Box rotateY(int numRotations) {
        if (numRotations == 0) {
            return this;
        }
        if (numRotations < 0) {
            numRotations += 4;
        }
        numRotations &= 0x3;
        if (numRotations == 0) {
            return this;
        }
        this.clearCache();
        for (int i = 0; i < numRotations; ++i) {
            final BoxSingleQuad prev = this.copy();
            for (int i2 = 0; i2 < this.vecs.length; ++i2) {
                final UV uv = this.vecs[i2];
                final UV pv = prev.vecs[i2];
                uv.x = pv.z;
                uv.z = 1.0f - pv.x;
            }
        }
        this.setBounds(getBB(this.vecs, 0), getBB(this.vecs, 1), getBB(this.vecs, 2), getBB(this.vecs, 3), getBB(this.vecs, 4), getBB(this.vecs, 5));
        return this;
    }
    
    @Override
    public Box rotateToSide(final EnumFacing dir) {
        if (dir == EnumFacing.DOWN) {
            return this;
        }
        final BoxSingleQuad prev = this.copy();
        this.clearCache();
        for (int i = 0; i < this.vecs.length; ++i) {
            final UV vec = this.vecs[i];
            final UV pv = prev.vecs[i];
            switch (dir) {
                case UP: {
                    vec.y = 1.0f - pv.y;
                    vec.z = 1.0f - pv.z;
                    break;
                }
                case NORTH: {
                    vec.x = 1.0f - pv.x;
                    vec.y = pv.z;
                    vec.z = pv.y;
                    break;
                }
                case SOUTH: {
                    vec.y = pv.z;
                    vec.z = 1.0f - pv.y;
                    break;
                }
                case WEST: {
                    vec.x = pv.y;
                    vec.y = pv.z;
                    vec.z = pv.x;
                    break;
                }
                case EAST: {
                    vec.x = 1.0f - pv.y;
                    vec.y = pv.z;
                    vec.z = 1.0f - pv.x;
                    break;
                }
            }
        }
        this.setBounds(getBB(this.vecs, 0), getBB(this.vecs, 1), getBB(this.vecs, 2), getBB(this.vecs, 3), getBB(this.vecs, 4), getBB(this.vecs, 5));
        return this;
    }
    
    @Override
    public void clearCache() {
    }
    
    @Override
    public List<BakedQuad> makeQuads(@Nullable final EnumFacing side) {
        if (side != null) {
            return null;
        }
        if (this.doubleSided) {
            final UV[] v2 = new UV[this.vecs.length];
            for (int i = 0; i < v2.length; ++i) {
                v2[i] = this.vecs[this.vecs.length - 1 - i];
            }
            return (List<BakedQuad>)ImmutableList.of((Object)QuadHelper.createBakedQuad(this.vecs, this.texture, this.addShading, this.tint), (Object)QuadHelper.createBakedQuad(v2, this.texture, this.addShading, this.tint));
        }
        return (List<BakedQuad>)ImmutableList.of((Object)QuadHelper.createBakedQuad(this.vecs, this.texture, this.addShading, this.tint));
    }
    
    public Box setDoubleSided(final boolean doubleSided) {
        this.doubleSided = doubleSided;
        return this;
    }
}
