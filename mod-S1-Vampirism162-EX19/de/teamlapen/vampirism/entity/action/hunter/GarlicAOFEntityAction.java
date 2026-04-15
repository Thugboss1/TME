// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action.hunter;

import java.util.Iterator;
import java.util.List;
import net.minecraft.potion.PotionEffect;
import de.teamlapen.vampirism.core.ModPotions;
import de.teamlapen.vampirism.api.VReference;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.entity.player.EntityPlayer;
import de.teamlapen.vampirism.config.Balance;
import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.actions.ILastingAction;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionUser;
import net.minecraft.entity.EntityCreature;

public class GarlicAOFEntityAction<T extends EntityCreature & IEntityActionUser> extends HunterEntityAction<T> implements ILastingAction<T>
{
    public GarlicAOFEntityAction(final EntityActionTier tier, final EntityClassType... param) {
        super(tier, param);
    }
    
    @Override
    public int getCooldown(final int level) {
        return Balance.ea.GARLIC_COOLDOWN * 20;
    }
    
    @Override
    public int getDuration(final int level) {
        return Balance.ea.GARLIC_DURATION * 20;
    }
    
    @Override
    public void deactivate(final T entity) {
    }
    
    @Override
    public void onUpdate(final T entity, final int duration) {
        final List<EntityPlayer> players = entity.func_130014_f_().func_72872_a((Class)EntityPlayer.class, new AxisAlignedBB(entity.field_70165_t - 4.0, entity.field_70163_u - 1.0, entity.field_70161_v - 4.0, entity.field_70165_t + 4.0, entity.field_70163_u + 3.0, entity.field_70161_v + 4.0));
        for (final EntityPlayer e : players) {
            if (VampirismAPI.factionRegistry().getFaction((Entity)e) == VReference.VAMPIRE_FACTION && (e.func_70660_b(ModPotions.garlic) == null || e.func_70660_b(ModPotions.garlic).func_76459_b() <= 60)) {
                e.func_70690_d(new PotionEffect(ModPotions.garlic, 99));
            }
        }
    }
    
    @Override
    public void activate(final T entity) {
    }
    
    @Override
    public void updatePreAction(final T entity, final int duration) {
    }
}
