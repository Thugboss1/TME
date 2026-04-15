// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import noppes.npcs.constants.AiMutex;
import net.minecraft.world.World;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIStalkTarget extends EntityAIBase
{
    private EntityNPCInterface npc;
    private EntityLivingBase targetEntity;
    private Vec3d movePosition;
    private boolean overRide;
    private World world;
    private int delay;
    private int tick;
    
    public EntityAIStalkTarget(final EntityNPCInterface par1EntityCreature) {
        this.tick = 0;
        this.npc = par1EntityCreature;
        this.world = par1EntityCreature.field_70170_p;
        this.overRide = false;
        this.delay = 0;
        this.func_75248_a(AiMutex.PASSIVE + AiMutex.LOOK);
    }
    
    public boolean func_75250_a() {
        this.targetEntity = this.npc.func_70638_az();
        return this.targetEntity != null && this.tick-- <= 0 && !this.npc.isInRange((Entity)this.targetEntity, this.npc.ais.getTacticalRange());
    }
    
    public void func_75251_c() {
        this.npc.func_70661_as().func_75499_g();
        if (this.npc.func_70638_az() == null && this.targetEntity != null) {
            this.npc.func_70624_b(this.targetEntity);
        }
        if (this.npc.getRangedTask() != null) {
            this.npc.getRangedTask().navOverride(false);
        }
    }
    
    public void func_75249_e() {
        if (this.npc.getRangedTask() != null) {
            this.npc.getRangedTask().navOverride(true);
        }
    }
    
    public void func_75246_d() {
        this.npc.func_70671_ap().func_75651_a((Entity)this.targetEntity, 30.0f, 30.0f);
        if (this.npc.func_70661_as().func_75500_f() || this.overRide) {
            if (this.isLookingAway()) {
                this.movePosition = this.stalkTarget();
                if (this.movePosition != null) {
                    this.npc.func_70661_as().func_75492_a(this.movePosition.field_72450_a, this.movePosition.field_72448_b, this.movePosition.field_72449_c, 1.0);
                    this.overRide = false;
                }
                else {
                    this.tick = 100;
                }
            }
            else if (this.npc.canSee((Entity)this.targetEntity)) {
                this.movePosition = this.hideFromTarget();
                if (this.movePosition != null) {
                    this.npc.func_70661_as().func_75492_a(this.movePosition.field_72450_a, this.movePosition.field_72448_b, this.movePosition.field_72449_c, 1.33);
                    this.overRide = false;
                }
                else {
                    this.tick = 100;
                }
            }
        }
        if (this.delay > 0) {
            --this.delay;
        }
        if (!this.isLookingAway() && this.npc.canSee((Entity)this.targetEntity) && this.delay == 0) {
            this.overRide = true;
            this.delay = 60;
        }
    }
    
    private Vec3d hideFromTarget() {
        for (int i = 1; i <= 8; ++i) {
            final Vec3d vec = this.findSecludedXYZ(i, false);
            if (vec != null) {
                return vec;
            }
        }
        return null;
    }
    
    private Vec3d stalkTarget() {
        for (int i = 8; i >= 1; --i) {
            final Vec3d vec = this.findSecludedXYZ(i, true);
            if (vec != null) {
                return vec;
            }
        }
        return null;
    }
    
    private Vec3d findSecludedXYZ(final int radius, final boolean nearest) {
        Vec3d idealPos = null;
        double dist = this.targetEntity.func_70068_e((Entity)this.npc);
        double u = 0.0;
        double v = 0.0;
        double w = 0.0;
        if (this.movePosition != null) {
            u = this.movePosition.field_72450_a;
            v = this.movePosition.field_72448_b;
            w = this.movePosition.field_72449_c;
        }
        for (int y = -2; y <= 2; ++y) {
            final double k = MathHelper.func_76128_c(this.npc.func_174813_aQ().field_72338_b + y);
            for (int x = -radius; x <= radius; ++x) {
                final double j = MathHelper.func_76128_c(this.npc.field_70165_t + x) + 0.5;
                for (int z = -radius; z <= radius; ++z) {
                    final double l = MathHelper.func_76128_c(this.npc.field_70161_v + z) + 0.5;
                    final BlockPos pos = new BlockPos(j, k, l);
                    if (this.isOpaque(pos) && !this.isOpaque(pos.func_177984_a()) && !this.isOpaque(pos.func_177981_b(2))) {
                        final Vec3d vec1 = new Vec3d(this.targetEntity.field_70165_t, this.targetEntity.field_70163_u + this.targetEntity.func_70047_e(), this.targetEntity.field_70161_v);
                        final Vec3d vec2 = new Vec3d(j, k + this.npc.func_70047_e(), l);
                        final RayTraceResult movingobjectposition = this.world.func_72933_a(vec1, vec2);
                        if (movingobjectposition != null) {
                            final boolean weight = !nearest || this.targetEntity.func_70092_e(j, k, l) <= dist;
                            if (weight && (j != u || k != v || l != w)) {
                                idealPos = new Vec3d(j, k, l);
                                if (nearest) {
                                    dist = this.targetEntity.func_70092_e(j, k, l);
                                }
                            }
                        }
                    }
                }
            }
        }
        return idealPos;
    }
    
    private boolean isOpaque(final BlockPos pos) {
        return this.world.func_180495_p(pos).func_185914_p();
    }
    
    private boolean isLookingAway() {
        final Vec3d vec3 = this.targetEntity.func_70676_i(1.0f).func_72432_b();
        Vec3d vec4 = new Vec3d(this.npc.field_70165_t - this.targetEntity.field_70165_t, this.npc.func_174813_aQ().field_72338_b + this.npc.field_70131_O / 2.0f - (this.targetEntity.field_70163_u + this.targetEntity.func_70047_e()), this.npc.field_70161_v - this.targetEntity.field_70161_v);
        final double d0 = vec4.func_72433_c();
        vec4 = vec4.func_72432_b();
        final double d2 = vec3.func_72430_b(vec4);
        return d2 < 0.6;
    }
}
