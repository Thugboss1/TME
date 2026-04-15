// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.pathfinding.PathPoint;
import net.minecraft.pathfinding.Path;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.pathfinding.PathNavigateGround;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIAttackMelee;

public class EntityAIAttackMeleeNoSun extends EntityAIAttackMelee
{
    public EntityAIAttackMeleeNoSun(final EntityCreature creature, final double speedIn, final boolean useLongMemory) {
        super(creature, speedIn, useLongMemory);
    }
    
    public boolean func_75250_a() {
        final boolean flag = super.func_75250_a();
        if (flag) {
            final EntityLivingBase entitylivingbase = this.field_75441_b.func_70638_az();
            if (entitylivingbase != null) {
                final double distance = this.field_75441_b.func_70092_e(entitylivingbase.field_70165_t, entitylivingbase.func_174813_aQ().field_72338_b, entitylivingbase.field_70161_v);
                if (distance <= this.func_179512_a(entitylivingbase)) {
                    return true;
                }
            }
            boolean avoidSun = false;
            if (this.field_75441_b.func_70661_as() instanceof PathNavigateGround) {
                avoidSun = ((PathNavigateGround)this.field_75441_b.func_70661_as()).field_179694_f;
            }
            if (avoidSun) {
                final Path path = this.field_75438_g;
                if (this.field_75441_b.func_130014_f_().func_175678_i(new BlockPos(MathHelper.func_76128_c(this.field_75441_b.field_70165_t), (int)(this.field_75441_b.func_174813_aQ().field_72338_b + 0.5), MathHelper.func_76128_c(this.field_75441_b.field_70161_v)))) {
                    return false;
                }
                for (int j = 0; j < path.func_75874_d(); ++j) {
                    final PathPoint pathpoint2 = path.func_75877_a(j);
                    if (this.field_75441_b.func_130014_f_().func_175678_i(new BlockPos(pathpoint2.field_75839_a, pathpoint2.field_75837_b, pathpoint2.field_75838_c))) {
                        path.func_75871_b(j - 1);
                        return path.func_75874_d() > 1;
                    }
                }
            }
        }
        return flag;
    }
}
