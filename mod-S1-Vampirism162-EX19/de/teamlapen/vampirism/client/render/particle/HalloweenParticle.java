// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.client.render.particle;

import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraft.util.math.MathHelper;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.Minecraft;
import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.BufferBuilder;
import de.teamlapen.vampirism.entity.special.EntityDraculaHalloween;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.particle.Particle;

@SideOnly(Side.CLIENT)
public class HalloweenParticle extends Particle
{
    private EntityLivingBase entity;
    
    public HalloweenParticle(final World worldIn, final double xCoordIn, final double yCoordIn, final double zCoordIn) {
        super(worldIn, xCoordIn, yCoordIn, zCoordIn, 0.0, 0.0, 0.0);
        this.field_70552_h = 1.0f;
        this.field_70553_i = 1.0f;
        this.field_70551_j = 1.0f;
        this.field_187129_i = 0.0;
        this.field_187130_j = 0.0;
        this.field_187131_k = 0.0;
        this.field_70545_g = 0.0f;
        this.field_70547_e = 150;
    }
    
    public int func_70537_b() {
        return 3;
    }
    
    public void func_189213_a() {
        super.func_189213_a();
        if (this.entity == null) {
            final EntityDraculaHalloween entityelderguardian = new EntityDraculaHalloween(this.field_187122_b);
            entityelderguardian.setParticle(true);
            this.entity = (EntityLivingBase)entityelderguardian;
        }
    }
    
    public void func_180434_a(final BufferBuilder buffer, final Entity entityIn, final float partialTicks, final float rotationX, final float rotationZ, final float rotationYZ, final float rotationXY, final float rotationXZ) {
        if (this.entity != null) {
            final RenderManager rendermanager = Minecraft.func_71410_x().func_175598_ae();
            rendermanager.func_178628_a(Particle.field_70556_an, Particle.field_70554_ao, Particle.field_70555_ap);
            final float f = 0.42553192f;
            final float f2 = (this.field_70546_d + partialTicks) / this.field_70547_e;
            GlStateManager.func_179132_a(true);
            GlStateManager.func_179147_l();
            GlStateManager.func_179126_j();
            this.entity.field_70125_A = 60.0f;
            this.entity.field_70127_C = 60.0f;
            GlStateManager.func_187401_a(GlStateManager.SourceFactor.SRC_ALPHA, GlStateManager.DestFactor.ONE_MINUS_SRC_ALPHA);
            final float f3 = 240.0f;
            OpenGlHelper.func_77475_a(OpenGlHelper.field_77476_b, 240.0f, 240.0f);
            GlStateManager.func_179094_E();
            final float f4 = 0.05f + 0.5f * MathHelper.func_76126_a(f2 * 3.1415927f);
            GlStateManager.func_179131_c(1.0f, 1.0f, 1.0f, f4);
            GlStateManager.func_179109_b(0.0f, 1.8f, 0.0f);
            GlStateManager.func_179114_b(180.0f - entityIn.field_70177_z, 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179114_b(10.0f - 150.0f * f2 - entityIn.field_70125_A, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -0.4f, -1.5f);
            GlStateManager.func_179152_a(2.0f, 2.0f, 2.0f);
            GlStateManager.func_179094_E();
            this.entity.field_70177_z = 0.0f;
            this.entity.field_70759_as = 0.0f;
            this.entity.field_70126_B = 0.0f;
            this.entity.field_70758_at = 0.0f;
            rendermanager.func_188391_a((Entity)this.entity, 0.0, 0.0, 0.0, 0.0f, partialTicks, false);
            GlStateManager.func_179121_F();
            GlStateManager.func_179121_F();
        }
    }
}
