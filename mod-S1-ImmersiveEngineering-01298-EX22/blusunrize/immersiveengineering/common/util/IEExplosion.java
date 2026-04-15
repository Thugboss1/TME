// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.util;

import blusunrize.immersiveengineering.common.EventHandler;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import java.util.Set;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.enchantment.EnchantmentProtection;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.util.math.Vec3d;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.math.AxisAlignedBB;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;
import java.util.Collection;
import com.google.common.collect.Sets;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.world.Explosion;

public class IEExplosion extends Explosion
{
    public float dropChance;
    private int blockDestroyInt;
    public int blocksPerTick;
    public boolean isExplosionFinished;
    
    public IEExplosion(final World world, final Entity igniter, final double x, final double y, final double z, final float size, final boolean isFlaming, final boolean isSmoking) {
        super(world, igniter, x, y, z, size, isFlaming, isSmoking);
        this.dropChance = 1.0f;
        this.blockDestroyInt = 0;
        this.blocksPerTick = 8;
        this.isExplosionFinished = false;
        this.dropChance = 1.0f / this.field_77280_f;
    }
    
    public IEExplosion setDropChance(final float chance) {
        this.dropChance = chance;
        return this;
    }
    
    public void doExplosionTick() {
        final int max = Math.min(this.blockDestroyInt + this.blocksPerTick, this.field_77281_g.size());
        while (this.blockDestroyInt < max) {
            final BlockPos pos = this.field_77281_g.get(this.blockDestroyInt);
            final IBlockState state = this.field_77287_j.func_180495_p(pos);
            final Block block = state.func_177230_c();
            final double d0 = pos.func_177958_n() + Utils.RAND.nextFloat();
            final double d2 = pos.func_177956_o() + Utils.RAND.nextFloat();
            final double d3 = pos.func_177952_p() + Utils.RAND.nextFloat();
            double d4 = d0 - this.field_77284_b;
            double d5 = d2 - this.field_77285_c;
            double d6 = d3 - this.field_77282_d;
            final double d7 = MathHelper.func_76133_a(d4 * d4 + d5 * d5 + d6 * d6);
            d4 /= d7;
            d5 /= d7;
            d6 /= d7;
            double d8 = 0.5 / (d7 / this.field_77280_f + 0.1);
            d8 *= Utils.RAND.nextFloat() * Utils.RAND.nextFloat() + 0.3f;
            d4 *= d8;
            d5 *= d8;
            d6 *= d8;
            this.field_77287_j.func_175688_a(EnumParticleTypes.EXPLOSION_NORMAL, (d0 + this.field_77284_b * 1.0) / 2.0, (d2 + this.field_77285_c * 1.0) / 2.0, (d3 + this.field_77282_d * 1.0) / 2.0, d4, d5, d6, new int[0]);
            this.field_77287_j.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0, d2, d3, d4, d5, d6, new int[0]);
            if (state.func_185904_a() != Material.field_151579_a) {
                if (block.func_149659_a((Explosion)this)) {
                    block.func_180653_a(this.field_77287_j, pos, this.field_77287_j.func_180495_p(pos), this.dropChance, 0);
                }
                block.onBlockExploded(this.field_77287_j, pos, (Explosion)this);
            }
            ++this.blockDestroyInt;
        }
        if (this.blockDestroyInt >= this.field_77281_g.size()) {
            this.isExplosionFinished = true;
        }
    }
    
    public void func_77278_a() {
        final Set<BlockPos> set = Sets.newHashSet();
        final int i = 16;
        for (int j = 0; j < 16; ++j) {
            for (int k = 0; k < 16; ++k) {
                for (int l = 0; l < 16; ++l) {
                    if (j == 0 || j == 15 || k == 0 || k == 15 || l == 0 || l == 15) {
                        double d0 = j / 15.0f * 2.0f - 1.0f;
                        double d2 = k / 15.0f * 2.0f - 1.0f;
                        double d3 = l / 15.0f * 2.0f - 1.0f;
                        final double d4 = Math.sqrt(d0 * d0 + d2 * d2 + d3 * d3);
                        d0 /= d4;
                        d2 /= d4;
                        d3 /= d4;
                        float f = this.field_77280_f * (0.7f + Utils.RAND.nextFloat() * 0.6f);
                        double d5 = this.field_77284_b;
                        double d6 = this.field_77285_c;
                        double d7 = this.field_77282_d;
                        final float f2 = 0.3f;
                        while (f > 0.0f) {
                            final BlockPos blockpos = new BlockPos(d5, d6, d7);
                            final IBlockState iblockstate = this.field_77287_j.func_180495_p(blockpos);
                            if (iblockstate.func_185904_a() != Material.field_151579_a) {
                                final float f3 = (this.field_77283_e != null) ? this.field_77283_e.func_180428_a((Explosion)this, this.field_77287_j, blockpos, iblockstate) : iblockstate.func_177230_c().getExplosionResistance(this.field_77287_j, blockpos, (Entity)null, (Explosion)this);
                                f -= (f3 + 0.3f) * 0.3f;
                            }
                            if (f > 0.0f && (this.field_77283_e == null || this.field_77283_e.func_174816_a((Explosion)this, this.field_77287_j, blockpos, iblockstate, f))) {
                                set.add(blockpos);
                            }
                            d5 += d0 * 0.30000001192092896;
                            d6 += d2 * 0.30000001192092896;
                            d7 += d3 * 0.30000001192092896;
                            f -= 0.22500001f;
                        }
                    }
                }
            }
        }
        this.field_77281_g.addAll(set);
        Collections.sort((List<Object>)this.field_77281_g, (Comparator<? super Object>)new Comparator<BlockPos>() {
            @Override
            public int compare(final BlockPos arg0, final BlockPos arg1) {
                return Double.compare(arg0.func_177954_c(IEExplosion.this.field_77284_b, IEExplosion.this.field_77285_c, IEExplosion.this.field_77282_d), arg1.func_177954_c(IEExplosion.this.field_77284_b, IEExplosion.this.field_77285_c, IEExplosion.this.field_77282_d));
            }
        });
        final float f4 = this.field_77280_f * 2.0f;
        final int k2 = MathHelper.func_76128_c(this.field_77284_b - f4 - 1.0);
        final int l2 = MathHelper.func_76128_c(this.field_77284_b + f4 + 1.0);
        final int i2 = MathHelper.func_76128_c(this.field_77285_c - f4 - 1.0);
        final int i3 = MathHelper.func_76128_c(this.field_77285_c + f4 + 1.0);
        final int j2 = MathHelper.func_76128_c(this.field_77282_d - f4 - 1.0);
        final int j3 = MathHelper.func_76128_c(this.field_77282_d + f4 + 1.0);
        final List<Entity> list = this.field_77287_j.func_72839_b(this.field_77283_e, new AxisAlignedBB((double)k2, (double)i2, (double)j2, (double)l2, (double)i3, (double)j3));
        ForgeEventFactory.onExplosionDetonate(this.field_77287_j, (Explosion)this, (List)list, (double)f4);
        final Vec3d vec3 = new Vec3d(this.field_77284_b, this.field_77285_c, this.field_77282_d);
        for (int k3 = 0; k3 < list.size(); ++k3) {
            final Entity entity = list.get(k3);
            if (!entity.func_180427_aV()) {
                final double d8 = entity.func_70011_f(this.field_77284_b, this.field_77285_c, this.field_77282_d) / f4;
                if (d8 <= 1.0) {
                    double d9 = entity.field_70165_t - this.field_77284_b;
                    double d10 = entity.field_70163_u + entity.func_70047_e() - this.field_77285_c;
                    double d11 = entity.field_70161_v - this.field_77282_d;
                    final double d12 = MathHelper.func_76133_a(d9 * d9 + d10 * d10 + d11 * d11);
                    if (d12 != 0.0) {
                        d9 /= d12;
                        d10 /= d12;
                        d11 /= d12;
                        final double d13 = this.field_77287_j.func_72842_a(vec3, entity.func_174813_aQ());
                        final double d14 = (1.0 - d8) * d13;
                        entity.func_70097_a(DamageSource.func_94539_a((Explosion)this), (float)(int)((d14 * d14 + d14) / 2.0 * 8.0 * f4 + 1.0));
                        final double d15 = (entity instanceof EntityLivingBase) ? EnchantmentProtection.func_92092_a((EntityLivingBase)entity, d14) : d14;
                        final Entity entity2 = entity;
                        entity2.field_70159_w += d9 * d15;
                        final Entity entity3 = entity;
                        entity3.field_70181_x += d10 * d15;
                        final Entity entity4 = entity;
                        entity4.field_70179_y += d11 * d15;
                        if (entity instanceof EntityPlayer && !((EntityPlayer)entity).field_71075_bZ.field_75102_a) {
                            this.field_77288_k.put(entity, new Vec3d(d9 * d14, d10 * d14, d11 * d14));
                        }
                    }
                }
            }
        }
    }
    
    public void func_77279_a(final boolean spawnParticles) {
        this.field_77287_j.func_184134_a(this.field_77284_b, this.field_77285_c, this.field_77282_d, SoundEvents.field_187539_bB, SoundCategory.NEUTRAL, 4.0f, (1.0f + (Utils.RAND.nextFloat() - Utils.RAND.nextFloat()) * 0.2f) * 0.7f, true);
        if (this.field_77280_f >= 2.0f && this.field_82755_b) {
            this.field_77287_j.func_175688_a(EnumParticleTypes.EXPLOSION_HUGE, this.field_77284_b, this.field_77285_c, this.field_77282_d, 1.0, 0.0, 0.0, new int[0]);
        }
        else {
            this.field_77287_j.func_175688_a(EnumParticleTypes.EXPLOSION_LARGE, this.field_77284_b, this.field_77285_c, this.field_77282_d, 1.0, 0.0, 0.0, new int[0]);
        }
        EventHandler.currentExplosions.add(this);
    }
}
