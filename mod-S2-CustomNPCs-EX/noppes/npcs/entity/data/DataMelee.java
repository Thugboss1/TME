// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.entity.data;

import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.nbt.NBTTagCompound;
import noppes.npcs.entity.EntityNPCInterface;
import noppes.npcs.api.entity.data.INPCMelee;

public class DataMelee implements INPCMelee
{
    private EntityNPCInterface npc;
    private int attackStrength;
    private int attackSpeed;
    private int attackRange;
    private int knockback;
    private int potionType;
    private int potionDuration;
    private int potionAmp;
    
    public DataMelee(final EntityNPCInterface npc) {
        this.attackStrength = 5;
        this.attackSpeed = 20;
        this.attackRange = 2;
        this.knockback = 0;
        this.potionType = 0;
        this.potionDuration = 5;
        this.potionAmp = 0;
        this.npc = npc;
    }
    
    public void readFromNBT(final NBTTagCompound compound) {
        this.attackSpeed = compound.func_74762_e("AttackSpeed");
        this.setStrength(compound.func_74762_e("AttackStrenght"));
        this.attackRange = compound.func_74762_e("AttackRange");
        this.knockback = compound.func_74762_e("KnockBack");
        this.potionType = compound.func_74762_e("PotionEffect");
        this.potionDuration = compound.func_74762_e("PotionDuration");
        this.potionAmp = compound.func_74762_e("PotionAmp");
    }
    
    public NBTTagCompound writeToNBT(final NBTTagCompound compound) {
        compound.func_74768_a("AttackStrenght", this.attackStrength);
        compound.func_74768_a("AttackSpeed", this.attackSpeed);
        compound.func_74768_a("AttackRange", this.attackRange);
        compound.func_74768_a("KnockBack", this.knockback);
        compound.func_74768_a("PotionEffect", this.potionType);
        compound.func_74768_a("PotionDuration", this.potionDuration);
        compound.func_74768_a("PotionAmp", this.potionAmp);
        return compound;
    }
    
    @Override
    public int getStrength() {
        return this.attackStrength;
    }
    
    @Override
    public void setStrength(final int strength) {
        this.attackStrength = strength;
        this.npc.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a((double)this.attackStrength);
    }
    
    @Override
    public int getDelay() {
        return this.attackSpeed;
    }
    
    @Override
    public void setDelay(final int speed) {
        this.attackSpeed = speed;
    }
    
    @Override
    public int getRange() {
        return this.attackRange;
    }
    
    @Override
    public void setRange(final int range) {
        this.attackRange = range;
    }
    
    @Override
    public int getKnockback() {
        return this.knockback;
    }
    
    @Override
    public void setKnockback(final int knockback) {
        this.knockback = knockback;
    }
    
    @Override
    public int getEffectType() {
        return this.potionType;
    }
    
    @Override
    public int getEffectTime() {
        return this.potionDuration;
    }
    
    @Override
    public int getEffectStrength() {
        return this.potionAmp;
    }
    
    @Override
    public void setEffect(final int type, final int strength, final int time) {
        this.potionType = type;
        this.potionDuration = time;
        this.potionAmp = strength;
    }
}
