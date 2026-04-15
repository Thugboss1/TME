// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client.render.particle;

import net.minecraft.client.particle.Particle;
import com.brandon3055.brandonscore.client.particle.IBCParticleFactory;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import com.brandon3055.brandonscore.utils.ModelUtils;
import codechicken.lib.colour.ColourARGB;
import net.minecraft.util.EnumFacing;
import codechicken.lib.texture.TextureUtils;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.init.Blocks;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.client.renderer.block.model.IBakedModel;
import com.brandon3055.brandonscore.client.particle.BCParticle;

public class ParticleAxeSelection extends BCParticle
{
    private IBakedModel model;
    private IBlockState state;
    
    public ParticleAxeSelection(final World worldIn, final Vec3D pos) {
        super(worldIn, pos);
        this.field_70547_e = 50;
        this.state = worldIn.func_180495_p(pos.getPos());
        if (this.state.func_177230_c() == Blocks.field_150350_a) {
            this.func_187112_i();
        }
        this.model = Minecraft.func_71410_x().func_175602_ab().func_184389_a(this.state);
        this.field_70544_f = 0.2f;
    }
    
    public boolean func_187111_c() {
        return true;
    }
    
    public void func_189213_a() {
        this.field_187123_c = this.field_187126_f;
        this.field_187124_d = this.field_187127_g;
        this.field_187125_e = this.field_187128_h;
        if (this.field_70546_d++ > this.field_70547_e) {
            this.func_187112_i();
        }
        final float modifier = this.field_70546_d / (float)this.field_70547_e;
        this.field_70544_f = 0.2f + modifier * 0.8f;
        this.field_82339_as = 1.0f - modifier;
        if (this.field_82339_as < 0.0f) {
            this.field_82339_as = 0.0f;
        }
    }
    
    public void func_180434_a(final BufferBuilder vertexbuffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (this.field_187133_m) {
            return;
        }
        Tessellator.func_178181_a().func_78381_a();
        GlStateManager.func_179094_E();
        TextureUtils.bindBlockTexture();
        GlStateManager.func_179097_i();
        final float xx = (float)(this.field_187123_c + (this.field_187126_f - this.field_187123_c) * partialTicks - ParticleAxeSelection.field_70556_an);
        final float yy = (float)(this.field_187124_d + (this.field_187127_g - this.field_187124_d) * partialTicks - ParticleAxeSelection.field_70554_ao);
        final float zz = (float)(this.field_187125_e + (this.field_187128_h - this.field_187125_e) * partialTicks - ParticleAxeSelection.field_70555_ap);
        GlStateManager.func_179137_b(xx + 0.5, yy + 0.5, zz + 0.5);
        GlStateManager.func_179152_a(this.field_70544_f, this.field_70544_f, this.field_70544_f);
        GlStateManager.func_179137_b(-0.5, -0.5, -0.5);
        for (final EnumFacing facing : EnumFacing.field_82609_l) {
            ModelUtils.renderQuadsARGB(this.model.func_188616_a(this.state, facing, 0L), new ColourARGB((int)(this.field_82339_as * 255.0f), 255, 255, 255).argb());
        }
        GlStateManager.func_179126_j();
        GlStateManager.func_179121_F();
        vertexbuffer.func_181668_a(7, DefaultVertexFormats.field_181704_d);
    }
    
    public static class Factory implements IBCParticleFactory
    {
        public Particle getEntityFX(final int particleID, final World world, final Vec3D pos, final Vec3D speed, final int... args) {
            final ParticleAxeSelection particle = new ParticleAxeSelection(world, pos);
            return (Particle)particle;
        }
    }
}
