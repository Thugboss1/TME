// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.entity.mob.EntityMimic;
import net.minecraft.entity.ai.EntityAIBase;

public class EntityAIMimicReform extends EntityAIBase
{
    private final EntityMimic theEntity;
    
    public EntityAIMimicReform(final EntityMimic creatureIn) {
        this.theEntity = creatureIn;
        this.func_75248_a(2);
    }
    
    public boolean func_75250_a() {
        return this.theEntity.field_70173_aa > 100 && this.theEntity.func_110175_bO() && this.theEntity.func_110173_bK();
    }
    
    public void func_75249_e() {
        final BlockPos homePos = this.theEntity.func_180486_cf();
        if (this.theEntity.reformIntoMimicBlock(homePos)) {
            this.theEntity.func_70106_y();
        }
    }
}
