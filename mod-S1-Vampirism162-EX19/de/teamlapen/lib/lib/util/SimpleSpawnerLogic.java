// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.lib.lib.util;

import net.minecraft.entity.EntityLiving;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import java.util.Collections;
import net.minecraft.entity.EntityList;
import net.minecraft.util.StringUtils;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EnumCreatureType;
import javax.annotation.Nullable;
import net.minecraft.util.ResourceLocation;

public abstract class SimpleSpawnerLogic
{
    private static final int MOB_COUNT_DIV;
    @Nullable
    private ResourceLocation entityName;
    private int minSpawnDelay;
    private int maxSpawnDelay;
    private int activateRange;
    private int spawnCount;
    private int maxNearbyEntities;
    private int spawnRange;
    private int spawnDelay;
    private int spawnedToday;
    private long spawnedLast;
    private boolean flag;
    private EnumCreatureType limitType;
    
    public SimpleSpawnerLogic() {
        this.entityName = null;
        this.minSpawnDelay = 200;
        this.maxSpawnDelay = 800;
        this.activateRange = 16;
        this.spawnCount = 1;
        this.maxNearbyEntities = 4;
        this.spawnRange = 4;
        this.spawnDelay = 20;
        this.spawnedToday = 0;
        this.spawnedLast = 0L;
        this.flag = true;
    }
    
    @Nullable
    public ResourceLocation getEntityName() {
        return this.entityName;
    }
    
    public void setEntityName(@Nullable final ResourceLocation entityName) {
        this.entityName = entityName;
    }
    
    public abstract BlockPos getSpawnerPosition();
    
    public abstract World getSpawnerWorld();
    
    public boolean isActivated() {
        if (this.entityName == null) {
            return false;
        }
        final BlockPos blockpos = this.getSpawnerPosition();
        return this.getSpawnerWorld().func_175636_b(blockpos.func_177958_n() + 0.5, blockpos.func_177956_o() + 0.5, blockpos.func_177952_p() + 0.5, (double)this.activateRange);
    }
    
    public void readFromNbt(final NBTTagCompound nbt) {
        if (nbt.func_74764_b("entity_name")) {
            final String n = nbt.func_74779_i("entity_name");
            if (n.contains("vampirism.")) {
                this.entityName = new ResourceLocation("vampirism", n.replace("vampirism.", ""));
            }
            else {
                this.entityName = null;
            }
        }
        else {
            final String s = nbt.func_74779_i("id");
            this.entityName = (StringUtils.func_151246_b(s) ? null : new ResourceLocation(s));
        }
        this.minSpawnDelay = nbt.func_74762_e("min_delay");
        this.maxSpawnDelay = nbt.func_74762_e("max_delay");
        this.maxNearbyEntities = nbt.func_74762_e("max_nearby");
        this.spawnDelay = nbt.func_74762_e("delay");
        this.activateRange = nbt.func_74762_e("activate_range");
        this.spawnRange = nbt.func_74762_e("spawn_range");
        this.spawnCount = nbt.func_74762_e("spawn_count");
        this.spawnedToday = nbt.func_74762_e("spawned_today");
        this.spawnedLast = nbt.func_74763_f("spawned_last");
        this.flag = nbt.func_74767_n("spawner_flag");
    }
    
    public void setActivateRange(final int activateRange) {
        this.activateRange = activateRange;
    }
    
    public boolean setDelayToMin(final int p_98268_1_) {
        if (p_98268_1_ == 1 && this.getSpawnerWorld().field_72995_K) {
            this.spawnDelay = this.minSpawnDelay;
            return true;
        }
        return false;
    }
    
    public void setLimitTotalEntities(final EnumCreatureType creatureType) {
        this.limitType = creatureType;
    }
    
    public void setMaxNearbyEntities(final int maxNearbyEntities) {
        this.maxNearbyEntities = maxNearbyEntities;
    }
    
    public void setMaxSpawnDelay(final int maxSpawnDelay) {
        this.maxSpawnDelay = maxSpawnDelay;
    }
    
    public void setMinSpawnDelay(final int minSpawnDelay) {
        this.minSpawnDelay = minSpawnDelay;
    }
    
    public void setSpawnCount(final int spawnCount) {
        this.spawnCount = spawnCount;
    }
    
    public void setSpawnRange(final int spawnRange) {
        this.spawnRange = spawnRange;
    }
    
    public void updateSpawner() {
        if (this.isActivated()) {
            final BlockPos blockpos = this.getSpawnerPosition();
            if (!this.getSpawnerWorld().field_72995_K) {
                if (this.spawnDelay == -1) {
                    this.resetTimer();
                }
                if (this.spawnDelay > 0) {
                    --this.spawnDelay;
                    return;
                }
                if (this.getSpawnerWorld().func_82737_E() % 24000L < this.spawnedLast) {
                    this.spawnedToday = 0;
                    this.flag = true;
                }
                if (!this.flag) {
                    return;
                }
                boolean flag1 = false;
                for (int i = 0; i < this.spawnCount; ++i) {
                    final Entity entity = EntityList.func_188429_b(this.getEntityName(), this.getSpawnerWorld());
                    if (entity == null) {
                        break;
                    }
                    final int j = this.getSpawnerWorld().func_72872_a((Class)entity.getClass(), this.getSpawningBox()).size();
                    if (j >= this.maxNearbyEntities) {
                        this.resetTimer();
                        break;
                    }
                    if (this.limitType != null) {
                        int total = this.getSpawnerWorld().countEntities(this.limitType, true);
                        total = total * UtilLib.countPlayerLoadedChunks(this.getSpawnerWorld()) / SimpleSpawnerLogic.MOB_COUNT_DIV;
                        if (total > this.limitType.func_75601_b()) {
                            this.resetTimer();
                            break;
                        }
                    }
                    if (UtilLib.spawnEntityInWorld(this.getSpawnerWorld(), this.getSpawningBox(), entity, 1, Collections.emptyList())) {
                        this.onSpawned(entity);
                        flag1 = true;
                    }
                }
                if (flag1) {
                    this.resetTimer();
                    ++this.spawnedToday;
                    this.spawnedLast = this.getSpawnerWorld().func_82737_E() % 24000L;
                }
            }
        }
    }
    
    public void writeToNbt(final NBTTagCompound nbt) {
        if (this.entityName != null) {
            nbt.func_74778_a("id", this.entityName.toString());
        }
        nbt.func_74768_a("min_delay", this.minSpawnDelay);
        nbt.func_74768_a("max_delay", this.maxSpawnDelay);
        nbt.func_74768_a("max_nearby", this.maxNearbyEntities);
        nbt.func_74768_a("delay", this.spawnDelay);
        nbt.func_74768_a("activate_range", this.activateRange);
        nbt.func_74768_a("spawn_range", this.spawnRange);
        nbt.func_74768_a("spawn_count", this.spawnCount);
        nbt.func_74768_a("spawned_today", this.spawnedToday);
        nbt.func_74772_a("spawned_last", this.spawnedLast);
        nbt.func_74757_a("spawner_flag", this.flag);
    }
    
    protected AxisAlignedBB getSpawningBox() {
        final BlockPos blockpos = this.getSpawnerPosition();
        return new AxisAlignedBB((double)blockpos.func_177958_n(), (double)blockpos.func_177956_o(), (double)blockpos.func_177952_p(), (double)(blockpos.func_177958_n() + 1), (double)(blockpos.func_177956_o() + 1), (double)(blockpos.func_177952_p() + 1)).func_72314_b((double)this.spawnRange, (double)this.spawnRange, (double)this.spawnRange);
    }
    
    protected abstract void onReset();
    
    protected void onSpawned(final Entity e) {
        if (e instanceof EntityLiving) {
            ((EntityLiving)e).func_70656_aK();
        }
    }
    
    private void resetTimer() {
        if (this.maxSpawnDelay <= this.minSpawnDelay) {
            this.spawnDelay = this.minSpawnDelay;
        }
        else {
            final int i = this.maxSpawnDelay - this.minSpawnDelay;
            this.spawnDelay = this.minSpawnDelay + this.getSpawnerWorld().field_73012_v.nextInt(i);
        }
        this.onReset();
    }
    
    public int getSpawnedToday() {
        return this.spawnedToday;
    }
    
    public void setSpawn(final boolean spawn) {
        this.flag = spawn;
    }
    
    static {
        MOB_COUNT_DIV = (int)Math.pow(17.0, 2.0);
    }
}
