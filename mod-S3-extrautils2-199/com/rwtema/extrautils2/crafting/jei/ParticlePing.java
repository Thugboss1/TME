// 
// Decompiled by Procyon v0.6.0
// 

package com.rwtema.extrautils2.crafting.jei;

import com.rwtema.extrautils2.utils.XURandom;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.entity.Entity;
import com.rwtema.extrautils2.render.IVertexBuffer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.client.multiplayer.WorldClient;
import net.minecraft.world.World;
import java.util.Random;
import com.rwtema.extrautils2.compatibility.ParticleRedstoneCompat;

public class ParticlePing extends ParticleRedstoneCompat
{
    public static final Random RANDOM;
    public static final float r = 1.0f;
    public static final float g = 1.0f;
    public static final float b = 1.0f;
    
    public ParticlePing(final World world, final int x, final int y, final int z) {
        super(world, x + randOffset(), y + randOffset(), z + randOffset(), 1.0f, 1.0f, 1.0f);
        this.field_70547_e *= 10;
        this.field_187129_i *= 0.1;
        this.field_187130_j *= 0.1;
        this.field_187131_k *= 0.1;
        this.field_70544_f *= 2.0f;
    }
    
    public ParticlePing(final WorldClient theWorld, final BlockPos p) {
        this((World)theWorld, p.func_177958_n(), p.func_177956_o(), p.func_177952_p());
    }
    
    public static double randOffset() {
        return 0.5 + (ParticlePing.RANDOM.nextDouble() - 0.5) * ParticlePing.RANDOM.nextDouble();
    }
    
    public void func_187110_a(final double x, final double y, final double z) {
        this.func_187108_a(this.func_187116_l().func_72317_d(x, y, z));
        this.func_187118_j();
    }
    
    @Override
    public void render(final IVertexBuffer worldRenderer, final Entity entityIn, final float partialTicks, final float p_180434_4_, final float p_180434_5_, final float p_180434_6_, final float p_180434_7_, final float p_180434_8_) {
        if (GlStateManager.field_179154_f.field_179052_a.field_179201_b) {
            super.render(worldRenderer, entityIn, partialTicks, p_180434_4_, p_180434_5_, p_180434_6_, p_180434_7_, p_180434_8_);
            final Tessellator tessellator = Tessellator.func_178181_a();
            tessellator.func_78381_a();
            GlStateManager.func_179097_i();
            worldRenderer.begin(7, DefaultVertexFormats.field_181704_d);
            super.render(worldRenderer, entityIn, partialTicks, p_180434_4_, p_180434_5_, p_180434_6_, p_180434_7_, p_180434_8_);
            tessellator.func_78381_a();
            GlStateManager.func_179126_j();
            worldRenderer.begin(7, DefaultVertexFormats.field_181704_d);
        }
        else {
            super.render(worldRenderer, entityIn, partialTicks, p_180434_4_, p_180434_5_, p_180434_6_, p_180434_7_, p_180434_8_);
        }
    }
    
    static {
        RANDOM = XURandom.rand;
    }
}
