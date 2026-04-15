// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action.vampire;

import net.minecraft.util.math.Vec3d;
import de.teamlapen.vampirism.core.ModParticles;
import de.teamlapen.lib.VampLib;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import net.minecraft.entity.SharedMonsterAttributes;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import java.util.UUID;
import de.teamlapen.vampirism.api.entity.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public class SpeedEntityAction<T extends EntityCreature & IEntityActionUser> extends VampireEntityAction<T> implements ILastingAction<T>
{
    public static final UUID UUIDS;
    
    public SpeedEntityAction(final EntityActionTier tier, final EntityClassType... param) {
        super(tier, param);
    }
    
    @Override
    public int getDuration(final int level) {
        return Balance.ea.SPEED_DURATION * 20;
    }
    
    @Override
    public int getCooldown(final int level) {
        return Balance.ea.SPEED_COOLDOWN * 20;
    }
    
    @Override
    public void deactivate(final T entity) {
        entity.getRepresentingEntity().func_110140_aT().func_111151_a(SharedMonsterAttributes.field_111263_d).func_188479_b(SpeedEntityAction.UUIDS);
    }
    
    @Override
    public void onUpdate(final T entity, final int duration) {
        if (!entity.getRepresentingEntity().func_110140_aT().func_111151_a(SharedMonsterAttributes.field_111263_d).func_180374_a(new AttributeModifier(SpeedEntityAction.UUIDS, "speedaction", Balance.ea.SPEED_AMOUNT, 2))) {
            entity.getRepresentingEntity().func_110140_aT().func_111151_a(SharedMonsterAttributes.field_111263_d).func_111121_a(new AttributeModifier(SpeedEntityAction.UUIDS, "speedaction", Balance.ea.SPEED_AMOUNT, 2));
        }
        if (duration % 5 == 0) {
            VampLib.proxy.getParticleHandler().spawnParticles(entity.func_130014_f_(), ModParticles.CLOUD, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, 5, 0.5, entity.func_70681_au(), -entity.field_70159_w, 0.0, -entity.field_70179_y);
        }
    }
    
    @Override
    public void activate(final T entity) {
    }
    
    @Override
    public void updatePreAction(final T entity, final int duration) {
    }
    
    @Override
    public int getWeight(final T entity) {
        final double distanceToTarget = new Vec3d(entity.field_70165_t, entity.field_70163_u, entity.field_70161_v).func_178786_a(entity.func_70638_az().field_70165_t, entity.func_70638_az().field_70163_u, entity.func_70638_az().field_70161_v).func_72433_c();
        if (distanceToTarget > 10.0) {
            return 3;
        }
        if (distanceToTarget > 5.0) {
            return 2;
        }
        return 1;
    }
    
    static {
        UUIDS = UUID.fromString("2b49cf70-b634-4e85-8c3e-0147919eaf54");
    }
}
