// 
// Decompiled by Procyon v0.6.0
// 

package com.buuz135.industrial.proxy.client.particle;

import java.util.Random;
import java.util.Iterator;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.renderer.BufferBuilder;
import java.util.ArrayList;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumFacing;
import java.util.List;
import net.minecraft.entity.Entity;
import net.minecraft.client.particle.Particle;

public class ParticleVex extends Particle
{
    private final Entity entity;
    private List<EnumFacing> directions;
    private List<Vec3d> lines;
    private boolean isDying;
    
    public ParticleVex(final Entity entity) {
        super(entity.field_70170_p, entity.field_70165_t + entity.field_70170_p.field_73012_v.nextDouble() - 0.5, entity.field_70163_u + 1.0 + entity.field_70170_p.field_73012_v.nextDouble() - 0.5, entity.field_70161_v + entity.field_70170_p.field_73012_v.nextDouble() - 0.5);
        this.isDying = false;
        this.entity = entity;
        this.directions = new ArrayList<EnumFacing>();
        EnumFacing prev = EnumFacing.NORTH;
        this.directions.add(0, prev);
        for (int i = 1; i < 50; ++i) {
            prev = this.directions.get(i - 1);
            this.directions.add(i, (this.field_187122_b.field_73012_v.nextDouble() < 0.05) ? this.getRandomFacing(this.field_187122_b.field_73012_v, prev) : prev);
        }
        this.calculateLines();
        this.field_70547_e = 500;
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (entityIn instanceof EntityPlayer && Minecraft.func_71410_x().field_71439_g.func_110124_au().equals(this.entity.func_110124_au()) && Minecraft.func_71410_x().field_71474_y.field_74320_O == 0 && this.entity.func_180425_c().func_177982_a(0, 1, 0).func_177954_c(this.field_187126_f, this.field_187127_g, this.field_187128_h) < 3.0) {
            return;
        }
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179118_c();
        GlStateManager.func_179147_l();
        GlStateManager.func_187428_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA, GlStateManager.SourceFactor.ONE, GlStateManager.DestFactor.ZERO);
        GlStateManager.func_187441_d(2.0f);
        GlStateManager.func_179090_x();
        GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, 1.0f);
        OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
        buffer.func_181668_a(3, DefaultVertexFormats.field_181706_f);
        final double x = entityIn.field_70142_S + (entityIn.field_70165_t - entityIn.field_70142_S) * partialTicks;
        final double y = entityIn.field_70137_T + (entityIn.field_70163_u - entityIn.field_70137_T) * partialTicks;
        final double z = entityIn.field_70136_U + (entityIn.field_70161_v - entityIn.field_70136_U) * partialTicks;
        buffer.func_178969_c(-x, -y, -z);
        for (final Vec3d line : this.lines) {
            buffer.func_181662_b(line.field_72450_a, line.field_72448_b, line.field_72449_c).func_181666_a(1.0f, 1.0f, 1.0f, 1.0f).func_181675_d();
        }
        Tessellator.func_178181_a().func_78381_a();
        buffer.func_178969_c(0.0, 0.0, 0.0);
        GlStateManager.func_179098_w();
        GlStateManager.func_179084_k();
        GlStateManager.func_179141_d();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
    }
    
    public void func_189213_a() {
        super.func_189213_a();
        if (this.entity.func_180425_c().func_177954_c(this.field_187126_f, this.field_187127_g, this.field_187128_h) > 2.0) {
            this.isDying = true;
        }
        if (!this.isDying) {
            this.directions.add(0, (this.field_187122_b.field_73012_v.nextDouble() < 0.05) ? this.getRandomFacing(this.field_187122_b.field_73012_v, this.directions.get(0)) : this.directions.get(0));
            this.directions.remove(50);
            final Vec3d directionVector = new Vec3d((double)this.directions.get(0).func_176730_m().func_177958_n(), (double)this.directions.get(0).func_176730_m().func_177956_o(), (double)this.directions.get(0).func_176730_m().func_177952_p()).func_186678_a(0.01);
            this.func_187109_b(this.field_187126_f - directionVector.field_72450_a, this.field_187127_g - directionVector.field_72448_b, this.field_187128_h - directionVector.field_72449_c);
            this.calculateLines();
        }
        else {
            this.directions.remove(this.directions.size() - 1);
            this.calculateLines();
            if (this.directions.isEmpty()) {
                this.func_187112_i();
            }
        }
    }
    
    private EnumFacing getRandomFacing(final Random random, final EnumFacing opposite) {
        EnumFacing facing;
        for (facing = EnumFacing.func_176741_a(random); facing.func_176734_d().equals((Object)opposite); facing = EnumFacing.func_176741_a(random)) {}
        return facing;
    }
    
    private void calculateLines() {
        this.lines = new ArrayList<Vec3d>();
        if (this.directions.size() == 0) {
            return;
        }
        EnumFacing prev = this.directions.get(0);
        int currentPosition = 0;
        Vec3d prevBlockPos = new Vec3d(this.field_187126_f, this.field_187127_g, this.field_187128_h);
        this.lines.add(prevBlockPos);
        for (int i = 1; i < this.directions.size(); ++i) {
            if (!this.directions.get(i).equals((Object)prev) || i == this.directions.size() - 1) {
                final Vec3d directionVector = new Vec3d((double)prev.func_176730_m().func_177958_n(), (double)prev.func_176730_m().func_177956_o(), (double)prev.func_176730_m().func_177952_p()).func_186678_a(0.01);
                final Vec3d endBlockPos = new Vec3d(prevBlockPos.field_72450_a + directionVector.field_72450_a * (i - currentPosition), prevBlockPos.field_72448_b + directionVector.field_72448_b * (i - currentPosition), prevBlockPos.field_72449_c + directionVector.field_72449_c * (i - currentPosition));
                this.lines.add(endBlockPos);
                prev = this.directions.get(i);
                currentPosition = i;
                prevBlockPos = endBlockPos;
            }
        }
    }
}
