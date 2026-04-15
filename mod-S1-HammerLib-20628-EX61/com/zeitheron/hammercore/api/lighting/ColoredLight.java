// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.api.lighting;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.BlockPos;
import com.zeitheron.hammercore.client.utils.gl.IGLBufferStream;
import net.minecraft.entity.Entity;
import com.zeitheron.hammercore.client.utils.gl.IGLWritable;

public class ColoredLight implements IGLWritable
{
    public static final int FLOAT_SIZE = 8;
    public float x;
    public float y;
    public float z;
    public float r;
    public float g;
    public float b;
    public float a;
    public float radius;
    
    public ColoredLight(final float x, final float y, final float z, final float r, final float g, final float b, final float a, final float radius) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.r = r;
        this.g = g;
        this.b = b;
        this.a = a;
        this.radius = radius;
    }
    
    public ColoredLight reposition(final Entity entity, final float partialTicks) {
        this.x = (float)(entity.field_70169_q + (entity.field_70165_t - entity.field_70169_q) * partialTicks);
        this.y = (float)(entity.field_70167_r + (entity.field_70163_u - entity.field_70167_r) * partialTicks);
        this.z = (float)(entity.field_70166_s + (entity.field_70161_v - entity.field_70166_s) * partialTicks);
        return this;
    }
    
    @Override
    public int getFloatSize() {
        return 8;
    }
    
    @Override
    public void writeFloats(final IGLBufferStream<Float> stream) {
        stream.putAll(this.r, this.g, this.b, this.a);
        stream.putAll(this.x, this.y, this.z);
        stream.put(this.radius);
    }
    
    public static Builder builder() {
        return new Builder();
    }
    
    public static final class Builder
    {
        private float x;
        private float y;
        private float z;
        private float r;
        private float g;
        private float b;
        private float a;
        private float radius;
        
        public Builder() {
            this.x = Float.NaN;
            this.y = Float.NaN;
            this.z = Float.NaN;
            this.r = Float.NaN;
            this.g = Float.NaN;
            this.b = Float.NaN;
            this.a = Float.NaN;
            this.radius = Float.NaN;
        }
        
        public Builder pos(final BlockPos pos) {
            return this.pos(pos.func_177958_n() + 0.5f, pos.func_177956_o() + 0.5f, pos.func_177952_p() + 0.5f);
        }
        
        public Builder pos(final Vec3d pos) {
            return this.pos(pos.field_72450_a, pos.field_72448_b, pos.field_72449_c);
        }
        
        public Builder pos(final Entity e) {
            return this.pos(e.field_70165_t + e.field_70130_N / 2.0f, e.field_70163_u + e.field_70131_O / 2.0f, e.field_70161_v + e.field_70130_N / 2.0f);
        }
        
        public Builder pos(final Entity entity, final float partialTicks) {
            final float x = (float)(entity.field_70169_q + (entity.field_70165_t - entity.field_70169_q) * partialTicks);
            final float y = (float)(entity.field_70167_r + (entity.field_70163_u - entity.field_70167_r) * partialTicks);
            final float z = (float)(entity.field_70166_s + (entity.field_70161_v - entity.field_70166_s) * partialTicks);
            return this.pos(x + entity.field_70130_N / 2.0f, y + entity.field_70131_O / 2.0f, z + entity.field_70130_N / 2.0f);
        }
        
        public Builder pos(final double x, final double y, final double z) {
            return this.pos((float)x, (float)y, (float)z);
        }
        
        public Builder pos(final float x, final float y, final float z) {
            this.x = x;
            this.y = y;
            this.z = z;
            return this;
        }
        
        public Builder color(final Vec3d c, final float alpha) {
            return this.color((float)c.field_72450_a, (float)c.field_72448_b, (float)c.field_72449_c, alpha);
        }
        
        public Builder color(final Vec3d c) {
            return this.color((float)c.field_72450_a, (float)c.field_72448_b, (float)c.field_72449_c, 1.0f);
        }
        
        public Builder color(final int c, final boolean hasAlpha) {
            return this.color(this.extract(c, 2), this.extract(c, 1), this.extract(c, 0), hasAlpha ? this.extract(c, 3) : 1.0f);
        }
        
        private float extract(final int i, final int idx) {
            return (i >> idx * 8 & 0xFF) / 255.0f;
        }
        
        public Builder color(final float r, final float g, final float b) {
            return this.color(r, g, b, 1.0f);
        }
        
        public Builder color(final float r, final float g, final float b, final float a) {
            this.r = r;
            this.g = g;
            this.b = b;
            this.a = a;
            return this;
        }
        
        public Builder alpha(final int alpha) {
            return this.alpha(alpha / 255.0f);
        }
        
        public Builder alpha(final float alpha) {
            this.a = alpha;
            return this;
        }
        
        public Builder radius(final float radius) {
            this.radius = radius;
            return this;
        }
        
        public ColoredLight build() {
            if (Float.isFinite(this.x) && Float.isFinite(this.y) && Float.isFinite(this.z) && Float.isFinite(this.r) && Float.isFinite(this.g) && Float.isFinite(this.b) && Float.isFinite(this.a) && Float.isFinite(this.radius)) {
                return new ColoredLight(this.x, this.y, this.z, this.r, this.g, this.b, this.a, this.radius);
            }
            throw new IllegalArgumentException("Position, color, and radius must be set, and cannot be infinite");
        }
    }
}
