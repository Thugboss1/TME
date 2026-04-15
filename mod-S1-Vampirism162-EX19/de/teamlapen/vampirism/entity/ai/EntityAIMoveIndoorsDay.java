// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.entity.ai.RandomPositionGenerator;
import net.minecraft.util.math.Vec3d;
import net.minecraft.village.Village;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.village.VillageDoorInfo;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIMoveIndoorsDay extends EntityAIBase
{
    private final EntityCreature entityObj;
    private VillageDoorInfo doorInfo;
    private int insidePosX;
    private int insidePosZ;
    
    public EntityAIMoveIndoorsDay(final EntityCreature entityObjIn) {
        this.insidePosX = -1;
        this.insidePosZ = -1;
        this.entityObj = entityObjIn;
        this.func_75248_a(1);
    }
    
    public boolean continueExecuting() {
        return !this.entityObj.func_70661_as().func_75500_f();
    }
    
    public void func_75251_c() {
        this.insidePosX = this.doorInfo.func_179856_e().func_177958_n();
        this.insidePosZ = this.doorInfo.func_179856_e().func_177952_p();
        this.doorInfo = null;
    }
    
    public boolean func_75250_a() {
        final BlockPos blockpos = new BlockPos((Entity)this.entityObj);
        if (!this.entityObj.func_130014_f_().func_72935_r() || !this.entityObj.func_130014_f_().field_73011_w.func_191066_m()) {
            return false;
        }
        if (this.entityObj.func_70681_au().nextInt(50) != 0) {
            return false;
        }
        if (this.insidePosX != -1 && this.entityObj.func_70092_e((double)this.insidePosX, this.entityObj.field_70163_u, (double)this.insidePosZ) < 4.0) {
            return false;
        }
        final Village village = this.entityObj.func_130014_f_().func_175714_ae().func_176056_a(blockpos, 14);
        if (village == null) {
            return false;
        }
        this.doorInfo = village.func_179863_c(blockpos);
        return this.doorInfo != null;
    }
    
    public void func_75249_e() {
        this.insidePosX = -1;
        final BlockPos blockpos = this.doorInfo.func_179856_e();
        final int i = blockpos.func_177958_n();
        final int j = blockpos.func_177956_o();
        final int k = blockpos.func_177952_p();
        if (this.entityObj.func_174818_b(blockpos) > 256.0) {
            final Vec3d vec3d = RandomPositionGenerator.func_75464_a(this.entityObj, 14, 3, new Vec3d(i + 0.5, (double)j, k + 0.5));
            if (vec3d != null) {
                this.entityObj.func_70661_as().func_75492_a(vec3d.field_72450_a, vec3d.field_72448_b, vec3d.field_72449_c, 1.0);
            }
        }
        else {
            this.entityObj.func_70661_as().func_75492_a(i + 0.5, (double)j, k + 0.5, 1.0);
        }
    }
}
