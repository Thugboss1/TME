// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import net.minecraft.util.math.MathHelper;
import java.util.Random;
import net.minecraft.entity.Entity;
import noppes.npcs.constants.AiMutex;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIOrbitTarget extends EntityAIBase
{
    private EntityNPCInterface npc;
    private EntityLivingBase targetEntity;
    private double movePosX;
    private double movePosY;
    private double movePosZ;
    private double speed;
    private float distance;
    private int delay;
    private float angle;
    private int direction;
    private float targetDistance;
    private boolean decay;
    private boolean canNavigate;
    private float decayRate;
    private int tick;
    
    public EntityAIOrbitTarget(final EntityNPCInterface par1EntityCreature, final double par2, final boolean par5) {
        this.delay = 0;
        this.angle = 0.0f;
        this.direction = 1;
        this.canNavigate = true;
        this.decayRate = 1.0f;
        this.tick = 0;
        this.npc = par1EntityCreature;
        this.speed = par2;
        this.decay = par5;
        this.func_75248_a(AiMutex.PASSIVE + AiMutex.LOOK);
    }
    
    public boolean func_75250_a() {
        final int delay = this.delay - 1;
        this.delay = delay;
        if (delay > 0) {
            return false;
        }
        this.delay = 10;
        this.targetEntity = this.npc.func_70638_az();
        if (this.targetEntity == null) {
            return false;
        }
        if (this.decay) {
            this.distance = (float)this.npc.ais.getTacticalRange();
        }
        else {
            this.distance = (float)this.npc.stats.ranged.getRange();
        }
        return !this.npc.isInRange((Entity)this.targetEntity, this.distance / 2.0f) && (this.npc.inventory.getProjectile() != null || this.npc.isInRange((Entity)this.targetEntity, this.distance));
    }
    
    public boolean func_75253_b() {
        return this.targetEntity.func_70089_S() && !this.npc.isInRange((Entity)this.targetEntity, this.distance / 2.0f) && this.npc.isInRange((Entity)this.targetEntity, this.distance * 1.5) && !this.npc.func_70090_H() && this.canNavigate;
    }
    
    public void func_75251_c() {
        this.npc.func_70661_as().func_75499_g();
        this.delay = 60;
        if (this.npc.getRangedTask() != null) {
            this.npc.getRangedTask().navOverride(false);
        }
    }
    
    public void func_75249_e() {
        this.canNavigate = true;
        final Random random = this.npc.func_70681_au();
        this.direction = ((random.nextInt(10) > 5) ? 1 : -1);
        this.decayRate = random.nextFloat() + this.distance / 16.0f;
        this.targetDistance = this.npc.func_70032_d((Entity)this.targetEntity);
        final double d0 = this.npc.field_70165_t - this.targetEntity.field_70165_t;
        final double d2 = this.npc.field_70161_v - this.targetEntity.field_70161_v;
        this.angle = (float)(Math.atan2(d2, d0) * 180.0 / 3.141592653589793);
        if (this.npc.getRangedTask() != null) {
            this.npc.getRangedTask().navOverride(true);
        }
    }
    
    public void func_75246_d() {
        this.npc.func_70671_ap().func_75651_a((Entity)this.targetEntity, 30.0f, 30.0f);
        if (this.npc.func_70661_as().func_75500_f() && this.tick >= 0 && this.npc.field_70122_E && !this.npc.func_70090_H()) {
            final double d0 = this.targetDistance * (double)MathHelper.func_76134_b(this.angle / 180.0f * 3.1415927f);
            final double d2 = this.targetDistance * (double)MathHelper.func_76126_a(this.angle / 180.0f * 3.1415927f);
            this.movePosX = this.targetEntity.field_70165_t + d0;
            this.movePosY = this.targetEntity.func_174813_aQ().field_72337_e;
            this.movePosZ = this.targetEntity.field_70161_v + d2;
            this.npc.func_70661_as().func_75492_a(this.movePosX, this.movePosY, this.movePosZ, this.speed);
            this.angle += 15.0f * this.direction;
            this.tick = MathHelper.func_76143_f(this.npc.func_70011_f(this.movePosX, this.movePosY, this.movePosZ) / (this.npc.getSpeed() / 20.0f));
            if (this.decay) {
                this.targetDistance -= this.decayRate;
            }
        }
        if (this.tick >= 0) {
            --this.tick;
        }
    }
}
