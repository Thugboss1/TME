// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.mob;

import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.monster.EntityGhast;
import net.minecraft.entity.monster.EntityCreeper;
import net.minecraft.entity.EntityLivingBase;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import net.minecraft.entity.Entity;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.item.ItemBow;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.monster.EntityIronGolem;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.monster.EntityPigZombie;
import net.minecraft.entity.ai.EntityAIMoveThroughVillage;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.ai.EntityAIWander;
import net.minecraft.entity.ai.EntityAIMoveTowardsRestriction;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import net.minecraft.entity.EntityCreature;
import net.minecraft.world.World;
import net.minecraft.entity.ai.EntityAIAttackMelee;
import WayofTime.bloodmagic.entity.ai.EntityAIAttackRangedBow;

public class EntityCorruptedZombie extends EntityAspectedDemonBase
{
    private final EntityAIAttackRangedBow aiArrowAttack;
    private final EntityAIAttackMelee aiAttackOnCollide;
    private final int attackPriority = 3;
    
    public EntityCorruptedZombie(final World worldIn) {
        super(worldIn);
        this.aiArrowAttack = new EntityAIAttackRangedBow(this, 1.0, 20, 15.0f);
        this.aiAttackOnCollide = new EntityAIAttackMelee((EntityCreature)this, 1.0, false);
        this.func_70105_a(0.6f, 1.95f);
        this.field_70714_bg.func_75776_a(0, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)this.aiAttackOnCollide);
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIMoveTowardsRestriction((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(7, (EntityAIBase)new EntityAIWander((EntityCreature)this, 1.0));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(8, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIMoveThroughVillage((EntityCreature)this, 1.0, false));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, true, new Class[] { EntityPigZombie.class }));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, true));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityVillager.class, false));
        this.field_70715_bh.func_75776_a(3, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityIronGolem.class, true));
        this.setCombatTask();
    }
    
    @Override
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(35.0);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(40.0);
        this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111128_a(6.0);
        this.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111128_a(0.27);
        this.func_110148_a(SharedMonsterAttributes.field_188791_g).func_111128_a(2.0);
    }
    
    @Override
    public void setCombatTask() {
        if (!this.func_130014_f_().field_72995_K) {
            this.field_70714_bg.func_85156_a((EntityAIBase)this.aiAttackOnCollide);
            this.field_70714_bg.func_85156_a((EntityAIBase)this.aiArrowAttack);
            final ItemStack itemstack = this.func_184614_ca();
            if (!itemstack.func_190926_b() && itemstack.func_77973_b() instanceof ItemBow) {
                int i = 20;
                if (this.func_130014_f_().func_175659_aa() != EnumDifficulty.HARD) {
                    i = 40;
                }
                this.aiArrowAttack.setAttackCooldown(i);
                this.field_70714_bg.func_75776_a(3, (EntityAIBase)this.aiArrowAttack);
            }
            else {
                this.field_70714_bg.func_75776_a(3, (EntityAIBase)this.aiAttackOnCollide);
            }
        }
    }
    
    @Override
    public boolean func_70097_a(final DamageSource source, final float amount) {
        return !this.func_180431_b(source) && super.func_70097_a(source, amount);
    }
    
    @Override
    public boolean func_70652_k(final Entity attackedEntity) {
        final boolean flag = super.func_70652_k(attackedEntity);
        return flag;
    }
    
    public double absorbWillFromAuraToHeal(double toHeal) {
        if (this.func_130014_f_().field_72995_K) {
            return 0.0;
        }
        final double healthMissing = this.func_110138_aP() - this.func_110143_aJ();
        if (healthMissing <= 0.0) {
            return 0.0;
        }
        final double will = WorldDemonWillHandler.getCurrentWill(this.func_130014_f_(), this.func_180425_c(), this.getType());
        toHeal = Math.min(healthMissing, Math.min(toHeal, will / this.getWillToHealth()));
        if (toHeal > 0.0) {
            this.func_70691_i((float)toHeal);
            return WorldDemonWillHandler.drainWill(this.func_130014_f_(), this.func_180425_c(), this.getType(), toHeal * this.getWillToHealth(), true);
        }
        return 0.0;
    }
    
    public double getWillToHealth() {
        return 2.0;
    }
    
    @Override
    protected boolean func_70692_ba() {
        return !this.isTamed() && super.func_70692_ba();
    }
    
    public void func_70071_h_() {
        if (!this.func_130014_f_().field_72995_K && this.field_70173_aa % 20 == 0) {
            this.absorbWillFromAuraToHeal(2.0);
        }
        super.func_70071_h_();
    }
    
    @Override
    public boolean shouldAttackEntity(final EntityLivingBase attacker, final EntityLivingBase owner) {
        return !(attacker instanceof EntityCreeper) && !(attacker instanceof EntityGhast) && super.shouldAttackEntity(attacker, owner);
    }
    
    protected float func_70647_i() {
        return super.func_70647_i() * 0.5f;
    }
    
    @Override
    protected SoundEvent func_184639_G() {
        return SoundEvents.field_187899_gZ;
    }
    
    @Override
    protected SoundEvent getHurtSound() {
        return SoundEvents.field_187934_hh;
    }
    
    @Override
    protected SoundEvent func_184615_bR() {
        return SoundEvents.field_187930_hd;
    }
    
    @Override
    protected void func_180429_a(final BlockPos pos, final Block block) {
        this.func_184185_a(SoundEvents.field_187939_hm, 0.15f, 1.0f);
    }
    
    @Override
    protected float func_70599_aP() {
        return 0.4f;
    }
}
