// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.roles;

import noppes.npcs.api.NpcAPI;
import noppes.npcs.api.entity.IEntityLivingBase;
import noppes.npcs.NoppesUtilServer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import java.util.Iterator;
import net.minecraft.nbt.NBTBase;
import org.apache.commons.lang3.RandomStringUtils;
import java.util.HashMap;
import java.util.ArrayList;
import noppes.npcs.entity.EntityNPCInterface;
import java.util.Map;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.api.entity.data.role.IJobSpawner;

public class JobSpawner extends JobInterface implements IJobSpawner
{
    public NBTTagCompound compound6;
    public NBTTagCompound compound5;
    public NBTTagCompound compound4;
    public NBTTagCompound compound3;
    public NBTTagCompound compound2;
    public NBTTagCompound compound1;
    public String title1;
    public String title2;
    public String title3;
    public String title4;
    public String title5;
    public String title6;
    private int number;
    public List<EntityLivingBase> spawned;
    private Map<String, Long> cooldown;
    private String id;
    public boolean doesntDie;
    public int spawnType;
    public int xOffset;
    public int yOffset;
    public int zOffset;
    private EntityLivingBase target;
    public boolean despawnOnTargetLost;
    
    public JobSpawner(final EntityNPCInterface npc) {
        super(npc);
        this.number = 0;
        this.spawned = new ArrayList<EntityLivingBase>();
        this.cooldown = new HashMap<String, Long>();
        this.id = RandomStringUtils.random(8, true, true);
        this.doesntDie = false;
        this.spawnType = 0;
        this.xOffset = 0;
        this.yOffset = 0;
        this.zOffset = 0;
        this.despawnOnTargetLost = true;
    }
    
    @Override
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        this.saveCompound(this.compound1, "SpawnerNBT1", compound);
        this.saveCompound(this.compound2, "SpawnerNBT2", compound);
        this.saveCompound(this.compound3, "SpawnerNBT3", compound);
        this.saveCompound(this.compound4, "SpawnerNBT4", compound);
        this.saveCompound(this.compound5, "SpawnerNBT5", compound);
        this.saveCompound(this.compound6, "SpawnerNBT6", compound);
        compound.func_74778_a("SpawnerId", this.id);
        compound.func_74757_a("SpawnerDoesntDie", this.doesntDie);
        compound.func_74768_a("SpawnerType", this.spawnType);
        compound.func_74768_a("SpawnerXOffset", this.xOffset);
        compound.func_74768_a("SpawnerYOffset", this.yOffset);
        compound.func_74768_a("SpawnerZOffset", this.zOffset);
        compound.func_74757_a("DespawnOnTargetLost", this.despawnOnTargetLost);
        return compound;
    }
    
    public NBTTagCompound getTitles() {
        final NBTTagCompound compound = new NBTTagCompound();
        compound.func_74778_a("Title1", this.getTitle(this.compound1));
        compound.func_74778_a("Title2", this.getTitle(this.compound2));
        compound.func_74778_a("Title3", this.getTitle(this.compound3));
        compound.func_74778_a("Title4", this.getTitle(this.compound4));
        compound.func_74778_a("Title5", this.getTitle(this.compound5));
        compound.func_74778_a("Title6", this.getTitle(this.compound6));
        return compound;
    }
    
    private String getTitle(final NBTTagCompound compound) {
        if (compound != null && compound.func_74764_b("ClonedName")) {
            return compound.func_74779_i("ClonedName");
        }
        return "gui.selectnpc";
    }
    
    private void saveCompound(final NBTTagCompound save, final String name, final NBTTagCompound compound) {
        if (save != null) {
            compound.func_74782_a(name, (NBTBase)save);
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        this.compound1 = compound.func_74775_l("SpawnerNBT1");
        this.compound2 = compound.func_74775_l("SpawnerNBT2");
        this.compound3 = compound.func_74775_l("SpawnerNBT3");
        this.compound4 = compound.func_74775_l("SpawnerNBT4");
        this.compound5 = compound.func_74775_l("SpawnerNBT5");
        this.compound6 = compound.func_74775_l("SpawnerNBT6");
        this.id = compound.func_74779_i("SpawnerId");
        this.doesntDie = compound.func_74767_n("SpawnerDoesntDie");
        this.spawnType = compound.func_74762_e("SpawnerType");
        this.xOffset = compound.func_74762_e("SpawnerXOffset");
        this.yOffset = compound.func_74762_e("SpawnerYOffset");
        this.zOffset = compound.func_74762_e("SpawnerZOffset");
        this.despawnOnTargetLost = compound.func_74767_n("DespawnOnTargetLost");
    }
    
    public void cleanCompound(final NBTTagCompound compound) {
        compound.func_82580_o("SpawnerNBT1");
        compound.func_82580_o("SpawnerNBT2");
        compound.func_82580_o("SpawnerNBT3");
        compound.func_82580_o("SpawnerNBT4");
        compound.func_82580_o("SpawnerNBT5");
        compound.func_82580_o("SpawnerNBT6");
    }
    
    public void setJobCompound(final int i, final NBTTagCompound compound) {
        if (i == 1) {
            this.compound1 = compound;
        }
        if (i == 2) {
            this.compound2 = compound;
        }
        if (i == 3) {
            this.compound3 = compound;
        }
        if (i == 4) {
            this.compound4 = compound;
        }
        if (i == 5) {
            this.compound5 = compound;
        }
        if (i == 6) {
            this.compound6 = compound;
        }
    }
    
    @Override
    public void aiUpdateTask() {
        if (this.spawned.isEmpty()) {
            if (this.spawnType == 0 && this.spawnEntity(this.number + 1) == null && !this.doesntDie) {
                this.npc.func_70106_y();
            }
            if (this.spawnType == 1) {
                if (this.number >= 6 && !this.doesntDie) {
                    this.npc.func_70106_y();
                }
                else {
                    this.spawnEntity(this.compound1);
                    this.spawnEntity(this.compound2);
                    this.spawnEntity(this.compound3);
                    this.spawnEntity(this.compound4);
                    this.spawnEntity(this.compound5);
                    this.spawnEntity(this.compound6);
                    this.number = 6;
                }
            }
            if (this.spawnType == 2) {
                final ArrayList<NBTTagCompound> list = new ArrayList<NBTTagCompound>();
                if (this.compound1 != null && this.compound1.func_74764_b("id")) {
                    list.add(this.compound1);
                }
                if (this.compound2 != null && this.compound2.func_74764_b("id")) {
                    list.add(this.compound2);
                }
                if (this.compound3 != null && this.compound3.func_74764_b("id")) {
                    list.add(this.compound3);
                }
                if (this.compound4 != null && this.compound4.func_74764_b("id")) {
                    list.add(this.compound4);
                }
                if (this.compound5 != null && this.compound5.func_74764_b("id")) {
                    list.add(this.compound5);
                }
                if (this.compound6 != null && this.compound6.func_74764_b("id")) {
                    list.add(this.compound6);
                }
                if (!list.isEmpty()) {
                    final NBTTagCompound compound = list.get(this.npc.func_70681_au().nextInt(list.size()));
                    this.spawnEntity(compound);
                }
                else if (!this.doesntDie) {
                    this.npc.func_70106_y();
                }
            }
        }
        else {
            this.checkSpawns();
        }
    }
    
    public void checkSpawns() {
        final Iterator<EntityLivingBase> iterator = this.spawned.iterator();
        while (iterator.hasNext()) {
            final EntityLivingBase spawn = iterator.next();
            if (this.shouldDelete(spawn)) {
                spawn.field_70128_L = true;
                iterator.remove();
            }
            else {
                this.checkTarget(spawn);
            }
        }
    }
    
    public void checkTarget(final EntityLivingBase entity) {
        if (entity instanceof EntityLiving) {
            final EntityLiving liv = (EntityLiving)entity;
            if (liv.func_70638_az() == null || this.npc.func_70681_au().nextInt(100) == 1) {
                liv.func_70624_b(this.target);
            }
        }
        else if (entity.func_70643_av() == null || this.npc.func_70681_au().nextInt(100) == 1) {
            entity.func_70604_c(this.target);
        }
    }
    
    public boolean shouldDelete(final EntityLivingBase entity) {
        return !this.npc.isInRange((Entity)entity, 60.0) || entity.field_70128_L || entity.func_110143_aJ() <= 0.0f || (this.despawnOnTargetLost && this.target == null);
    }
    
    private EntityLivingBase getTarget() {
        EntityLivingBase target = this.getTarget((EntityLivingBase)this.npc);
        if (target != null) {
            return target;
        }
        for (final EntityLivingBase entity : this.spawned) {
            target = this.getTarget(entity);
            if (target != null) {
                return target;
            }
        }
        return null;
    }
    
    private EntityLivingBase getTarget(final EntityLivingBase entity) {
        if (entity instanceof EntityLiving) {
            this.target = ((EntityLiving)entity).func_70638_az();
            if (this.target != null && !this.target.field_70128_L && this.target.func_110143_aJ() > 0.0f) {
                return this.target;
            }
        }
        this.target = entity.func_70643_av();
        if (this.target != null && !this.target.field_70128_L && this.target.func_110143_aJ() > 0.0f) {
            return this.target;
        }
        return null;
    }
    
    private boolean isEmpty() {
        return (this.compound1 == null || !this.compound1.func_74764_b("id")) && (this.compound2 == null || !this.compound2.func_74764_b("id")) && (this.compound3 == null || !this.compound3.func_74764_b("id")) && (this.compound4 == null || !this.compound4.func_74764_b("id")) && (this.compound5 == null || !this.compound5.func_74764_b("id")) && (this.compound6 == null || !this.compound6.func_74764_b("id"));
    }
    
    private void setTarget(final EntityLivingBase base, final EntityLivingBase target) {
        if (base instanceof EntityLiving) {
            ((EntityLiving)base).func_70624_b(target);
        }
        else {
            base.func_70604_c(target);
        }
    }
    
    @Override
    public boolean aiShouldExecute() {
        if (this.isEmpty() || this.npc.isKilled()) {
            return false;
        }
        this.target = this.getTarget();
        if (this.npc.func_70681_au().nextInt(30) == 1 && this.spawned.isEmpty()) {
            this.spawned = this.getNearbySpawned();
        }
        if (!this.spawned.isEmpty()) {
            this.checkSpawns();
        }
        return this.target != null;
    }
    
    @Override
    public boolean aiContinueExecute() {
        return this.aiShouldExecute();
    }
    
    @Override
    public void resetTask() {
        this.reset();
    }
    
    @Override
    public void aiStartExecuting() {
        this.number = 0;
        for (final EntityLivingBase entity : this.spawned) {
            final int i = entity.getEntityData().func_74762_e("NpcSpawnerNr");
            if (i > this.number) {
                this.number = i;
            }
            this.setTarget(entity, this.npc.func_70638_az());
        }
    }
    
    @Override
    public void reset() {
        this.number = 0;
        if (this.spawned.isEmpty()) {
            this.spawned = this.getNearbySpawned();
        }
        this.target = null;
        this.checkSpawns();
    }
    
    @Override
    public void killed() {
        this.reset();
    }
    
    private EntityLivingBase spawnEntity(final NBTTagCompound compound) {
        if (compound == null || !compound.func_74764_b("id")) {
            return null;
        }
        final double x = this.npc.field_70165_t + this.xOffset - 0.5 + this.npc.func_70681_au().nextFloat();
        final double y = this.npc.field_70163_u + this.yOffset;
        final double z = this.npc.field_70161_v + this.zOffset - 0.5 + this.npc.func_70681_au().nextFloat();
        final Entity entity = NoppesUtilServer.spawnClone(compound, x, y, z, this.npc.field_70170_p);
        if (entity == null || !(entity instanceof EntityLivingBase)) {
            return null;
        }
        final EntityLivingBase living = (EntityLivingBase)entity;
        living.getEntityData().func_74778_a("NpcSpawnerId", this.id);
        living.getEntityData().func_74768_a("NpcSpawnerNr", this.number);
        this.setTarget(living, this.npc.func_70638_az());
        living.func_70107_b(x, y, z);
        if (living instanceof EntityNPCInterface) {
            final EntityNPCInterface snpc = (EntityNPCInterface)living;
            snpc.stats.spawnCycle = 4;
            snpc.stats.respawnTime = 0;
            snpc.ais.returnToStart = false;
        }
        this.spawned.add(living);
        return living;
    }
    
    private NBTTagCompound getCompound(final int i) {
        if (i <= 1 && this.compound1 != null && this.compound1.func_74764_b("id")) {
            this.number = 1;
            return this.compound1;
        }
        if (i <= 2 && this.compound2 != null && this.compound2.func_74764_b("id")) {
            this.number = 2;
            return this.compound2;
        }
        if (i <= 3 && this.compound3 != null && this.compound3.func_74764_b("id")) {
            this.number = 3;
            return this.compound3;
        }
        if (i <= 4 && this.compound4 != null && this.compound4.func_74764_b("id")) {
            this.number = 4;
            return this.compound4;
        }
        if (i <= 5 && this.compound5 != null && this.compound5.func_74764_b("id")) {
            this.number = 5;
            return this.compound5;
        }
        if (i <= 6 && this.compound6 != null && this.compound6.func_74764_b("id")) {
            this.number = 6;
            return this.compound6;
        }
        return null;
    }
    
    private List<EntityLivingBase> getNearbySpawned() {
        final List<EntityLivingBase> spawnList = new ArrayList<EntityLivingBase>();
        final List<EntityLivingBase> list = this.npc.field_70170_p.func_72872_a((Class)EntityLivingBase.class, this.npc.func_174813_aQ().func_72314_b(40.0, 40.0, 40.0));
        for (final EntityLivingBase entity : list) {
            if (entity.getEntityData().func_74779_i("NpcSpawnerId").equals(this.id) && !entity.field_70128_L) {
                spawnList.add(entity);
            }
        }
        return spawnList;
    }
    
    public boolean isOnCooldown(final String name) {
        if (!this.cooldown.containsKey(name)) {
            return false;
        }
        final long time = this.cooldown.get(name);
        return System.currentTimeMillis() < time + 1200000L;
    }
    
    public boolean hasPixelmon() {
        return this.compound1 != null && this.compound1.func_74779_i("id").equals("pixelmontainer");
    }
    
    @Override
    public IEntityLivingBase spawnEntity(final int i) {
        final NBTTagCompound compound = this.getCompound(i + 1);
        if (compound == null) {
            return null;
        }
        final EntityLivingBase base = this.spawnEntity(compound);
        if (base == null) {
            return null;
        }
        return (IEntityLivingBase)NpcAPI.Instance().getIEntity((Entity)base);
    }
    
    @Override
    public void removeAllSpawned() {
        for (final EntityLivingBase entity : this.spawned) {
            entity.field_70128_L = true;
        }
        this.spawned = new ArrayList<EntityLivingBase>();
    }
}
