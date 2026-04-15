// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action.vampire;

import java.util.Random;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.lib.VampLib;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.actions.IInstantAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public class HealEntityAction<T extends EntityCreature & IEntityActionUser> extends VampireEntityAction<T> implements IInstantAction<T>
{
    public HealEntityAction(final EntityActionTier tier, final EntityClassType... param) {
        super(tier, param);
    }
    
    @Override
    public int getCooldown(final int level) {
        return Balance.ea.HEAL_COOLDOWN * 20;
    }
    
    @Override
    public boolean activate(final T entity) {
        entity.getRepresentingEntity().func_70691_i(entity.func_110138_aP() / 100.0f * Balance.ea.HEAL_AMOUNT);
        VampLib.proxy.getParticleHandler().spawnParticles(entity.func_130014_f_(), new ResourceLocation("vampirism", "heal"), entity.field_70165_t, entity.field_70163_u + 1.0, entity.field_70161_v, 10, 0.3, new Random(), entity);
        return true;
    }
    
    @Override
    public void updatePreAction(final T entity, final int duration) {
    }
    
    @Override
    public int getWeight(final T entity) {
        final double healthPercent = entity.func_110143_aJ() / entity.func_110138_aP();
        if (healthPercent < 0.1) {
            return 3;
        }
        if (healthPercent < 0.4) {
            return 2;
        }
        return 1;
    }
}
