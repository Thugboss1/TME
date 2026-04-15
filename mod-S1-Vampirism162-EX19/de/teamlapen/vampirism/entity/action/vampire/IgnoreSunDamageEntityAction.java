// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action.vampire;

import de.teamlapen.vampirism.api.entity.vampire.IVampire;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.api.difficulty.IAdjustableLevel;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public class IgnoreSunDamageEntityAction<T extends EntityCreature & IEntityActionUser> extends VampireEntityAction<T> implements ILastingAction<T>
{
    public IgnoreSunDamageEntityAction(final EntityActionTier tier, final EntityClassType... param) {
        super(tier, param);
    }
    
    @Override
    public int getCooldown(final int level) {
        return Balance.ea.IGNORE_SUNDAMAGE_COOLDOWN * 20;
    }
    
    @Override
    public int getDuration(final int level) {
        return Balance.ea.IGNORE_SUNDAMAGE_DURATION * 20;
    }
    
    @Override
    public void deactivate(final T entity) {
        if (entity.func_70660_b(ModPotions.sunscreen) != null && entity.func_70660_b(ModPotions.sunscreen).func_76458_c() == 0) {
            entity.func_184589_d(ModPotions.sunscreen);
        }
    }
    
    @Override
    public void onUpdate(final T entity, final int duration) {
    }
    
    @Override
    public void activate(final T entity) {
        entity.func_70690_d(new PotionEffect(ModPotions.sunscreen, this.getDuration(entity.getLevel()), 0));
    }
    
    @Override
    public void updatePreAction(final T entity, final int duration) {
    }
    
    @Override
    public int getWeight(final T entity) {
        if (!entity.func_130014_f_().func_72935_r() || entity.func_130014_f_().func_72896_J()) {
            return 0;
        }
        return ((IVampire)entity).isGettingSundamage() ? 3 : 1;
    }
}
