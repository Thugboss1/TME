// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action.vampire;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.SoundCategory;
import de.teamlapen.vampirism.core.ModSounds;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.entity.EntityBlindingBat;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.actions.IInstantAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public class BatsSpawnEntityAction<T extends EntityCreature & IEntityActionUser> extends VampireEntityAction<T> implements IInstantAction<T>
{
    public BatsSpawnEntityAction(final EntityActionTier tier, final EntityClassType... param) {
        super(tier, param);
    }
    
    @Override
    public int getCooldown(final int level) {
        return Balance.ea.BATSPAWN_COOLDOWN * 20;
    }
    
    @Override
    public boolean activate(final T entity) {
        for (int i = 0; i < Balance.ea.BATSPAWN_AMOUNT; ++i) {
            final EntityBlindingBat e = new EntityBlindingBat(entity.func_130014_f_());
            e.restrictLiveSpan();
            e.func_82236_f(false);
            e.func_82149_j((Entity)entity);
            entity.func_130014_f_().func_72838_d((Entity)e);
        }
        entity.func_130014_f_().func_184148_a((EntityPlayer)null, entity.field_70165_t, entity.field_70163_u, entity.field_70161_v, ModSounds.bat_swarm, SoundCategory.PLAYERS, 1.3f, entity.func_130014_f_().field_73012_v.nextFloat() * 0.2f + 1.3f);
        return true;
    }
    
    @Override
    public void updatePreAction(final T entity, final int duration) {
    }
}
