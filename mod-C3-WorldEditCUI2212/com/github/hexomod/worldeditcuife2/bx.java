// 
// Decompiled by Procyon v0.6.0
// 

package com.github.hexomod.worldeditcuife2;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import java.awt.Color;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class bx extends br<bx>
{
    private Vec3d e;
    private Vec3d f;
    private bs g;
    
    public bx() {
    }
    
    public bx(final Vec3d firstPoint, final Vec3d secondPoint) {
        if (firstPoint != null && secondPoint != null) {
            this.a(firstPoint, secondPoint);
        }
    }
    
    public bx a(final Vec3d firstPoint, final Vec3d secondPoint) {
        this.e = ((firstPoint.field_72448_b <= secondPoint.field_72448_b) ? firstPoint : secondPoint);
        this.f = ((firstPoint.field_72448_b <= secondPoint.field_72448_b) ? secondPoint : firstPoint);
        return this;
    }
    
    public bx a(final Vec3d firstPoint) {
        this.e = firstPoint;
        return this;
    }
    
    public bx b(final Vec3d secondPoint) {
        this.f = secondPoint;
        return this;
    }
    
    public bx a(final bs overlayColor) {
        this.g = overlayColor;
        return this;
    }
    
    public bx a(final float width, final float r, final float g, final float b, final float a) {
        this.g = new bs(new bt(width, r, g, b, a));
        return this;
    }
    
    public bx a(final float width, final Color color) {
        this.g = new bs(new bt(width, color));
        return this;
    }
    
    public void a(final bI viewPos) {
        if (this.e == null || this.f == null) {
            return;
        }
        final Tessellator tessellator = Tessellator.func_178181_a();
        final BufferBuilder vertexbuffer = tessellator.func_178180_c();
        final double x1 = this.e.field_72450_a - viewPos.field_72450_a;
        final double y1 = this.e.field_72448_b - viewPos.field_72448_b;
        final double z1 = this.e.field_72449_c - viewPos.field_72449_c;
        final double x2 = this.f.field_72450_a - viewPos.field_72450_a;
        final double y2 = this.f.field_72448_b - viewPos.field_72448_b;
        final double z2 = this.f.field_72449_c - viewPos.field_72449_c;
        br.a((br<Object>)this);
        if (br.a((br<Object>)this, this.g)) {
            vertexbuffer.func_181668_a(1, DefaultVertexFormats.field_181705_e);
            vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
            vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
            tessellator.func_78381_a();
        }
        if (br.b((br<Object>)this, this.g)) {
            vertexbuffer.func_181668_a(1, DefaultVertexFormats.field_181705_e);
            vertexbuffer.func_181662_b(x1, y1, z1).func_181675_d();
            vertexbuffer.func_181662_b(x2, y2, z2).func_181675_d();
            tessellator.func_78381_a();
        }
        br.b((br<Object>)this);
    }
    
    public static void a(final bx line, final bI viewPos) {
        line.a(viewPos);
    }
}
