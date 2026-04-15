// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import java.awt.Color;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class bu extends br<bu>
{
    private boolean e;
    private bs f;
    private boolean g;
    private bs h;
    private int i;
    private boolean j;
    private bs k;
    
    public bu() {
        this.e = true;
        this.f = new bs(new bt(1.0f, new Color(255, 0, 0, 128)));
        this.g = true;
        this.h = new bs(new bt(1.0f, new Color(255, 255, 0, 128)));
        this.i = 2;
        this.j = true;
        this.k = new bs(new bt(1.0f, new Color(64, 64, 255, 128)));
        this.a(false);
        this.b(true);
        this.c(false);
    }
    
    public bu d(final boolean chunk) {
        this.e = chunk;
        return this;
    }
    
    public boolean d() {
        return this.e;
    }
    
    public bu a(final bs chunkColor) {
        this.f = chunkColor;
        return this;
    }
    
    public bs e() {
        return this.f;
    }
    
    public bu e(final boolean grid) {
        this.g = grid;
        return this;
    }
    
    public boolean f() {
        return this.g;
    }
    
    public bu b(final bs gridColor) {
        this.h = gridColor;
        return this;
    }
    
    public bs g() {
        return this.h;
    }
    
    public bu f(final boolean height) {
        this.j = height;
        return this;
    }
    
    public boolean h() {
        return this.j;
    }
    
    public bu c(final bs heightColor) {
        this.k = heightColor;
        return this;
    }
    
    public bs i() {
        return this.k;
    }
    
    public void a(final bI viewPos) {
        final double x = viewPos.field_72450_a;
        final double y = viewPos.field_72448_b;
        final double z = viewPos.field_72449_c;
        final EntityPlayer player = (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
        final double xChunk = (player.field_70176_ah << 4) - x;
        final double yChunk = (player.field_70164_aj << 4) - z;
        final double top = 256.0 - y;
        final double bottom = 0.0 - y;
        br.a((br<Object>)this);
        if (this.d() && this.f != null && br.a((br<Object>)this, this.f)) {
            this.a(this.f.c(), xChunk, yChunk, top, bottom);
        }
        if (this.f() && this.h != null && br.a((br<Object>)this, this.h)) {
            this.a(this.h.c(), xChunk, yChunk, y, top, bottom);
        }
        if (this.h() && this.k != null && br.a((br<Object>)this, this.k)) {
            this.b(this.k.c(), xChunk, yChunk, y, top, bottom);
        }
        if (this.d() && this.f != null && br.b((br<Object>)this, this.f)) {
            this.a(this.f.b(), xChunk, yChunk, top, bottom);
        }
        if (this.f() && this.h != null && br.b((br<Object>)this, this.h)) {
            this.a(this.h.b(), xChunk, yChunk, y, top, bottom);
        }
        if (this.h() && this.k != null && br.b((br<Object>)this, this.k)) {
            this.b(this.k.b(), xChunk, yChunk, y, top, bottom);
        }
        br.b((br<Object>)this);
    }
    
    private void a(final bt chunkColor, final double xChunk, final double yChunk, final double top, final double bottom) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        final float r = chunkColor.c();
        final float g = chunkColor.d();
        final float b = chunkColor.e();
        final float a = chunkColor.f();
        for (int i = -16; i <= 32; i += 16) {
            for (int j = -16; j <= 32; j += 16) {
                vertexbuffer.func_181662_b(xChunk + i, bottom, yChunk + j).func_181666_a(r, g, b, 0.0f).func_181675_d();
                vertexbuffer.func_181662_b(xChunk + i, bottom, yChunk + j).func_181666_a(r, g, b, a).func_181675_d();
                vertexbuffer.func_181662_b(xChunk + i, top, yChunk + j).func_181666_a(r, g, b, a).func_181675_d();
                vertexbuffer.func_181662_b(xChunk + i, bottom, yChunk + j).func_181666_a(r, g, b, 0.0f).func_181675_d();
            }
        }
        tessellator.func_78381_a();
    }
    
    private void a(final bt gridColor, final double xChunk, final double yChunk, final double y, final double top, final double bottom) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        final float r = gridColor.c();
        final float g = gridColor.d();
        final float b = gridColor.e();
        final float a = gridColor.f();
        for (int k = this.i; k < 16; k += this.i) {
            vertexbuffer.func_181662_b(xChunk + k, bottom, yChunk).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + k, bottom, yChunk).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + k, top, yChunk).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + k, top, yChunk).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + k, bottom, yChunk + 16.0).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + k, bottom, yChunk + 16.0).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + k, top, yChunk + 16.0).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + k, top, yChunk + 16.0).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        for (int l = this.i; l < 16; l += this.i) {
            vertexbuffer.func_181662_b(xChunk, bottom, yChunk + l).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, bottom, yChunk + l).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, top, yChunk + l).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, top, yChunk + l).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + 16.0, bottom, yChunk + l).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + 16.0, bottom, yChunk + l).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + 16.0, top, yChunk + l).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + 16.0, top, yChunk + l).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        for (int i1 = 0; i1 <= 256; i1 += this.i) {
            final double h = i1 - y;
            vertexbuffer.func_181662_b(xChunk, h, yChunk).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, h, yChunk).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, h, yChunk + 16.0).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + 16.0, h, yChunk + 16.0).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + 16.0, h, yChunk).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, h, yChunk).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, h, yChunk).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
    
    private void b(final bt heightColor, final double xChunk, final double yChunk, final double y, final double top, final double bottom) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        vertexbuffer.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        final float r = heightColor.c();
        final float g = heightColor.d();
        final float b = heightColor.e();
        final float a = heightColor.f();
        for (int j1 = 0; j1 <= 16; j1 += 16) {
            for (int l1 = 0; l1 <= 16; l1 += 16) {
                vertexbuffer.func_181662_b(xChunk + j1, bottom, yChunk + l1).func_181666_a(r, g, b, 0.0f).func_181675_d();
                vertexbuffer.func_181662_b(xChunk + j1, bottom, yChunk + l1).func_181666_a(r, g, b, a).func_181675_d();
                vertexbuffer.func_181662_b(xChunk + j1, top, yChunk + l1).func_181666_a(r, g, b, a).func_181675_d();
                vertexbuffer.func_181662_b(xChunk + j1, top, yChunk + l1).func_181666_a(r, g, b, 0.0f).func_181675_d();
            }
        }
        for (int k1 = 0; k1 <= 256; k1 += 16) {
            final double h = k1 - y;
            vertexbuffer.func_181662_b(xChunk, h, yChunk).func_181666_a(r, g, b, 0.0f).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, h, yChunk).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, h, yChunk + 16.0).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + 16.0, h, yChunk + 16.0).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk + 16.0, h, yChunk).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, h, yChunk).func_181666_a(r, g, b, a).func_181675_d();
            vertexbuffer.func_181662_b(xChunk, h, yChunk).func_181666_a(r, g, b, 0.0f).func_181675_d();
        }
        tessellator.func_78381_a();
    }
}
