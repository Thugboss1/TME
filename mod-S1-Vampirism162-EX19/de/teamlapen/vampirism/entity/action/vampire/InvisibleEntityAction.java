// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action.vampire;

import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumParticleTypes;
import de.teamlapen.vampirism.core.ModParticles;
import de.teamlapen.lib.VampLib;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public class InvisibleEntityAction<T extends EntityCreature & IEntityActionUser> extends VampireEntityAction<T> implements ILastingAction<T>
{
    public InvisibleEntityAction(final EntityActionTier tier, final EntityClassType... param) {
        super(tier, param);
    }
    
    @Override
    public int getCooldown(final int level) {
        return Balance.ea.INVISIBLE_COOLDOWN * 20;
    }
    
    @Override
    public int getDuration(final int level) {
        return Balance.ea.INVISIBLE_DURATION * 20;
    }
    
    @Override
    public void deactivate(final T entity) {
        entity.getRepresentingEntity().func_82142_c(false);
    }
    
    @Override
    public void onUpdate(final T entity, final int duration) {
        if (!entity.getRepresentingEntity().func_82150_aj()) {
            entity.getRepresentingEntity().func_82142_c(true);
        }
    }
    
    @Override
    public void activate(final T entity) {
        VampLib.proxy.getParticleHandler().spawnParticles(entity.func_130014_f_(), ModParticles.GENERIC_PARTICLE, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 60, 1.0, entity.func_70681_au(), EnumParticleTypes.EXPLOSION_NORMAL.func_179348_c(), 16, 15790320);
    }
    
    @Override
    public void updatePreAction(final T entity, final int duration) {
        if (duration % 5 == 0) {
            VampLib.proxy.getParticleHandler().spawnParticles(entity.func_130014_f_(), ModParticles.GENERIC_PARTICLE, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 10, 1.0, entity.func_70681_au(), EnumParticleTypes.EXPLOSION_NORMAL.func_179348_c(), 16, 15790320);
        }
    }
    
    @Override
    public int getWeight(final T entity) {
        final double distanceToTarget = new Vec3d(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v).func_178786_a(entity.func_70638_az().field_70165_t, entity.func_70638_az().field_70163_u, entity.func_70638_az().field_70161_v).func_72433_c();
        if (distanceToTarget > 4.0) {
            return 3;
        }
        return 1;
    }
}
