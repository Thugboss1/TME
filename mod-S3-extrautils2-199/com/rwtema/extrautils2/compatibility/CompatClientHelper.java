// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.compatibility;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.vertex.VertexFormat;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.client.Minecraft;

public class CompatClientHelper
{
    public static EnumActionResult processRightClick(final Minecraft mc, final EntityPlayerSP thePlayer, final BlockPos blockpos, final EnumHand enumhand, final ItemStack itemstack) {
        return mc.field_71442_b.func_187099_a(thePlayer, mc.field_71441_e, blockpos, mc.field_71476_x.field_178784_b, mc.field_71476_x.field_72307_f, enumhand);
    }
    
    public static IVertexBuffer wrap(final BufferBuilder buffer) {
        return new Wrapper(buffer);
    }
    
    public static BufferBuilder unwrap(final IVertexBuffer buffer) {
        return ((Wrapper)buffer).input;
    }
    
    public static class Wrapper implements IVertexBuffer
    {
        public final BufferBuilder input;
        
        public Wrapper(final BufferBuilder input) {
            this.input = input;
        }
        
        @Override
        public void sortVertexData(final float p_181674_1_, final float p_181674_2_, final float p_181674_3_) {
            this.input.func_181674_a(p_181674_1_, p_181674_2_, p_181674_3_);
        }
        
        @Override
        public void reset() {
            this.input.func_178965_a();
        }
        
        @Override
        public void begin(final int glMode, final VertexFormat format) {
            this.input.func_181668_a(glMode, format);
        }
        
        @Override
        public IVertexBuffer tex(final double u, final double v) {
            return this.checkWrap(this.input.func_187315_a(u, v));
        }
        
        @Override
        public IVertexBuffer lightmap(final int p_187314_1_, final int p_187314_2_) {
            return this.checkWrap(this.input.func_187314_a(p_187314_1_, p_187314_2_));
        }
        
        private IVertexBuffer checkWrap(final BufferBuilder lightmap) {
            if (lightmap == this.input) {
                return this;
            }
            return CompatClientHelper.wrap(lightmap);
        }
        
        @Override
        public void putBrightness4(final int p_178962_1_, final int p_178962_2_, final int p_178962_3_, final int p_178962_4_) {
            this.input.func_178962_a(p_178962_1_, p_178962_2_, p_178962_3_, p_178962_4_);
        }
        
        @Override
        public void putPosition(final double x, final double y, final double z) {
            this.input.func_178987_a(x, y, z);
        }
        
        @Override
        public int getColorIndex(final int vertexIndex) {
            return this.input.func_78909_a(vertexIndex);
        }
        
        @Override
        public void putColorMultiplier(final float red, final float green, final float blue, final int vertexIndex) {
            this.input.func_178978_a(red, green, blue, vertexIndex);
        }
        
        @Override
        public void putColorRGB_F(final float red, final float green, final float blue, final int vertexIndex) {
            this.input.func_178994_b(red, green, blue, vertexIndex);
        }
        
        @Override
        public void putColorRGBA(final int index, final int red, final int green, final int blue) {
            this.input.putColorRGBA(index, red, green, blue, 255);
        }
        
        @Override
        public void putColorRGBA(final int index, final int red, final int green, final int blue, final int p_178972_5_) {
            this.input.putColorRGBA(index, red, green, blue, p_178972_5_);
        }
        
        @Override
        public void noColor() {
            this.input.func_78914_f();
        }
        
        @Override
        public IVertexBuffer color(final float red, final float green, final float blue, final float alpha) {
            return this.checkWrap(this.input.func_181666_a(red, green, blue, alpha));
        }
        
        @Override
        public IVertexBuffer color(final int red, final int green, final int blue, final int alpha) {
            return this.checkWrap(this.input.func_181669_b(red, green, blue, alpha));
        }
        
        @Override
        public void addVertexData(final int[] vertexData) {
            this.input.func_178981_a(vertexData);
        }
        
        @Override
        public void endVertex() {
            this.input.func_181675_d();
        }
        
        @Override
        public IVertexBuffer pos(final double x, final double y, final double z) {
            return this.checkWrap(this.input.func_181662_b(x, y, z));
        }
        
        @Override
        public void putNormal(final float x, final float y, final float z) {
            this.input.func_178975_e(x, y, z);
        }
        
        @Override
        public IVertexBuffer normal(final float x, final float y, final float z) {
            return this.checkWrap(this.input.func_181663_c(x, y, z));
        }
        
        @Override
        public void setTranslation(final double x, final double y, final double z) {
            this.input.func_178969_c(x, y, z);
        }
        
        @Override
        public void finishDrawing() {
            this.input.func_178977_d();
        }
        
        @Override
        public ByteBuffer getByteBuffer() {
            return this.input.func_178966_f();
        }
        
        @Override
        public VertexFormat getVertexFormat() {
            return this.input.func_178973_g();
        }
        
        @Override
        public int getVertexCount() {
            return this.input.func_178989_h();
        }
        
        @Override
        public int getDrawMode() {
            return this.input.func_178979_i();
        }
        
        @Override
        public void putColor4(final int argb) {
            this.input.func_178968_d(argb);
        }
        
        @Override
        public void putColorRGB_F4(final float red, final float green, final float blue) {
            this.input.func_178990_f(red, green, blue);
        }
        
        @Override
        public boolean isColorDisabled() {
            return this.input.isColorDisabled();
        }
    }
}
