// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.RayTraceResult;
import java.util.Random;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.entity.Entity;
import noppes.npcs.constants.AiMutex;
import net.minecraft.world.World;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIAmbushTarget extends EntityAIBase
{
    private EntityNPCInterface npc;
    private EntityLivingBase targetEntity;
    private double shelterX;
    private double shelterY;
    private double shelterZ;
    private double movementSpeed;
    private double distance;
    private int delay;
    private World world;
    private int tick;
    
    public EntityAIAmbushTarget(final EntityNPCInterface par1EntityCreature, final double par2) {
        this.delay = 0;
        this.npc = par1EntityCreature;
        this.movementSpeed = par2;
        this.world = par1EntityCreature.field_70170_p;
        this.func_75248_a(AiMutex.PASSIVE + AiMutex.LOOK);
    }
    
    public boolean func_75250_a() {
        this.targetEntity = this.npc.func_70638_az();
        this.distance = this.npc.ais.getTacticalRange();
        if (this.targetEntity == null || this.npc.isInRange((Entity)this.targetEntity, this.distance) || !this.npc.canSee((Entity)this.targetEntity) || this.delay-- > 0) {
            return false;
        }
        final Vec3d vec3 = this.findHidingSpot();
        if (vec3 == null) {
            this.delay = 10;
            return false;
        }
        this.shelterX = vec3.field_72450_a;
        this.shelterY = vec3.field_72448_b;
        this.shelterZ = vec3.field_72449_c;
        return true;
    }
    
    public boolean func_75253_b() {
        final boolean shouldHide = !this.npc.isInRange((Entity)this.targetEntity, this.distance);
        final boolean isSeen = this.npc.canSee((Entity)this.targetEntity);
        return (!this.npc.func_70661_as().func_75500_f() && shouldHide) || (!isSeen && (shouldHide || this.npc.ais.directLOS));
    }
    
    public void func_75249_e() {
        this.npc.func_70661_as().func_75492_a(this.shelterX, this.shelterY, this.shelterZ, this.movementSpeed);
    }
    
    public void func_75251_c() {
        this.npc.func_70661_as().func_75499_g();
        if (this.npc.func_70638_az() == null && this.targetEntity != null) {
            this.npc.func_70624_b(this.targetEntity);
        }
        if (!this.npc.isInRange((Entity)this.targetEntity, this.distance)) {
            this.delay = 60;
        }
    }
    
    public void func_75246_d() {
        this.npc.func_70671_ap().func_75651_a((Entity)this.targetEntity, 30.0f, 30.0f);
    }
    
    private Vec3d findHidingSpot() {
        final Random random = this.npc.func_70681_au();
        Vec3d idealPos = null;
        for (int i = 1; i <= 8; ++i) {
            for (int y = -2; y <= 2; ++y) {
                final double k = MathHelper.func_76128_c(this.npc.func_174813_aQ().field_72338_b + y);
                for (int x = -i; x <= i; ++x) {
                    final double j = MathHelper.func_76128_c(this.npc.field_70165_t + x) + 0.5;
                    for (int z = -i; z <= i; ++z) {
                        final double l = MathHelper.func_76128_c(this.npc.field_70161_v + z) + 0.5;
                        if (this.isOpaque((int)j, (int)k, (int)l) && !this.isOpaque((int)j, (int)k + 1, (int)l) && this.isOpaque((int)j, (int)k + 2, (int)l)) {
                            final Vec3d vec1 = new Vec3d(this.targetEntity.field_70165_t, this.targetEntity.field_70163_u + this.targetEntity.func_70047_e(), this.targetEntity.field_70161_v);
                            final Vec3d vec2 = new Vec3d(j, k + this.npc.func_70047_e(), l);
                            final RayTraceResult movingobjectposition = this.world.func_72933_a(vec1, vec2);
                            if (movingobjectposition != null && this.shelterX != j && this.shelterY != k && this.shelterZ != l) {
                                idealPos = new Vec3d(j, k, l);
                            }
                        }
                    }
                }
            }
            if (idealPos != null) {
                return idealPos;
            }
        }
        this.delay = 60;
        return null;
    }
    
    private boolean isOpaque(final int x, final int y, final int z) {
        return this.world.func_180495_p(new BlockPos(x, y, z)).func_185914_p();
    }
}
