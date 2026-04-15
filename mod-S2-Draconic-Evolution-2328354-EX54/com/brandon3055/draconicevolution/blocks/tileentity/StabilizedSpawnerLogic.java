// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.Blocks;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.WeightedSpawnerEntity;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import com.brandon3055.brandonscore.lib.datamanager.ManagedShort;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.chunk.storage.AnvilChunkLoader;
import com.brandon3055.draconicevolution.handlers.DEEventHandler;
import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.EnumParticleTypes;
import javax.annotation.Nullable;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.ResourceLocation;
import net.minecraft.tileentity.MobSpawnerBaseLogic;

public class StabilizedSpawnerLogic extends MobSpawnerBaseLogic
{
    private TileStabilizedSpawner tile;
    private double mobRotation;
    private double prevMobRotation;
    private int spawnRange;
    
    public StabilizedSpawnerLogic(final TileStabilizedSpawner tile) {
        this.spawnRange = 4;
        this.tile = tile;
    }
    
    @Nullable
    public ResourceLocation func_190895_g() {
        return new ResourceLocation(DEFeatures.mobSoul.getEntityString(this.tile.mobSoul.value));
    }
    
    public void func_190894_a(@Nullable final ResourceLocation id) {
    }
    
    public void func_98278_g() {
        if (!this.func_98279_f()) {
            this.prevMobRotation = this.mobRotation;
        }
        else {
            final BlockPos blockpos = this.func_177221_b();
            if (this.func_98271_a().field_72995_K) {
                final double d3 = blockpos.func_177958_n() + this.func_98271_a().field_73012_v.nextFloat();
                final double d4 = blockpos.func_177956_o() + this.func_98271_a().field_73012_v.nextFloat();
                final double d5 = blockpos.func_177952_p() + this.func_98271_a().field_73012_v.nextFloat();
                this.func_98271_a().func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d3, d4, d5, 0.0, 0.0, 0.0, new int[0]);
                this.func_98271_a().func_175688_a(EnumParticleTypes.FLAME, d3, d4, d5, 0.0, 0.0, 0.0, new int[0]);
                if (this.tile.spawnDelay.value > 0) {
                    final ManagedShort spawnDelay = this.tile.spawnDelay;
                    --spawnDelay.value;
                }
                this.prevMobRotation = this.mobRotation;
                this.mobRotation = (this.mobRotation + 1000.0f / (this.tile.spawnDelay.value + 200.0f)) % 360.0;
            }
            else {
                if (this.tile.spawnDelay.value == -1) {
                    this.resetTimer();
                }
                if (this.tile.spawnDelay.value > 0) {
                    final ManagedShort spawnDelay2 = this.tile.spawnDelay;
                    --spawnDelay2.value;
                    return;
                }
                final TileStabilizedSpawner.SpawnerTier tier = (TileStabilizedSpawner.SpawnerTier)this.tile.spawnerTier.value;
                boolean flag = false;
                int successCount = 0;
                for (int i = 0; i < tier.getSpawnCount() + tier.ordinal() + 3; ++i) {
                    final World world = this.func_98271_a();
                    final Entity entity = DEFeatures.mobSoul.createEntity(world, this.tile.mobSoul.value);
                    do {
                        final double spawnX = blockpos.func_177958_n() + (world.field_73012_v.nextDouble() - world.field_73012_v.nextDouble()) * this.spawnRange + 0.5;
                        final double spawnY = blockpos.func_177956_o() + world.field_73012_v.nextInt(3) - 1;
                        final double spawnZ = blockpos.func_177952_p() + (world.field_73012_v.nextDouble() - world.field_73012_v.nextDouble()) * this.spawnRange + 0.5;
                        entity.func_70080_a(spawnX, spawnY, spawnZ, 0.0f, 0.0f);
                    } while (entity.func_180425_c().func_177958_n() == this.tile.func_174877_v().func_177958_n() && entity.func_180425_c().func_177952_p() == this.tile.func_174877_v().func_177952_p());
                    final int nearbyCount = world.func_72872_a((Class)entity.getClass(), new AxisAlignedBB((double)blockpos.func_177958_n(), (double)blockpos.func_177956_o(), (double)blockpos.func_177952_p(), (double)(blockpos.func_177958_n() + 1), (double)(blockpos.func_177956_o() + 1), (double)(blockpos.func_177952_p() + 1)).func_186662_g((double)this.spawnRange)).size();
                    if (nearbyCount >= tier.getMaxCluster()) {
                        this.resetTimer();
                        return;
                    }
                    final EntityLiving entityliving = (entity instanceof EntityLiving) ? entity : null;
                    entity.func_70012_b(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, world.field_73012_v.nextFloat() * 360.0f, 0.0f);
                    if (entityliving == null || this.canEntitySpawnSpawner(entityliving, this.func_98271_a(), (float)entity.field_70165_t, (float)entity.field_70163_u, (float)entity.field_70161_v, this)) {
                        if (!tier.requiresPlayer() && entity instanceof EntityLiving) {
                            ((EntityLiving)entity).func_110163_bv();
                            entity.getEntityData().func_74772_a("DESpawnedMob", System.currentTimeMillis());
                            DEEventHandler.onMobSpawnedBySpawner((EntityLiving)entity);
                        }
                        AnvilChunkLoader.func_186052_a(entity, world);
                        world.func_175718_b(2004, blockpos, 0);
                        if (entityliving != null) {
                            entityliving.func_70656_aK();
                            if (tier == TileStabilizedSpawner.SpawnerTier.CHAOTIC) {
                                final double velocity = 2.5;
                                entity.field_70159_w = (world.field_73012_v.nextDouble() - 0.5) * velocity;
                                entity.field_70181_x = world.field_73012_v.nextDouble() * velocity;
                                entity.field_70179_y = (world.field_73012_v.nextDouble() - 0.5) * velocity;
                            }
                        }
                        flag = true;
                        ++successCount;
                    }
                    if (successCount >= tier.getSpawnCount()) {
                        break;
                    }
                }
                if (flag) {
                    this.resetTimer();
                }
            }
        }
    }
    
    public boolean canEntitySpawnSpawner(final EntityLiving entity, final World world, final float x, final float y, final float z, final MobSpawnerBaseLogic spawner) {
        final Event.Result result = ForgeEventFactory.canEntitySpawn(entity, world, x, y, z, spawner);
        if (result == Event.Result.DEFAULT) {
            return (((TileStabilizedSpawner.SpawnerTier)this.tile.spawnerTier.value).ignoreSpawnReq() || entity.func_70601_bi()) && entity.func_70058_J();
        }
        return result == Event.Result.ALLOW;
    }
    
    private void resetTimer() {
        final TileStabilizedSpawner.SpawnerTier tier = (TileStabilizedSpawner.SpawnerTier)this.tile.spawnerTier.value;
        if (tier.getMaxDelay() <= tier.getMinDelay()) {
            this.tile.spawnDelay.value = (short)tier.getMinDelay();
        }
        else {
            final int i = tier.getMaxDelay() - tier.getMinDelay();
            this.tile.spawnDelay.value = (short)(tier.getMinDelay() + this.func_98271_a().field_73012_v.nextInt(i));
        }
        this.func_98267_a(1);
    }
    
    public boolean func_98268_b(final int delay) {
        return false;
    }
    
    public Entity func_184994_d() {
        return this.tile.getRenderEntity();
    }
    
    public void func_184993_a(final WeightedSpawnerEntity p_184993_1_) {
    }
    
    @SideOnly(Side.CLIENT)
    public double func_177222_d() {
        return this.mobRotation;
    }
    
    @SideOnly(Side.CLIENT)
    public double func_177223_e() {
        return this.prevMobRotation;
    }
    
    @Nullable
    public Entity getSpawnerEntity() {
        return super.getSpawnerEntity();
    }
    
    public boolean func_98279_f() {
        return this.tile.isActive();
    }
    
    public void func_98267_a(final int id) {
        this.tile.func_145831_w().func_175641_c(this.tile.func_174877_v(), Blocks.field_150474_ac, id, 0);
    }
    
    public World func_98271_a() {
        return this.tile.func_145831_w();
    }
    
    public BlockPos func_177221_b() {
        return this.tile.func_174877_v();
    }
    
    public NBTTagCompound func_189530_b(final NBTTagCompound p_189530_1_) {
        return p_189530_1_;
    }
    
    public void func_98270_a(final NBTTagCompound nbt) {
    }
}
