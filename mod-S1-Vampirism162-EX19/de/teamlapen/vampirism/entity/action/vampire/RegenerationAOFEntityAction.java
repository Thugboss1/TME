// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action.vampire;

import java.util.Iterator;
import java.util.List;
import java.util.Random;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.lib.VampLib;
import de.teamlapen.vampirism.api.difficulty.IAdjustableLevel;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.EntityLiving;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public class RegenerationAOFEntityAction<T extends EntityCreature & IEntityActionUser> extends VampireEntityAction<T> implements ILastingAction<T>
{
    public RegenerationAOFEntityAction(final EntityActionTier tier, final EntityClassType... param) {
        super(tier, param);
    }
    
    @Override
    public int getDuration(final int level) {
        return Balance.ea.REGENERATION_DURATION * 20;
    }
    
    @Override
    public int getCooldown(final int level) {
        return Balance.ea.REGENERATION_COOLDOWN * 20;
    }
    
    @Override
    public void deactivate(final T entity) {
    }
    
    @Override
    public void onUpdate(final T entity, final int duration) {
        final List<EntityLiving> entities = entity.func_130014_f_().func_72872_a((Class)EntityLiving.class, new AxisAlignedBB(entity.field_70165_t - 4.0, entity.field_70163_u - 1.0, entity.field_70161_v - 4.0, entity.field_70165_t + 4.0, entity.field_70163_u + 3.0, entity.field_70161_v + 4.0));
        for (final EntityLiving e : entities) {
            if (VampirismAPI.factionRegistry().getFaction((Entity)entity) == VampirismAPI.factionRegistry().getFaction((Entity)e)) {
                e.func_70691_i(entity.func_110138_aP() / 100.0f * Balance.ea.REGENERATION_AMOUNT / (this.getDuration(entity.getLevel()) * 20));
                if (duration % 20 != 0) {
                    continue;
                }
                VampLib.proxy.getParticleHandler().spawnParticles(entity.func_130014_f_(), new ResourceLocation("vampirism", "heal"), e.field_70165_t, e.field_70163_u + 1.0, e.field_70161_v, 3, 0.01, new Random(), e);
            }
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
