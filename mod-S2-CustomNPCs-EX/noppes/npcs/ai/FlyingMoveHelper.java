// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.Entity;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.EntityLiving;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityMoveHelper;

public class FlyingMoveHelper extends EntityMoveHelper
{
    private EntityNPCInterface entity;
    private int courseChangeCooldown;
    
    public FlyingMoveHelper(final EntityNPCInterface entity) {
        super((EntityLiving)entity);
        this.entity = entity;
    }
    
    public void func_75641_c() {
        if (this.field_188491_h == EntityMoveHelper.Action.MOVE_TO && this.courseChangeCooldown-- <= 0) {
            this.courseChangeCooldown = 4;
            final double d0 = this.field_75646_b - this.entity.field_70165_t;
            final double d2 = this.field_75647_c - this.entity.field_70163_u;
            final double d3 = this.field_75644_d - this.entity.field_70161_v;
            double d4 = d0 * d0 + d2 * d2 + d3 * d3;
            d4 = MathHelper.func_76133_a(d4);
            if (d4 > 0.5 && this.isNotColliding(this.field_75646_b, this.field_75647_c, this.field_75644_d, d4)) {
                double speed = this.entity.func_110148_a(SharedMonsterAttributes.field_111263_d).func_111126_e() / 2.5;
                if (d4 < 3.0 && speed > 0.10000000149011612) {
                    speed = 0.10000000149011612;
                }
                final EntityNPCInterface entity = this.entity;
                entity.field_70159_w += d0 / d4 * speed;
                final EntityNPCInterface entity2 = this.entity;
                entity2.field_70181_x += d2 / d4 * speed;
                final EntityNPCInterface entity3 = this.entity;
                entity3.field_70179_y += d3 / d4 * speed;
                final EntityNPCInterface entity4 = this.entity;
                final EntityNPCInterface entity5 = this.entity;
                final float n = -(float)Math.atan2(this.entity.field_70159_w, this.entity.field_70179_y) * 180.0f / 3.1415927f;
                entity5.field_70177_z = n;
                entity4.field_70761_aq = n;
            }
            else {
                this.field_188491_h = EntityMoveHelper.Action.WAIT;
            }
        }
    }
    
    private boolean isNotColliding(final double p_179926_1_, final double p_179926_3_, final double p_179926_5_, final double p_179926_7_) {
        final double d4 = (p_179926_1_ - this.entity.field_70165_t) / p_179926_7_;
        final double d5 = (p_179926_3_ - this.entity.field_70163_u) / p_179926_7_;
        final double d6 = (p_179926_5_ - this.entity.field_70161_v) / p_179926_7_;
        AxisAlignedBB axisalignedbb = this.entity.func_174813_aQ();
        for (int i = 1; i < p_179926_7_; ++i) {
            axisalignedbb = axisalignedbb.func_72317_d(d4, d5, d6);
            if (!this.entity.field_70170_p.func_184144_a((Entity)this.entity, axisalignedbb).isEmpty()) {
                return false;
            }
        }
        return true;
    }
}
