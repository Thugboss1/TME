// 
// Decompiled by Procyon v0.6.0
// 

package noppes.npcs.ai;

import net.minecraft.pathfinding.PathPoint;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.MathHelper;
import net.minecraft.entity.Entity;
import noppes.npcs.constants.AiMutex;
import net.minecraft.pathfinding.Path;
import net.minecraft.entity.EntityLivingBase;
import noppes.npcs.entity.EntityNPCInterface;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIZigZagTarget extends EntityAIBase
{
    private EntityNPCInterface npc;
    private EntityLivingBase targetEntity;
    private Path pathentity;
    private double movePosX;
    private double movePosY;
    private double movePosZ;
    private int entityPosX;
    private int entityPosY;
    private int entityPosZ;
    private double speed;
    private int ticks;
    
    public EntityAIZigZagTarget(final EntityNPCInterface par1EntityCreature, final double par2) {
        this.npc = par1EntityCreature;
        this.speed = par2;
        this.ticks = 0;
        this.func_75248_a(AiMutex.PASSIVE + AiMutex.LOOK);
    }
    
    public boolean func_75250_a() {
        this.targetEntity = this.npc.func_70638_az();
        return this.targetEntity != null && this.targetEntity.func_70089_S() && !this.npc.isInRange((Entity)this.targetEntity, this.npc.ais.getTacticalRange());
    }
    
    public void func_75251_c() {
        this.npc.func_70661_as().func_75499_g();
        this.ticks = 0;
    }
    
    public void func_75246_d() {
        this.npc.func_70671_ap().func_75651_a((Entity)this.targetEntity, 30.0f, 30.0f);
        if (this.ticks-- <= 0) {
            final Path pathentity = this.npc.func_70661_as().func_75494_a((Entity)this.targetEntity);
            if (pathentity != null && pathentity.func_75874_d() >= this.npc.ais.getTacticalRange()) {
                final PathPoint pathpoint = pathentity.func_75877_a(MathHelper.func_76128_c(this.npc.ais.getTacticalRange() / 2.0));
                this.entityPosX = pathpoint.field_75839_a;
                this.entityPosY = pathpoint.field_75837_b;
                this.entityPosZ = pathpoint.field_75838_c;
                final Vec3d vec3 = RandomPositionGenerator.func_75464_a((EntityCreature)this.npc, this.npc.ais.getTacticalRange(), 3, new Vec3d((double)this.entityPosX, (double)this.entityPosY, (double)this.entityPosZ));
                if (vec3 != null) {
                    if (this.targetEntity.func_70092_e(vec3.field_72450_a, vec3.field_72448_b, vec3.field_72449_c) < this.targetEntity.func_70092_e((double)this.entityPosX, (double)this.entityPosY, (double)this.entityPosZ)) {
                        this.movePosX = vec3.field_72450_a;
                        this.movePosY = vec3.field_72448_b;
                        this.movePosZ = vec3.field_72449_c;
                    }
                }
                else {
                    this.movePosX = pathpoint.field_75839_a;
                    this.movePosY = pathpoint.field_75837_b;
                    this.movePosZ = pathpoint.field_75838_c;
                }
                this.npc.func_70661_as().func_75492_a(this.movePosX, this.movePosY, this.movePosZ, this.speed);
            }
            else {
                this.ticks = 10;
            }
        }
    }
}
