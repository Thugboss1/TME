// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.ai;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLiving;
import net.minecraft.entity.ai.EntityAIWatchClosest;

public class EntityAIWatchClosestVisible extends EntityAIWatchClosest
{
    public EntityAIWatchClosestVisible(final EntityLiving entityIn, final Class<? extends Entity> watchTargetClass, final float maxDistance) {
        super(entityIn, (Class)watchTargetClass, maxDistance);
    }
    
    public EntityAIWatchClosestVisible(final EntityLiving entityIn, final Class<? extends Entity> watchTargetClass, final float maxDistance, final float chanceIn) {
        super(entityIn, (Class)watchTargetClass, maxDistance, chanceIn);
    }
    
    public boolean func_75250_a() {
        if (super.func_75250_a()) {
            if (this.field_75334_a != null && !this.field_75334_a.func_82150_aj() && (!(this.field_75334_a instanceof EntityPlayer) || !((EntityPlayer)this.field_75334_a).field_71075_bZ.field_75098_d)) {
                return true;
            }
            this.field_75334_a = null;
        }
        return false;
    }
}
