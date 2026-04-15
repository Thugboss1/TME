// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIPounceTarget extends EntityAIBase
{
    private EntityNPCInterface npc;
    private EntityLivingBase leapTarget;
    private float leapSpeed;
    
    public EntityAIPounceTarget(final EntityNPCInterface leapingEntity) {
        this.leapSpeed = 1.3f;
        this.npc = leapingEntity;
        this.func_75248_a(4);
    }
    
    public boolean func_75250_a() {
        if (!this.npc.field_70122_E) {
            return false;
        }
        this.leapTarget = this.npc.func_70638_az();
        return this.leapTarget != null && this.npc.func_70635_at().func_75522_a((Entity)this.leapTarget) && !this.npc.isInRange((Entity)this.leapTarget, 4.0) && this.npc.isInRange((Entity)this.leapTarget, 8.0) && this.npc.func_70681_au().nextInt(5) == 0;
    }
    
    public boolean func_75253_b() {
        return !this.npc.field_70122_E;
    }
    
    public void func_75249_e() {
        final double varX = this.leapTarget.field_70165_t - this.npc.field_70165_t;
        final double varY = this.leapTarget.func_174813_aQ().field_72338_b - this.npc.func_174813_aQ().field_72338_b;
        final double varZ = this.leapTarget.field_70161_v - this.npc.field_70161_v;
        final float varF = MathHelper.func_76133_a(varX * varX + varZ * varZ);
        final float angle = this.getAngleForXYZ(varX, varY, varZ, varF);
        final float yaw = (float)(Math.atan2(varX, varZ) * 180.0 / 3.141592653589793);
        this.npc.field_70159_w = MathHelper.func_76126_a(yaw / 180.0f * 3.1415927f) * MathHelper.func_76134_b(angle / 180.0f * 3.1415927f);
        this.npc.field_70179_y = MathHelper.func_76134_b(yaw / 180.0f * 3.1415927f) * MathHelper.func_76134_b(angle / 180.0f * 3.1415927f);
        this.npc.field_70181_x = MathHelper.func_76126_a((angle + 1.0f) / 180.0f * 3.1415927f);
        final EntityNPCInterface npc = this.npc;
        npc.field_70159_w *= this.leapSpeed;
        final EntityNPCInterface npc2 = this.npc;
        npc2.field_70179_y *= this.leapSpeed;
        final EntityNPCInterface npc3 = this.npc;
        npc3.field_70181_x *= this.leapSpeed;
    }
    
    public float getAngleForXYZ(final double varX, final double varY, final double varZ, final double horiDist) {
        final float g = 0.1f;
        final float var1 = this.leapSpeed * this.leapSpeed;
        final double var2 = g * horiDist;
        final double var3 = g * horiDist * horiDist + 2.0 * varY * var1;
        final double var4 = var1 * var1 - g * var3;
        if (var4 < 0.0) {
            return 90.0f;
        }
        final float var5 = var1 - MathHelper.func_76133_a(var4);
        final float var6 = (float)(Math.atan2(var5, var2) * 180.0 / 3.141592653589793);
        return var6;
    }
}
