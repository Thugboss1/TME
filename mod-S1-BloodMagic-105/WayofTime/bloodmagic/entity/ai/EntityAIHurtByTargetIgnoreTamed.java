// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.entity.ai;

import java.util.UUID;
import net.minecraft.entity.IEntityOwnable;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.EntityCreature;
import net.minecraft.entity.ai.EntityAIHurtByTarget;

public class EntityAIHurtByTargetIgnoreTamed extends EntityAIHurtByTarget
{
    public EntityAIHurtByTargetIgnoreTamed(final EntityCreature creatureIn, final boolean entityCallsForHelpIn, final Class<?>... targetClassesIn) {
        super(creatureIn, true, (Class[])targetClassesIn);
    }
    
    public boolean func_75296_a(final EntityLivingBase target, final boolean includeInvincibles) {
        if (this.field_75299_d instanceof IEntityOwnable && target instanceof IEntityOwnable) {
            final UUID thisId = ((IEntityOwnable)this.field_75299_d).func_184753_b();
            final UUID targetId = ((IEntityOwnable)target).func_184753_b();
            if (thisId != null && targetId != null && thisId.equals(targetId)) {
                return false;
            }
        }
        return super.func_75296_a(target, includeInvincibles);
    }
}
