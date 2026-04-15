// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.mob;

import net.minecraft.entity.ai.EntityAIAttackMelee;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.init.MobEffects;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.EnumCreatureAttribute;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.init.SoundEvents;
import net.minecraft.util.SoundEvent;
import net.minecraft.pathfinding.PathNavigateClimber;
import net.minecraft.pathfinding.PathNavigate;
import com.google.common.base.Predicate;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import net.minecraft.entity.ai.EntityAIHurtByTarget;
import net.minecraft.entity.ai.EntityAILookIdle;
import net.minecraft.entity.ai.EntityAIWatchClosest;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIWander;
import WayofTime.bloodmagic.entity.ai.EntityAIPickUpAlly;
import net.minecraft.entity.ai.EntityAILeapAtTarget;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAISwimming;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;

public class EntityCorruptedSpider extends EntityAspectedDemonBase
{
    private static final DataParameter<Byte> CLIMBING;
    
    public EntityCorruptedSpider(final World world) {
        this(world, EnumDemonWillType.DEFAULT);
    }
    
    public EntityCorruptedSpider(final World world, final EnumDemonWillType type) {
        super(world);
        this.func_70105_a(1.4f, 0.9f);
        this.setType(type);
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new EntityAISwimming((EntityLiving)this));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAILeapAtTarget((EntityLiving)this, 0.4f));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new EntityAIPickUpAlly(this, 1.0, true));
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new AISpiderAttack(this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new EntityAIWander((EntityCreature)this, 0.8));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAIWatchClosest((EntityLiving)this, (Class)EntityPlayer.class, 8.0f));
        this.field_70714_bg.func_75776_a(6, (EntityAIBase)new EntityAILookIdle((EntityLiving)this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIHurtByTarget((EntityCreature)this, false, new Class[0]));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityPlayer.class, true));
        this.field_70715_bh.func_75776_a(2, (EntityAIBase)new EntityAINearestAttackableTarget((EntityCreature)this, (Class)EntityLivingBase.class, 10, true, false, (Predicate)new TeamAttackPredicate(this)));
    }
    
    @Override
    public double getBaseHP(final EnumDemonWillType type) {
        return super.getBaseHP(type);
    }
    
    @Override
    public double getBaseMeleeDamage(final EnumDemonWillType type) {
        return super.getBaseMeleeDamage(type);
    }
    
    @Override
    public double getBaseSpeed(final EnumDemonWillType type) {
        return super.getBaseSpeed(type);
    }
    
    @Override
    public double getBaseSprintModifier(final EnumDemonWillType type) {
        return super.getBaseSprintModifier(type);
    }
    
    @Override
    public double getBaseKnockbackResist(final EnumDemonWillType type) {
        return super.getBaseKnockbackResist(type);
    }
    
    public double func_70042_X() {
        return this.field_70131_O * 0.5f;
    }
    
    protected PathNavigate func_175447_b(final World worldIn) {
        return (PathNavigate)new PathNavigateClimber((EntityLiving)this, worldIn);
    }
    
    @Override
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityCorruptedSpider.CLIMBING, (Object)0);
    }
    
    public void func_70071_h_() {
        super.func_70071_h_();
        if (!this.func_130014_f_().field_72995_K) {
            this.setBesideClimbableBlock(this.field_70123_F);
        }
    }
    
    @Override
    protected SoundEvent func_184639_G() {
        return SoundEvents.field_187817_fK;
    }
    
    @Override
    protected SoundEvent getHurtSound() {
        return SoundEvents.field_187821_fM;
    }
    
    @Override
    protected SoundEvent func_184615_bR() {
        return SoundEvents.field_187819_fL;
    }
    
    protected float func_70647_i() {
        return super.func_70647_i() * 0.5f;
    }
    
    @Override
    protected void func_180429_a(final BlockPos pos, final Block blockIn) {
        this.func_184185_a(SoundEvents.field_187823_fN, 0.15f, 1.0f);
    }
    
    public boolean func_70617_f_() {
        return this.isBesideClimbableBlock();
    }
    
    public void func_70110_aj() {
    }
    
    public EnumCreatureAttribute func_70668_bt() {
        return EnumCreatureAttribute.ARTHROPOD;
    }
    
    @Override
    public boolean func_70687_e(final PotionEffect potioneffectIn) {
        return potioneffectIn.func_188419_a() != MobEffects.field_76436_u && super.func_70687_e(potioneffectIn);
    }
    
    public boolean isBesideClimbableBlock() {
        return ((byte)this.field_70180_af.func_187225_a((DataParameter)EntityCorruptedSpider.CLIMBING) & 0x1) != 0x0;
    }
    
    public void setBesideClimbableBlock(final boolean climbing) {
        byte b0 = (byte)this.field_70180_af.func_187225_a((DataParameter)EntityCorruptedSpider.CLIMBING);
        if (climbing) {
            b0 |= 0x1;
        }
        else {
            b0 &= 0xFFFFFFFE;
        }
        this.field_70180_af.func_187227_b((DataParameter)EntityCorruptedSpider.CLIMBING, (Object)b0);
    }
    
    public float func_70047_e() {
        return 0.65f;
    }
    
    static {
        CLIMBING = EntityDataManager.func_187226_a((Class)EntityCorruptedSpider.class, DataSerializers.field_187191_a);
    }
    
    static class AISpiderAttack extends EntityAIAttackMelee
    {
        public AISpiderAttack(final EntityCorruptedSpider spider) {
            super((EntityCreature)spider, 1.0, true);
        }
        
        public boolean func_75253_b() {
            final float f = this.field_75441_b.func_70013_c();
            if (f >= 0.5f && this.field_75441_b.func_70681_au().nextInt(100) == 0) {
                this.field_75441_b.func_70624_b((EntityLivingBase)null);
                return false;
            }
            return super.func_75253_b();
        }
        
        protected double func_179512_a(final EntityLivingBase attackTarget) {
            return 4.0f + attackTarget.field_70130_N;
        }
    }
    
    static class AISpiderTarget<T extends EntityLivingBase> extends EntityAINearestAttackableTarget<T>
    {
        public AISpiderTarget(final EntityCorruptedSpider spider, final Class<T> classTarget) {
            super((EntityCreature)spider, (Class)classTarget, true);
        }
        
        public boolean func_75250_a() {
            final float f = this.field_75299_d.func_70013_c();
            return f < 0.5f && super.func_75250_a();
        }
    }
}
