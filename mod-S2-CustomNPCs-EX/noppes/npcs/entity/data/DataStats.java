// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.data;

import noppes.npcs.api.CustomNPCsException;
import noppes.npcs.api.entity.data.INPCRanged;
import noppes.npcs.api.entity.data.INPCMelee;
import noppes.npcs.util.ValueUtil;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.EnumCreatureAttribute;
import noppes.npcs.Resistances;
import noppes.npcs.api.entity.data.INPCStats;

public class DataStats implements INPCStats
{
    public int aggroRange;
    public int maxHealth;
    public int respawnTime;
    public int spawnCycle;
    public boolean hideKilledBody;
    public Resistances resistances;
    public boolean immuneToFire;
    public boolean potionImmune;
    public boolean canDrown;
    public boolean burnInSun;
    public boolean noFallDamage;
    public boolean ignoreCobweb;
    public int healthRegen;
    public int combatRegen;
    public EnumCreatureAttribute creatureType;
    public DataMelee melee;
    public DataRanged ranged;
    private EntityNPCInterface npc;
    
    public DataStats(final EntityNPCInterface npc) {
        this.aggroRange = 16;
        this.maxHealth = 20;
        this.respawnTime = 20;
        this.spawnCycle = 0;
        this.hideKilledBody = false;
        this.resistances = new Resistances();
        this.immuneToFire = false;
        this.potionImmune = false;
        this.canDrown = true;
        this.burnInSun = false;
        this.noFallDamage = false;
        this.ignoreCobweb = false;
        this.healthRegen = 1;
        this.combatRegen = 0;
        this.creatureType = EnumCreatureAttribute.UNDEFINED;
        this.npc = npc;
        this.melee = new DataMelee(npc);
        this.ranged = new DataRanged(npc);
    }
    
    public void readToNBT(final NBTTagCompound compound) {
        this.resistances.readToNBT(compound.func_74775_l("Resistances"));
        this.setMaxHealth(compound.func_74762_e("MaxHealth"));
        this.hideKilledBody = compound.func_74767_n("HideBodyWhenKilled");
        this.aggroRange = compound.func_74762_e("AggroRange");
        this.respawnTime = compound.func_74762_e("RespawnTime");
        this.spawnCycle = compound.func_74762_e("SpawnCycle");
        this.creatureType = EnumCreatureAttribute.values()[compound.func_74762_e("CreatureType")];
        this.healthRegen = compound.func_74762_e("HealthRegen");
        this.combatRegen = compound.func_74762_e("CombatRegen");
        this.immuneToFire = compound.func_74767_n("ImmuneToFire");
        this.potionImmune = compound.func_74767_n("PotionImmune");
        this.canDrown = compound.func_74767_n("CanDrown");
        this.burnInSun = compound.func_74767_n("BurnInSun");
        this.noFallDamage = compound.func_74767_n("NoFallDamage");
        this.npc.setImmuneToFire(this.immuneToFire);
        this.ignoreCobweb = compound.func_74767_n("IgnoreCobweb");
        this.melee.readFromNBT(compound);
        this.ranged.readFromNBT(compound);
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74782_a("Resistances", (NBTBase)this.resistances.writeToNBT());
        compound.func_74768_a("MaxHealth", this.maxHealth);
        compound.func_74768_a("AggroRange", this.aggroRange);
        compound.func_74757_a("HideBodyWhenKilled", this.hideKilledBody);
        compound.func_74768_a("RespawnTime", this.respawnTime);
        compound.func_74768_a("SpawnCycle", this.spawnCycle);
        compound.func_74768_a("CreatureType", this.creatureType.ordinal());
        compound.func_74768_a("HealthRegen", this.healthRegen);
        compound.func_74768_a("CombatRegen", this.combatRegen);
        compound.func_74757_a("ImmuneToFire", this.immuneToFire);
        compound.func_74757_a("PotionImmune", this.potionImmune);
        compound.func_74757_a("CanDrown", this.canDrown);
        compound.func_74757_a("BurnInSun", this.burnInSun);
        compound.func_74757_a("NoFallDamage", this.noFallDamage);
        compound.func_74757_a("IgnoreCobweb", this.ignoreCobweb);
        this.melee.writeToNBT(compound);
        this.ranged.writeToNBT(compound);
        return compound;
    }
    
    @Override
    public void setMaxHealth(final int maxHealth) {
        if (maxHealth == this.maxHealth) {
            return;
        }
        this.maxHealth = maxHealth;
        this.npc.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a((double)maxHealth);
        this.npc.updateClient = true;
    }
    
    @Override
    public int getMaxHealth() {
        return this.maxHealth;
    }
    
    @Override
    public float getResistance(final int type) {
        if (type == 0) {
            return this.resistances.melee;
        }
        if (type == 1) {
            return this.resistances.arrow;
        }
        if (type == 2) {
            return this.resistances.explosion;
        }
        if (type == 3) {
            return this.resistances.knockback;
        }
        return 1.0f;
    }
    
    @Override
    public void setResistance(final int type, float value) {
        value = ValueUtil.correctFloat(value, 0.0f, 2.0f);
        if (type == 0) {
            this.resistances.melee = value;
        }
        else if (type == 1) {
            this.resistances.arrow = value;
        }
        else if (type == 2) {
            this.resistances.explosion = value;
        }
        else if (type == 3) {
            this.resistances.knockback = value;
        }
    }
    
    @Override
    public int getCombatRegen() {
        return this.combatRegen;
    }
    
    @Override
    public void setCombatRegen(final int regen) {
        this.combatRegen = regen;
    }
    
    @Override
    public int getHealthRegen() {
        return this.healthRegen;
    }
    
    @Override
    public void setHealthRegen(final int regen) {
        this.healthRegen = regen;
    }
    
    @Override
    public INPCMelee getMelee() {
        return this.melee;
    }
    
    @Override
    public INPCRanged getRanged() {
        return this.ranged;
    }
    
    @Override
    public boolean getImmune(final int type) {
        if (type == 0) {
            return this.potionImmune;
        }
        if (type == 1) {
            return !this.noFallDamage;
        }
        if (type == 2) {
            return this.burnInSun;
        }
        if (type == 3) {
            return this.immuneToFire;
        }
        if (type == 4) {
            return !this.canDrown;
        }
        if (type == 5) {
            return this.ignoreCobweb;
        }
        throw new CustomNPCsException("Unknown immune type: " + type, new Object[0]);
    }
    
    @Override
    public void setImmune(final int type, final boolean bo) {
        if (type == 0) {
            this.potionImmune = bo;
        }
        else if (type == 1) {
            this.noFallDamage = !bo;
        }
        else if (type == 2) {
            this.burnInSun = bo;
        }
        else if (type == 3) {
            this.npc.setImmuneToFire(bo);
        }
        else if (type == 4) {
            this.canDrown = !bo;
        }
        else {
            if (type != 5) {
                throw new CustomNPCsException("Unknown immune type: " + type, new Object[0]);
            }
            this.ignoreCobweb = bo;
        }
    }
    
    @Override
    public int getCreatureType() {
        return this.creatureType.ordinal();
    }
    
    @Override
    public void setCreatureType(final int type) {
        this.creatureType = EnumCreatureAttribute.values()[type];
    }
    
    @Override
    public int getRespawnType() {
        return this.spawnCycle;
    }
    
    @Override
    public void setRespawnType(final int type) {
        this.spawnCycle = type;
    }
    
    @Override
    public int getRespawnTime() {
        return this.respawnTime;
    }
    
    @Override
    public void setRespawnTime(final int seconds) {
        this.respawnTime = seconds;
    }
    
    @Override
    public boolean getHideDeadBody() {
        return this.hideKilledBody;
    }
    
    @Override
    public void setHideDeadBody(final boolean hide) {
        this.hideKilledBody = hide;
        this.npc.updateClient = true;
    }
    
    @Override
    public int getAggroRange() {
        return this.aggroRange;
    }
    
    @Override
    public void setAggroRange(final int range) {
        this.aggroRange = range;
    }
}
