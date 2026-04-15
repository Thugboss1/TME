// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render.buffer;

import java.nio.ByteBuffer;
import net.minecraft.client.renderer.vertex.VertexFormatElement;
import net.minecraft.client.renderer.vertex.VertexFormat;
import codechicken.lib.colour.ColourRGBA;
import codechicken.lib.vec.Vector3;
import codechicken.lib.colour.Colour;
import codechicken.lib.vec.uv.UV;
import net.minecraft.client.renderer.BufferBuilder;

public class VertexBufferllator extends BufferBuilder
{
    private final BufferBuilder wrapped;
    private final UV uv;
    private final int[] lmap;
    private final Colour colour;
    private final Vector3 pos;
    private final Vector3 normal;
    
    public VertexBufferllator(final BufferBuilder buffer) {
        super(1);
        this.uv = new UV();
        this.lmap = new int[2];
        this.colour = new ColourRGBA(-1);
        this.pos = new Vector3();
        this.normal = new Vector3();
        this.wrapped = buffer;
    }
    
    public void func_181675_d() {
        final VertexFormat format = this.func_178973_g();
        for (int e = 0; e < format.func_177345_h(); ++e) {
            final VertexFormatElement fmte = format.func_177348_c(e);
            switch (fmte.func_177375_c()) {
                case POSITION: {
                    this.wrapped.func_181662_b(this.pos.x, this.pos.y, this.pos.z);
                    break;
                }
                case UV: {
                    if (fmte.func_177369_e() == 0) {
                        this.wrapped.func_187315_a(this.uv.u, this.uv.v);
                        break;
                    }
                    this.wrapped.func_187314_a(this.lmap[0], this.lmap[1]);
                    break;
                }
                case COLOR: {
                    if (this.wrapped.isColorDisabled()) {
                        this.wrapped.func_181667_k();
                        break;
                    }
                    this.wrapped.func_181669_b(this.colour.r & 0xFF, this.colour.g & 0xFF, this.colour.b & 0xFF, this.colour.a & 0xFF);
                    break;
                }
                case NORMAL: {
                    this.wrapped.func_181663_c((float)this.normal.x, (float)this.normal.y, (float)this.normal.z);
                    break;
                }
                case PADDING: {
                    break;
                }
                default: {
                    throw new UnsupportedOperationException("Generic vertex format element");
                }
            }
        }
        this.wrapped.func_181675_d();
    }
    
    public VertexBufferllator pos(final double x, final double y, final double z) {
        this.pos.set(x, y, z);
        return this;
    }
    
    public VertexBufferllator tex(final double u, final double v) {
        this.uv.set(u, v);
        return this;
    }
    
    public VertexBufferllator normal(final float x, final float y, final float z) {
        this.normal.set(x, y, z);
        return this;
    }
    
    public VertexBufferllator lightmap(final int p_187314_1_, final int p_187314_2_) {
        this.lmap[0] = p_187314_1_;
        this.lmap[1] = p_187314_2_;
        return this;
    }
    
    public VertexBufferllator color(final float red, final float green, final float blue, final float alpha) {
        this.colour.set(red, green, blue, alpha);
        return this;
    }
    
    public VertexBufferllator color(final int red, final int green, final int blue, final int alpha) {
        this.colour.set(red, green, blue, alpha);
        return this;
    }
    
    public void func_181674_a(final float p_181674_1_, final float p_181674_2_, final float p_181674_3_) {
        this.wrapped.func_181674_a(p_181674_1_, p_181674_2_, p_181674_3_);
    }
    
    public BufferBuilder.State func_181672_a() {
        return this.wrapped.func_181672_a();
    }
    
    public void func_178993_a(final BufferBuilder.State state) {
        this.wrapped.func_178993_a(state);
    }
    
    public void func_181668_a(final int glMode, final VertexFormat format) {
        this.wrapped.func_181668_a(glMode, format);
    }
    
    public void func_178962_a(final int p_178962_1_, final int p_178962_2_, final int p_178962_3_, final int p_178962_4_) {
        this.wrapped.func_178962_a(p_178962_1_, p_178962_2_, p_178962_3_, p_178962_4_);
    }
    
    public void func_178987_a(final double x, final double y, final double z) {
        this.wrapped.func_178987_a(x, y, z);
    }
    
    public int func_78909_a(final int vertexIndex) {
        return this.wrapped.func_78909_a(vertexIndex);
    }
    
    public void func_178978_a(final float red, final float green, final float blue, final int vertexIndex) {
        this.wrapped.func_178978_a(red, green, blue, vertexIndex);
    }
    
    public void func_178994_b(final float red, final float green, final float blue, final int vertexIndex) {
        this.wrapped.func_178994_b(red, green, blue, vertexIndex);
    }
    
    public void putColorRGBA(final int index, final int red, final int green, final int blue, final int alpha) {
        this.wrapped.putColorRGBA(index, red, green, blue, alpha);
    }
    
    public void func_78914_f() {
        this.wrapped.func_78914_f();
    }
    
    public void func_178981_a(final int[] vertexData) {
        this.wrapped.func_178981_a(vertexData);
    }
    
    public void func_178975_e(final float x, final float y, final float z) {
        this.wrapped.func_178975_e(x, y, z);
    }
    
    public void func_181667_k() {
        this.wrapped.func_181667_k();
    }
    
    public void func_178969_c(final double x, final double y, final double z) {
        this.wrapped.func_178969_c(x, y, z);
    }
    
    public void func_178977_d() {
        this.wrapped.func_178977_d();
    }
    
    public ByteBuffer func_178966_f() {
        return this.wrapped.func_178966_f();
    }
    
    public VertexFormat func_178973_g() {
        return this.wrapped.func_178973_g();
    }
    
    public int func_178989_h() {
        return this.wrapped.func_178989_h();
    }
    
    public int func_178979_i() {
        return this.wrapped.func_178979_i();
    }
    
    public void func_178968_d(final int argb) {
        this.wrapped.func_178968_d(argb);
    }
    
    public void func_178990_f(final float red, final float green, final float blue) {
        this.wrapped.func_178990_f(red, green, blue);
    }
    
    public boolean isColorDisabled() {
        return this.wrapped.isColorDisabled();
    }
}
