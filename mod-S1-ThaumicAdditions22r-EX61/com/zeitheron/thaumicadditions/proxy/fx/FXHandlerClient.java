// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.proxy.fx;

import net.minecraft.client.renderer.GlStateManager;
import com.zeitheron.hammercore.utils.FrictionRotator;
import net.minecraft.entity.Entity;
import net.minecraft.client.particle.Particle;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumFacing;
import java.util.Random;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.client.Minecraft;
import com.zeitheron.thaumicadditions.api.AspectUtil;
import com.zeitheron.hammercore.utils.WorldUtil;
import com.zeitheron.thaumicadditions.tiles.TileAuraDisperser;

public class FXHandlerClient extends FXHandler
{
    @Override
    public void spawnAuraDisperserFX(final TileAuraDisperser tile) {
        if (tile == null) {
            return;
        }
        if (!tile.func_145831_w().field_72995_K) {
            super.spawnAuraDisperserFX(tile);
            return;
        }
        final Random random = tile.getRNG();
        final EnumFacing face = WorldUtil.getFacing(tile.getLocation().getState());
        final BlockPos blockPosIn = tile.func_174877_v();
        final int data = AspectUtil.getColor(tile.aspects, true);
        final float f5 = (data >> 16 & 0xFF) / 255.0f;
        final float f6 = (data >> 8 & 0xFF) / 255.0f;
        final float f7 = (data >> 0 & 0xFF) / 255.0f;
        final Minecraft mc = Minecraft.func_71410_x();
        final AxisAlignedBB aabb = new AxisAlignedBB(blockPosIn).func_72317_d((double)(face.func_82601_c() * 5), (double)(face.func_96559_d() * 4), (double)(face.func_82599_e() * 5)).func_72314_b(4.0, 3.0, 4.0);
        for (int j3 = 0; j3 < 100; ++j3) {
            final double d18 = random.nextDouble() * 8.0;
            final double d19 = Math.toRadians(j3 / 100.0 * 360.0 % 360.0);
            final double sin = Math.sin(d19) / 2.25;
            final double cos = Math.cos(d19) / 2.25;
            final double x = aabb.field_72340_a + (aabb.field_72336_d - aabb.field_72340_a) * random.nextDouble();
            final double y = aabb.field_72338_b + (aabb.field_72337_e - aabb.field_72338_b) * random.nextDouble();
            final double z = aabb.field_72339_c + (aabb.field_72334_f - aabb.field_72339_c) * random.nextDouble();
            final Particle particle1 = mc.field_71452_i.func_178927_a((random.nextBoolean() ? EnumParticleTypes.SPELL_INSTANT : EnumParticleTypes.SPELL).func_179348_c(), x, y, z, 0.0, 0.0, 0.0, new int[0]);
            if (particle1 != null) {
                final double d20 = particle1.field_187126_f - mc.field_71439_g.field_70165_t;
                final double d21 = particle1.field_187127_g - mc.field_71439_g.field_70163_u;
                final double d22 = particle1.field_187128_h - mc.field_71439_g.field_70161_v;
                if (d20 * d20 + d21 * d21 + d22 * d22 > 1024.0) {
                    particle1.func_187112_i();
                }
                final float f8 = 0.75f + random.nextFloat() * 0.25f;
                particle1.func_70538_b(f5 * f8, f6 * f8, f7 * f8);
                particle1.func_70543_e((float)d18);
            }
        }
    }
    
    @Override
    public void renderMob(final Entity entity, final FrictionRotator rotator, final double posX, final double posY, final double posZ, final float partialTicks) {
        if (entity != null) {
            GlStateManager.func_179094_E();
            final float f = 0.53125f / Math.max(entity.field_70130_N, entity.field_70131_O);
            GlStateManager.func_179109_b(0.0f, 0.4f, 0.0f);
            GlStateManager.func_179114_b(rotator.getActualRotation(partialTicks), 0.0f, 1.0f, 0.0f);
            GlStateManager.func_179109_b(0.0f, -0.2f, 0.0f);
            GlStateManager.func_179114_b(-30.0f, 1.0f, 0.0f, 0.0f);
            GlStateManager.func_179152_a(f, f, f);
            entity.func_70012_b(posX, posY, posZ, 0.0f, 0.0f);
            Minecraft.func_71410_x().func_175598_ae().func_188391_a(entity, 0.0, 0.0, 0.0, 0.0f, partialTicks, false);
            GlStateManager.func_179121_F();
        }
    }
}
