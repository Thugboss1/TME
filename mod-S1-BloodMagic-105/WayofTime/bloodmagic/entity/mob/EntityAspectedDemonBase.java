// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.mob;

import net.minecraft.entity.EntityLivingBase;
import com.google.common.base.Predicate;
import net.minecraft.network.datasync.DataSerializer;
import net.minecraft.network.datasync.EntityDataManager;
import WayofTime.bloodmagic.gson.Serializers;
import java.util.Locale;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.world.World;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.network.datasync.DataParameter;

public abstract class EntityAspectedDemonBase extends EntityDemonBase
{
    protected static final DataParameter<EnumDemonWillType> TYPE;
    
    public EntityAspectedDemonBase(final World worldIn) {
        super(worldIn);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityAspectedDemonBase.TYPE, (Object)EnumDemonWillType.DEFAULT);
    }
    
    public double getMeleeResist() {
        return 0.0;
    }
    
    public double getProjectileResist() {
        return 0.0;
    }
    
    public double getMagicResist() {
        return 0.0;
    }
    
    public double getBaseHP(final EnumDemonWillType type) {
        double baseHP = 40.0;
        switch (type) {
            case DEFAULT: {}
            case CORROSIVE: {}
            case VENGEFUL: {
                baseHP *= 0.8;
                break;
            }
            case STEADFAST: {
                baseHP *= 1.25;
                break;
            }
        }
        return baseHP;
    }
    
    public double getBaseMeleeDamage(final EnumDemonWillType type) {
        double baseDamage = 8.0;
        switch (type) {
            case CORROSIVE: {
                baseDamage *= 0.8;
                break;
            }
            case DESTRUCTIVE: {
                baseDamage *= 1.5;
                break;
            }
            case VENGEFUL: {
                baseDamage *= 0.8;
                break;
            }
            case STEADFAST: {
                baseDamage *= 0.6;
                break;
            }
        }
        return baseDamage;
    }
    
    public double getBaseSpeed(final EnumDemonWillType type) {
        double baseSpeed = 0.27;
        switch (type) {
            case DEFAULT: {}
            case CORROSIVE: {}
            case VENGEFUL: {
                baseSpeed *= 1.3;
                break;
            }
        }
        return baseSpeed;
    }
    
    public double getBaseSprintModifier(final EnumDemonWillType type) {
        double baseSprint = 1.0;
        switch (type) {
            case DEFAULT: {}
            case CORROSIVE: {}
            case VENGEFUL: {
                baseSprint *= 1.2;
                break;
            }
        }
        return baseSprint;
    }
    
    public double getBaseKnockbackResist(final EnumDemonWillType type) {
        double baseKnockback = 0.0;
        switch (type) {
            case DEFAULT: {}
            case CORROSIVE: {}
            case DESTRUCTIVE: {}
            case STEADFAST: {
                baseKnockback += 0.35;
                break;
            }
        }
        return baseKnockback;
    }
    
    public void applyEntityAttributes(final EnumDemonWillType type) {
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(this.getBaseHP(type));
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(this.getBaseSpeed(type));
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(this.getBaseMeleeDamage(type));
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(this.getBaseKnockbackResist(type));
    }
    
    @Override
    public boolean func_70097_a(final DamageSource source, final float amount) {
        if (this.func_180431_b(source)) {
            return false;
        }
        float newAmount = amount;
        if (source.func_76352_a()) {
            newAmount *= (float)MathHelper.func_151237_a(1.0 - this.getProjectileResist(), 0.0, 1.0);
        }
        else {
            newAmount *= (float)MathHelper.func_151237_a(1.0 - this.getMeleeResist(), 0.0, 1.0);
        }
        if (source.func_82725_o()) {
            newAmount *= (float)MathHelper.func_151237_a(1.0 - this.getMagicResist(), 0.0, 1.0);
        }
        return super.func_70097_a(source, newAmount);
    }
    
    public EnumDemonWillType getType() {
        return (EnumDemonWillType)this.field_70180_af.func_187225_a((DataParameter)EntityAspectedDemonBase.TYPE);
    }
    
    public void setType(final EnumDemonWillType type) {
        this.field_70180_af.func_187227_b((DataParameter)EntityAspectedDemonBase.TYPE, (Object)type);
        this.applyEntityAttributes(type);
        this.setCombatTask();
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound tag) {
        super.func_70014_b(tag);
        tag.func_74778_a("demonWillType", this.getType().toString());
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound tag) {
        super.func_70037_a(tag);
        if (!tag.func_74764_b("demonWillType")) {
            this.setType(EnumDemonWillType.DEFAULT);
        }
        else {
            this.setType(EnumDemonWillType.valueOf(tag.func_74779_i("demonWillType").toUpperCase(Locale.ENGLISH)));
        }
    }
    
    static {
        TYPE = EntityDataManager.func_187226_a((Class)EntityAspectedDemonBase.class, (DataSerializer)Serializers.WILL_TYPE_SERIALIZER);
    }
    
    public static class WillTypePredicate implements Predicate<EntityLivingBase>
    {
        private final EnumDemonWillType type;
        
        public WillTypePredicate(final EnumDemonWillType type) {
            this.type = type;
        }
        
        public boolean apply(final EntityLivingBase input) {
            return input instanceof EntityAspectedDemonBase && ((EntityAspectedDemonBase)input).getType() == this.type;
        }
    }
    
    public class TeamAttackPredicate implements Predicate<EntityLivingBase>
    {
        private final EntityAspectedDemonBase demon;
        
        public TeamAttackPredicate(final EntityAspectedDemonBase demon) {
            this.demon = demon;
        }
        
        public boolean apply(final EntityLivingBase input) {
            return (!(input instanceof EntityAspectedDemonBase) || ((EntityAspectedDemonBase)input).getType() != this.demon.getType()) && input != null;
        }
    }
}
