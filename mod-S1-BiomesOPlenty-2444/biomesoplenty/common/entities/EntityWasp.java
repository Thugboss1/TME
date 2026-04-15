// 
// Decompiled by Procyon v0.6.0
// 

package biomesoplenty.common.entities;

import java.util.Iterator;
import java.util.Random;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.ai.EntityMoveHelper;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.MathHelper;
import biomesoplenty.api.sound.BOPSounds;
import net.minecraft.util.SoundEvent;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIFindEntityNearestPlayer;
import net.minecraft.entity.ai.EntityAIBase;
import net.minecraft.world.World;
import net.minecraft.entity.monster.IMob;
import net.minecraft.entity.EntityFlying;

public class EntityWasp extends EntityFlying implements IMob
{
    public EntityWasp(final World worldIn) {
        super(worldIn);
        this.func_70105_a(0.7f, 0.7f);
        this.field_70765_h = new WaspMoveHelper();
        this.field_70714_bg.func_75776_a(3, (EntityAIBase)new AIWaspRandomFly());
        this.field_70714_bg.func_75776_a(4, (EntityAIBase)new AIWaspAttackTarget());
        this.field_70715_bh.func_75776_a(1, (EntityAIBase)new EntityAIFindEntityNearestPlayer((EntityLiving)this));
    }
    
    protected void func_110147_ax() {
        super.func_110147_ax();
        this.func_110140_aT().func_111150_b(SharedMonsterAttributes.field_111264_e).func_111128_a(2.5);
        this.func_110148_a(SharedMonsterAttributes.field_111267_a).func_111128_a(10.0);
        this.func_110148_a(SharedMonsterAttributes.field_111265_b).func_111128_a(10.0);
    }
    
    public boolean func_70652_k(final Entity target) {
        final float f = (float)this.func_110148_a(SharedMonsterAttributes.field_111264_e).func_111126_e();
        return target.func_70097_a(DamageSource.func_76358_a((EntityLivingBase)this), f);
    }
    
    protected SoundEvent func_184639_G() {
        return BOPSounds.wasp_ambient;
    }
    
    protected SoundEvent func_184601_bQ(final DamageSource source) {
        return BOPSounds.wasp_hurt;
    }
    
    public boolean func_70648_aU() {
        return true;
    }
    
    class WaspMoveTargetPos
    {
        private EntityWasp wasp;
        public double posX;
        public double posY;
        public double posZ;
        public double distX;
        public double distY;
        public double distZ;
        public double dist;
        public double aimX;
        public double aimY;
        public double aimZ;
        
        public WaspMoveTargetPos(final EntityWasp this$0) {
            this(this$0, 0.0, 0.0, 0.0);
        }
        
        public WaspMoveTargetPos(final double posX, final double posY, final double posZ) {
            this.wasp = EntityWasp.this;
            this.setTarget(posX, posY, posZ);
        }
        
        public void setTarget(final double posX, final double posY, final double posZ) {
            this.posX = posX;
            this.posY = posY;
            this.posZ = posZ;
            this.refresh();
        }
        
        public void refresh() {
            this.distX = this.posX - this.wasp.field_70165_t;
            this.distY = this.posY - this.wasp.field_70163_u;
            this.distZ = this.posZ - this.wasp.field_70161_v;
            this.dist = MathHelper.func_76133_a(this.distX * this.distX + this.distY * this.distY + this.distZ * this.distZ);
            if (this.dist == 0.0) {
                this.aimX = 0.0;
                this.aimY = 0.0;
                this.aimZ = 0.0;
            }
            else {
                this.aimX = this.distX / this.dist;
                this.aimY = this.distY / this.dist;
                this.aimZ = this.distZ / this.dist;
            }
        }
        
        public boolean isBoxBlocked(final AxisAlignedBB box) {
            return !this.wasp.field_70170_p.func_184144_a((Entity)this.wasp, box).isEmpty();
        }
        
        public boolean isPathClear(double howFar) {
            howFar = Math.min(howFar, this.dist);
            final AxisAlignedBB box = this.wasp.func_174813_aQ();
            for (double i = 0.5; i < howFar; ++i) {
                if (this.isBoxBlocked(box.func_72317_d(this.aimX * i, this.aimY * i, this.aimZ * i))) {
                    return false;
                }
            }
            return !this.isBoxBlocked(box.func_72317_d(this.aimX * howFar, this.aimY * howFar, this.aimZ * howFar));
        }
    }
    
    class WaspMoveHelper extends EntityMoveHelper
    {
        private EntityWasp wasp;
        private int courseChangeCooldown;
        private double closeEnough;
        private WaspMoveTargetPos targetPos;
        
        public WaspMoveHelper() {
            super((EntityLiving)EntityWasp.this);
            this.wasp = EntityWasp.this;
            this.courseChangeCooldown = 0;
            this.closeEnough = 0.3;
            this.targetPos = new WaspMoveTargetPos();
        }
        
        public void func_75642_a(final double x, final double y, final double z, final double speedIn) {
            super.func_75642_a(x, y, z, speedIn);
            this.targetPos.setTarget(x, y, z);
        }
        
        public void func_75641_c() {
            if (this.field_188491_h != EntityMoveHelper.Action.MOVE_TO) {
                return;
            }
            if (this.courseChangeCooldown-- > 0) {
                return;
            }
            this.courseChangeCooldown += this.wasp.func_70681_au().nextInt(5) + 2;
            this.targetPos.refresh();
            final double acceleration = 0.1;
            final EntityWasp wasp = this.wasp;
            wasp.field_70159_w += this.targetPos.aimX * acceleration;
            final EntityWasp wasp2 = this.wasp;
            wasp2.field_70181_x += this.targetPos.aimY * acceleration;
            final EntityWasp wasp3 = this.wasp;
            wasp3.field_70179_y += this.targetPos.aimZ * acceleration;
            final EntityWasp wasp4 = this.wasp;
            final EntityWasp wasp5 = this.wasp;
            final float n = -(float)Math.atan2(this.targetPos.distX, this.targetPos.distZ) * 180.0f / 3.1415927f;
            wasp5.field_70177_z = n;
            wasp4.field_70761_aq = n;
            if (this.wasp.func_70681_au().nextInt(5) == 0) {
                final float strafeAmount = this.wasp.func_70681_au().nextFloat() * 0.4f - 0.2f;
                final EntityWasp wasp6 = this.wasp;
                wasp6.field_70159_w += strafeAmount * MathHelper.func_76134_b(this.wasp.field_70177_z * 3.1415927f / 180.0f);
                final EntityWasp wasp7 = this.wasp;
                wasp7.field_70179_y += strafeAmount * MathHelper.func_76126_a(this.wasp.field_70177_z * 3.1415927f / 180.0f);
            }
            if (!this.targetPos.isPathClear(5.0)) {
                this.field_188491_h = EntityMoveHelper.Action.WAIT;
            }
            else if (this.targetPos.dist < this.closeEnough) {
                this.field_188491_h = EntityMoveHelper.Action.WAIT;
            }
        }
    }
    
    class AIWaspRandomFly extends EntityAIBase
    {
        private EntityWasp wasp;
        private WaspMoveTargetPos targetPos;
        
        public AIWaspRandomFly() {
            this.wasp = EntityWasp.this;
            this.targetPos = new WaspMoveTargetPos();
            this.func_75248_a(1);
        }
        
        public boolean func_75250_a() {
            return !this.wasp.func_70605_aq().func_75640_a();
        }
        
        public boolean func_75253_b() {
            return false;
        }
        
        public void func_75249_e() {
            final Random rand = this.wasp.func_70681_au();
            if (this.tryGoingRandomDirection(rand, 6.0)) {
                return;
            }
            if (this.tryGoingRandomDirection(rand, 2.0)) {
                return;
            }
            final List<EnumFacing> directions = Arrays.asList(EnumFacing.values());
            Collections.shuffle(directions);
            for (final EnumFacing facing : directions) {
                if (this.tryGoingAlongAxis(rand, facing, 1.0)) {
                    return;
                }
            }
        }
        
        public boolean tryGoingRandomDirection(final Random rand, final double maxDistance) {
            final double dirX = (rand.nextDouble() * 2.0 - 1.0) * maxDistance;
            final double dirY = (rand.nextDouble() * 2.0 - 1.1) * maxDistance;
            final double dirZ = (rand.nextDouble() * 2.0 - 1.0) * maxDistance;
            return this.tryGoing(dirX, dirY, dirZ);
        }
        
        public boolean tryGoingAlongAxis(final Random rand, final EnumFacing facing, final double maxDistance) {
            double dirX = 0.0;
            double dirY = 0.0;
            double dirZ = 0.0;
            switch (facing.func_176740_k()) {
                case X: {
                    dirX = rand.nextDouble() * facing.func_176743_c().func_179524_a() * maxDistance;
                    break;
                }
                case Y: {
                    dirY = rand.nextDouble() * facing.func_176743_c().func_179524_a() * maxDistance;
                    break;
                }
                default: {
                    dirZ = rand.nextDouble() * facing.func_176743_c().func_179524_a() * maxDistance;
                    break;
                }
            }
            return this.tryGoing(dirX, dirY, dirZ);
        }
        
        public boolean tryGoing(final double dirX, final double dirY, final double dirZ) {
            this.targetPos.setTarget(this.wasp.field_70165_t + dirX, this.wasp.field_70163_u + dirY, this.wasp.field_70161_v + dirZ);
            final boolean result = this.targetPos.isPathClear(5.0);
            if (result) {
                this.wasp.func_70605_aq().func_75642_a(this.targetPos.posX, this.targetPos.posY, this.targetPos.posZ, 1.0);
            }
            return result;
        }
    }
    
    class AIWaspAttackTarget extends EntityAIBase
    {
        private EntityWasp wasp;
        private int attackTick;
        private WaspMoveTargetPos targetPos;
        
        public AIWaspAttackTarget() {
            this.wasp = EntityWasp.this;
            this.attackTick = 0;
            this.targetPos = new WaspMoveTargetPos();
            this.func_75248_a(2);
        }
        
        public boolean attackTargetExists() {
            final EntityLivingBase attackTarget = this.wasp.func_70638_az();
            return attackTarget != null && attackTarget.func_70089_S();
        }
        
        public boolean func_75250_a() {
            if (this.attackTick > 0) {
                --this.attackTick;
            }
            return this.attackTargetExists();
        }
        
        public boolean func_75253_b() {
            if (this.attackTick > 0) {
                --this.attackTick;
            }
            if (!this.attackTargetExists()) {
                return false;
            }
            final EntityLivingBase attackTarget = this.wasp.func_70638_az();
            this.targetPos.setTarget(attackTarget.field_70165_t, attackTarget.field_70163_u, attackTarget.field_70161_v);
            final double damageRange = this.wasp.field_70130_N + attackTarget.field_70130_N;
            if (this.attackTick <= 0 && this.targetPos.dist < damageRange) {
                this.wasp.func_70652_k((Entity)attackTarget);
                this.attackTick = 16;
            }
            if (this.targetPos.isPathClear(5.0)) {
                this.wasp.func_70605_aq().func_75642_a(attackTarget.field_70165_t, attackTarget.field_70163_u, attackTarget.field_70161_v, 1.0);
            }
            return true;
        }
    }
}
