// 
// Decompiled by Procyon v0.6.0
// 

package artifacts.common.entity;

import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.scoreboard.Team;
import net.minecraft.entity.player.EntityPlayerMP;
import java.util.List;
import java.util.Comparator;
import net.minecraft.entity.ai.EntityAITarget;
import net.minecraft.entity.ai.EntityAINearestAttackableTarget;
import java.util.function.Predicate;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.init.MobEffects;
import java.util.Random;
import net.minecraftforge.common.ForgeHooks;
import artifacts.common.init.ModLootTables;
import net.minecraft.util.ResourceLocation;
import net.minecraft.util.SoundEvent;
import artifacts.common.init.ModSoundEvents;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.EnumDifficulty;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.util.SoundCategory;
import javax.annotation.Nullable;
import net.minecraft.entity.IEntityLivingData;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.World;
import javax.annotation.ParametersAreNonnullByDefault;
import mcp.MethodsReturnNonnullByDefault;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityLiving;

@MethodsReturnNonnullByDefault
@ParametersAreNonnullByDefault
public class EntityMimic extends EntityLiving implements IMob
{
    public int ticksInAir;
    public boolean isDormant;
    
    public EntityMimic(final World world) {
        super(world);
        this.field_70765_h = new MimicMoveHelper(this);
        this.func_70105_a(0.875f, 0.875f);
        this.field_70728_aV = 10;
    }
    
    @Nullable
    public IEntityLivingData func_180482_a(final DifficultyInstance difficulty, @Nullable final IEntityLivingData livingdata) {
        ((MimicMoveHelper)this.field_70765_h).setDirection((float)(this.field_70146_Z.nextInt(4) * 90), false);
        return super.func_180482_a(difficulty, livingdata);
    }
    
    public SoundCategory func_184176_by() {
        return SoundCategory.HOSTILE;
    }
    
    public boolean func_70692_ba() {
        return false;
    }
    
    public boolean func_70104_M() {
        return false;
    }
    
    protected void func_82167_n(final Entity entity) {
    }
    
    @Nullable
    public AxisAlignedBB func_70046_E() {
        return this.func_70089_S() ? this.func_174813_aQ() : null;
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e).func_111128_a(5.0);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(50.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(24.0);
        this.func_110148_a(SharedMonsterAttributes.field_111266_c).func_111128_a(1.0);
    }
    
    protected void func_184651_r() {
        this.field_70714_bg.func_75776_a(1, (EntityAIBase)new AIMimicFloat(this));
        this.field_70714_bg.func_75776_a(2, (EntityAIBase)new AIMimicAttack(this));
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new AIMimicFaceRandom(this));
        this.field_70714_bg.func_75776_a(5, (EntityAIBase)new AIMimicHop(this));
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new AIMimicFindNearestPlayer(this));
    }
    
    public void func_70014_b(final NBTTagCompound compound) {
        super.func_70014_b(compound);
        compound.func_74768_a("ticksInAir", this.ticksInAir);
        compound.func_74757_a("isDormant", this.isDormant);
    }
    
    public void func_70037_a(final NBTTagCompound compound) {
        super.func_70037_a(compound);
        this.ticksInAir = compound.func_74762_e("ticksInAir");
        this.isDormant = compound.func_74767_n("isDormant");
    }
    
    public void func_70071_h_() {
        if (!this.field_70170_p.field_72995_K && this.field_70170_p.func_175659_aa() == EnumDifficulty.PEACEFUL) {
            this.field_70128_L = true;
        }
        super.func_70071_h_();
        if (this.func_70090_H()) {
            this.ticksInAir = 0;
            if (this.isDormant) {
                this.isDormant = false;
            }
        }
        else if (!this.field_70122_E) {
            ++this.ticksInAir;
        }
        else if (this.ticksInAir > 0) {
            this.func_184185_a(this.getLandingSound(), this.func_70599_aP(), this.func_70647_i());
            this.ticksInAir = 0;
        }
    }
    
    public void func_70100_b_(final EntityPlayer player) {
        super.func_70100_b_(player);
        if (this.func_70685_l((Entity)player) && this.func_70068_e((Entity)player) < 1.0 && player.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e())) {
            this.func_174815_a((EntityLivingBase)this, (Entity)player);
        }
    }
    
    public boolean func_70097_a(final DamageSource source, final float amount) {
        if (source.func_76352_a() && this.ticksInAir <= 0) {
            this.func_184185_a(ModSoundEvents.MIMIC_HURT, this.func_70599_aP(), this.func_70647_i());
            return false;
        }
        if (super.func_70097_a(source, amount)) {
            if (source.func_76346_g() instanceof EntityPlayer) {
                this.func_70624_b((EntityLivingBase)source.func_76346_g());
                this.isDormant = false;
            }
            return true;
        }
        return false;
    }
    
    public float func_70047_e() {
        return 0.7f;
    }
    
    protected SoundEvent func_184601_bQ(final DamageSource damageSource) {
        return ModSoundEvents.MIMIC_HURT;
    }
    
    protected SoundEvent func_184615_bR() {
        return ModSoundEvents.MIMIC_DEATH;
    }
    
    protected SoundEvent getJumpingSound() {
        return ModSoundEvents.MIMIC_OPEN;
    }
    
    protected SoundEvent getLandingSound() {
        return ModSoundEvents.MIMIC_CLOSE;
    }
    
    @Nullable
    protected ResourceLocation func_184647_J() {
        return ModLootTables.MIMIC_UNDERGROUND;
    }
    
    protected void func_70664_aZ() {
        this.field_70181_x = 0.5;
        this.field_70160_al = true;
        ForgeHooks.onLivingJump((EntityLivingBase)this);
    }
    
    public void setDormant() {
        this.isDormant = true;
    }
    
    static /* synthetic */ float access$300(final EntityMimic x0) {
        return x0.func_70599_aP();
    }
    
    static /* synthetic */ float access$400(final EntityMimic x0) {
        return x0.func_70647_i();
    }
    
    static class AIMimicAttack extends EntityAIBase
    {
        private final EntityMimic mimic;
        private int executeTimeRemaining;
        
        public AIMimicAttack(final EntityMimic mimic) {
            this.mimic = mimic;
            this.func_75248_a(2);
        }
        
        public boolean func_75250_a() {
            final EntityLivingBase entitylivingbase = this.mimic.func_70638_az();
            return entitylivingbase != null && entitylivingbase.func_70089_S() && (!(entitylivingbase instanceof EntityPlayer) || !((EntityPlayer)entitylivingbase).field_71075_bZ.field_75102_a);
        }
        
        public void func_75249_e() {
            this.executeTimeRemaining = 300;
            super.func_75249_e();
        }
        
        public boolean func_75253_b() {
            final EntityLivingBase entitylivingbase = this.mimic.func_70638_az();
            return entitylivingbase != null && entitylivingbase.func_70089_S() && (!(entitylivingbase instanceof EntityPlayer) || !((EntityPlayer)entitylivingbase).field_71075_bZ.field_75102_a) && --this.executeTimeRemaining > 0;
        }
        
        public void func_75246_d() {
            if (this.mimic.func_70638_az() != null) {
                this.mimic.func_70625_a((Entity)this.mimic.func_70638_az(), 10.0f, 10.0f);
                ((MimicMoveHelper)this.mimic.func_70605_aq()).setDirection(this.mimic.field_70177_z, true);
            }
        }
    }
    
    static class AIMimicFaceRandom extends EntityAIBase
    {
        private final EntityMimic mimic;
        private int chosenDegrees;
        private int timeUntilNextFaceRandom;
        
        public AIMimicFaceRandom(final EntityMimic mimic) {
            this.mimic = mimic;
            this.func_75248_a(2);
        }
        
        public boolean func_75250_a() {
            return this.mimic.func_70638_az() == null && (this.mimic.field_70122_E || this.mimic.func_70090_H() || this.mimic.func_180799_ab() || this.mimic.func_70644_a(MobEffects.field_188424_y));
        }
        
        public void func_75246_d() {
            final int timeUntilNextFaceRandom = this.timeUntilNextFaceRandom - 1;
            this.timeUntilNextFaceRandom = timeUntilNextFaceRandom;
            if (timeUntilNextFaceRandom <= 0) {
                this.timeUntilNextFaceRandom = 480 + this.mimic.func_70681_au().nextInt(320);
                if (this.mimic.isDormant) {
                    this.chosenDegrees = Math.round(this.mimic.field_70177_z / 90.0f) * 90;
                }
                else {
                    this.chosenDegrees = this.mimic.func_70681_au().nextInt(4) * 90;
                }
            }
            ((MimicMoveHelper)this.mimic.func_70605_aq()).setDirection((float)this.chosenDegrees, false);
        }
    }
    
    static class AIMimicFloat extends EntityAIBase
    {
        private final EntityMimic mimic;
        
        public AIMimicFloat(final EntityMimic mimic) {
            this.mimic = mimic;
            this.func_75248_a(5);
            ((PathNavigateGround)mimic.func_70661_as()).func_179693_d(true);
        }
        
        public boolean func_75250_a() {
            return this.mimic.func_70090_H() || this.mimic.func_180799_ab();
        }
        
        public void func_75246_d() {
            if (this.mimic.func_70681_au().nextFloat() < 0.8f) {
                this.mimic.func_70683_ar().func_75660_a();
            }
            ((MimicMoveHelper)this.mimic.func_70605_aq()).setSpeed(1.2);
        }
    }
    
    static class AIMimicHop extends EntityAIBase
    {
        private final EntityMimic mimic;
        
        public AIMimicHop(final EntityMimic mimic) {
            this.mimic = mimic;
            this.func_75248_a(5);
        }
        
        public boolean func_75250_a() {
            return !this.mimic.isDormant;
        }
        
        public void func_75246_d() {
            ((MimicMoveHelper)this.mimic.func_70605_aq()).setSpeed(1.0);
        }
    }
    
    static class AIMimicFindNearestPlayer extends EntityAIBase
    {
        private final EntityMimic mimic;
        private final Predicate<Entity> predicate;
        private final EntityAINearestAttackableTarget.Sorter sorter;
        private EntityLivingBase target;
        
        public AIMimicFindNearestPlayer(final EntityMimic mimic) {
            this.mimic = mimic;
            this.predicate = (target -> {
                if (!(target instanceof EntityPlayer)) {
                    return false;
                }
                else if (((EntityPlayer)target).field_71075_bZ.field_75102_a) {
                    return false;
                }
                else {
                    return target.func_70032_d((Entity)this.mimic) <= this.startTargetRange() && EntityAITarget.func_179445_a((EntityLiving)this.mimic, (EntityLivingBase)target, false, true);
                }
            });
            this.sorter = new EntityAINearestAttackableTarget.Sorter((Entity)mimic);
        }
        
        public boolean func_75250_a() {
            final List<EntityPlayer> list = this.mimic.field_70170_p.func_175647_a((Class)EntityPlayer.class, this.mimic.func_174813_aQ().func_72314_b(this.startTargetRange(), 4.0, this.startTargetRange()), this.predicate::test);
            list.sort((Comparator<? super EntityPlayer>)this.sorter);
            if (list.isEmpty()) {
                return false;
            }
            this.target = (EntityLivingBase)list.get(0);
            if (this.mimic.isDormant) {
                this.mimic.isDormant = false;
            }
            return true;
        }
        
        public boolean func_75253_b() {
            final EntityLivingBase entitylivingbase = this.mimic.func_70638_az();
            if (entitylivingbase == null) {
                return false;
            }
            if (!entitylivingbase.func_70089_S()) {
                return false;
            }
            if (entitylivingbase instanceof EntityPlayer && ((EntityPlayer)entitylivingbase).field_71075_bZ.field_75102_a) {
                return false;
            }
            final Team team = this.mimic.func_96124_cp();
            final Team team2 = entitylivingbase.func_96124_cp();
            if (team != null && team2 == team) {
                return false;
            }
            final double targetRange = this.maxTargetRange();
            return this.mimic.func_70068_e((Entity)entitylivingbase) <= targetRange * targetRange && (!(entitylivingbase instanceof EntityPlayerMP) || !((EntityPlayerMP)entitylivingbase).field_71134_c.func_73083_d());
        }
        
        public void func_75249_e() {
            this.mimic.func_70624_b(this.target);
            super.func_75249_e();
        }
        
        public void func_75251_c() {
            this.mimic.func_70624_b((EntityLivingBase)null);
            super.func_75249_e();
        }
        
        protected double maxTargetRange() {
            return this.mimic.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111126_e();
        }
        
        protected double startTargetRange() {
            return 4.5;
        }
    }
    
    static class MimicMoveHelper extends EntityMoveHelper
    {
        private float rotationDegrees;
        private int jumpDelay;
        private final EntityMimic mimic;
        private boolean isAggressive;
        
        public MimicMoveHelper(final EntityMimic mimic) {
            super((EntityLiving)mimic);
            this.mimic = mimic;
            this.rotationDegrees = 180.0f * mimic.field_70177_z / 3.1415927f;
            this.jumpDelay = mimic.field_70146_Z.nextInt(320) + 640;
        }
        
        public void setDirection(final float rotation, final boolean isAggressive) {
            this.rotationDegrees = rotation;
            this.isAggressive = isAggressive;
        }
        
        public void setSpeed(final double speed) {
            this.field_75645_e = speed;
            this.field_188491_h = EntityMoveHelper.Action.MOVE_TO;
        }
        
        public void func_75641_c() {
            this.field_75648_a.field_70177_z = this.func_75639_a(this.field_75648_a.field_70177_z, this.rotationDegrees, 90.0f);
            this.field_75648_a.field_70759_as = this.field_75648_a.field_70177_z;
            this.field_75648_a.field_70761_aq = this.field_75648_a.field_70177_z;
            if (this.field_188491_h != EntityMoveHelper.Action.MOVE_TO) {
                this.field_75648_a.func_191989_p(0.0f);
            }
            else {
                this.field_188491_h = EntityMoveHelper.Action.WAIT;
                if (this.field_75648_a.field_70122_E) {
                    this.field_75648_a.func_70659_e((float)(this.field_75645_e * this.field_75648_a.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e()));
                    if (this.jumpDelay-- > 0) {
                        this.mimic.field_70702_br = 0.0f;
                        this.mimic.field_191988_bg = 0.0f;
                        this.field_75648_a.func_70659_e(0.0f);
                        if (this.isAggressive && this.jumpDelay > 20) {
                            this.jumpDelay = this.mimic.field_70146_Z.nextInt(10) + 10;
                        }
                    }
                    else {
                        this.jumpDelay = this.mimic.field_70146_Z.nextInt(320) + 640;
                        this.mimic.func_70683_ar().func_75660_a();
                        this.mimic.func_184185_a(this.mimic.getJumpingSound(), EntityMimic.access$300(this.mimic), EntityMimic.access$400(this.mimic));
                    }
                }
                else {
                    this.field_75648_a.func_70659_e((float)(this.field_75645_e * this.field_75648_a.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e()));
                }
            }
        }
    }
}
