// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action.vampire;

import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.EntityDarkBloodProjectile;
import net.minecraft.util.math.Vec3d;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.actions.IInstantAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public class DarkProjectileEntityAction<T extends EntityCreature & IEntityActionUser> extends VampireEntityAction<T> implements IInstantAction<T>
{
    public DarkProjectileEntityAction(final EntityActionTier tier, final EntityClassType... param) {
        super(tier, param);
    }
    
    @Override
    public int getCooldown(final int level) {
        return Balance.ea.DARK_PROJECTILE_COOLDOWN * 20;
    }
    
    @Override
    public boolean activate(final T entity) {
        final EntityLivingBase shooter = entity.getRepresentingEntity();
        final Vec3d vec3dd = new Vec3d(entity.func_70638_az().field_70165_t - entity.field_70165_t, entity.func_70638_az().field_70163_u - entity.field_70163_u, entity.func_70638_az().field_70161_v - entity.field_70161_v);
        vec3dd.func_72432_b();
        final EntityDarkBloodProjectile projectile = new EntityDarkBloodProjectile(shooter.func_130014_f_(), shooter.field_70165_t + vec3dd.field_72450_a * 1.0, shooter.field_70163_u + shooter.func_70047_e() * 0.9f, shooter.field_70161_v + vec3dd.field_72449_c * 1.0, vec3dd.field_72450_a, vec3dd.field_72448_b, vec3dd.field_72449_c);
        projectile.field_70235_a = shooter;
        projectile.setDamage((float)Balance.ea.DARK_BLOOD_PROJECTILE_DAMAGE, (float)Balance.ea.DARK_BLOOD_PROJECTILE_INDIRECT_DAMAGE);
        shooter.func_130014_f_().func_72838_d((Entity)projectile);
        return true;
    }
    
    @Override
    public void updatePreAction(final T entity, final int duration) {
    }
    
    @Override
    public int getWeight(final T entity) {
        final double distanceToTarget = new Vec3d(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v).func_178786_a(entity.func_70638_az().field_70165_t, entity.func_70638_az().field_70163_u, entity.func_70638_az().field_70161_v).func_72433_c();
        if (distanceToTarget > 20.0) {
            return 3;
        }
        if (distanceToTarget > 12.0) {
            return 2;
        }
        return 1;
    }
}
