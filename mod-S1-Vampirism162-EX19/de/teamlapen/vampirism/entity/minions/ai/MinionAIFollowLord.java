// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.minions.ai;

import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.MathHelper;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.util.MinionHelper;
import de.teamlapen.vampirism.api.entity.minions.IMinionLord;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.api.entity.minions.IMinion;
import net.minecraft.entity.ai.EntityAIBase;

public class MinionAIFollowLord extends EntityAIBase
{
    private final int MINDIST = 200;
    private final int TELEPORT_DIST = 2500;
    IMinion minion;
    EntityCreature minionEntity;
    IMinionLord boss;
    double speed;
    private int timer;
    
    public MinionAIFollowLord(final IMinion minion, final double speed) {
        this.minion = minion;
        this.minionEntity = MinionHelper.entity(minion);
        this.speed = speed;
        this.func_75248_a(1);
    }
    
    public void func_75251_c() {
        this.boss = null;
    }
    
    public boolean func_75253_b() {
        if (!this.boss.isTheEntityAlive()) {
            this.boss = null;
            return false;
        }
        final double d0 = this.boss.getTheDistanceSquared((Entity)this.minionEntity);
        return d0 >= 200.0;
    }
    
    public boolean func_75250_a() {
        this.boss = this.minion.getLord();
        if (this.boss == null) {
            return false;
        }
        final double d0 = this.boss.getTheDistanceSquared((Entity)this.minionEntity);
        return d0 >= 200.0;
    }
    
    public void func_75249_e() {
        this.timer = 0;
    }
    
    public void func_75246_d() {
        final int timer = this.timer - 1;
        this.timer = timer;
        if (timer <= 0) {
            this.timer = 10;
            this.minionEntity.func_70661_as().func_75497_a((Entity)this.boss.getRepresentingEntity(), this.speed);
            if (this.minionEntity.func_70068_e((Entity)this.boss.getRepresentingEntity()) > 2500.0) {
                final EntityLivingBase lord = this.boss.getRepresentingEntity();
                final BlockPos pos = lord.func_180425_c().func_177982_a(-4, 0, -4);
                for (int dx = 0; dx <= 4; ++dx) {
                    for (int dz = 0; dz <= 4; ++dz) {
                        final BlockPos pos2 = pos.func_177982_a(dx, 0, dz);
                        if ((dx < 1 || dz < 1 || dx > 3 || dz > 3) && UtilLib.doesBlockHaveSolidTopSurface(lord.func_130014_f_(), pos2.func_177977_b()) && !lord.func_130014_f_().func_180495_p(pos2).func_185915_l() && !lord.func_130014_f_().func_180495_p(pos.func_177984_a()).func_185915_l()) {
                            this.minionEntity.func_70012_b((double)(pos2.func_177958_n() + 0.5f), pos2.func_177956_o() + 0.1, (double)(pos2.func_177952_p() + 0.5f), MathHelper.func_76142_g(lord.field_70177_z + 180.0f), MathHelper.func_76142_g(lord.field_70125_A + 180.0f));
                            this.minionEntity.func_70661_as().func_75499_g();
                            return;
                        }
                    }
                }
            }
        }
    }
}
