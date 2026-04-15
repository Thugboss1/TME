// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.client.entity;

import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import mekanism.client.render.MekanismRenderer;
import net.minecraft.util.math.Vec3d;
import mekanism.api.Pos3D;
import net.minecraft.world.World;
import net.minecraft.util.EnumFacing;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class ParticleLaser extends Particle
{
    private double length;
    private EnumFacing direction;
    
    public ParticleLaser(final World world, final Pos3D start, final Pos3D end, final EnumFacing dir, final double energy) {
        super(world, (start.field_72450_a + end.field_72450_a) / 2.0, (start.field_72448_b + end.field_72448_b) / 2.0, (start.field_72449_c + end.field_72449_c) / 2.0);
        this.field_70547_e = 5;
        this.field_70552_h = 1.0f;
        this.field_70553_i = 0.0f;
        this.field_70551_j = 0.0f;
        this.field_82339_as = 0.1f;
        this.field_70544_f = (float)Math.min(energy / 50000.0, 0.6);
        this.length = end.distance(start);
        this.direction = dir;
        this.field_187119_C = MekanismRenderer.laserIcon;
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        final Tessellator tessellator = Tessellator.func_178181_a();
        tessellator.func_78381_a();
        GlStateManager.func_179094_E();
        final float newX = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleLaser.field_70556_an);
        final float newY = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleLaser.field_70554_ao);
        final float newZ = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleLaser.field_70555_ap);
        GlStateManager.func_179109_b(newX, newY, newZ);
        switch (this.direction) {
            case WEST:
            case EAST: {
                GlStateManager.func_179114_b(90.0f, 0.0f, 0.0f, 1.0f);
                break;
            }
            case NORTH:
            case SOUTH: {
                GlStateManager.func_179114_b(90.0f, 1.0f, 0.0f, 0.0f);
                break;
            }
        }
        this.drawLaser(buffer, tessellator);
        GlStateManager.func_179121_F();
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
    }
    
    private void drawLaser(final BufferBuilder buffer, final Tessellator tessellator) {
        final float uMin = this.field_187119_C.func_94214_a(0.0);
        final float uMax = this.field_187119_C.func_94214_a(16.0);
        final float vMin = this.field_187119_C.func_94207_b(0.0);
        final float vMax = this.field_187119_C.func_94207_b(16.0);
        GlStateManager.func_179129_p();
        final MekanismRenderer.GlowInfo glowInfo = MekanismRenderer.enableGlow();
        this.drawComponent(buffer, tessellator, uMin, uMax, vMin, vMax, 45.0f);
        this.drawComponent(buffer, tessellator, uMin, uMax, vMin, vMax, 90.0f);
        MekanismRenderer.disableGlow(glowInfo);
        GlStateManager.func_179089_o();
    }
    
    private void drawComponent(final BufferBuilder buffer, final Tessellator tessellator, final float uMin, final float uMax, final float vMin, final float vMax, final float angle) {
        GlStateManager.func_179114_b(angle, 0.0f, 1.0f, 0.0f);
        buffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
        buffer.func_181662_b((double)(-this.field_70544_f), -this.length / 2.0, 0.0).func_187315_a((double)uMin, (double)vMin).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(240, 240).func_181675_d();
        buffer.func_181662_b((double)(-this.field_70544_f), this.length / 2.0, 0.0).func_187315_a((double)uMin, (double)vMax).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(240, 240).func_181675_d();
        buffer.func_181662_b((double)this.field_70544_f, this.length / 2.0, 0.0).func_187315_a((double)uMax, (double)vMax).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(240, 240).func_181675_d();
        buffer.func_181662_b((double)this.field_70544_f, -this.length / 2.0, 0.0).func_187315_a((double)uMax, (double)vMin).func_181666_a(this.field_70552_h, this.field_70553_i, this.field_70551_j, this.field_82339_as).func_187314_a(240, 240).func_181675_d();
        tessellator.func_78381_a();
    }
    
    public int func_70537_b() {
        return 1;
    }
}
