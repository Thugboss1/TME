// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.action;

import de.teamlapen.vampirism.api.entity.EntityClassType;
import de.teamlapen.vampirism.api.entity.actions.EntityActionTier;
import de.teamlapen.vampirism.api.entity.factions.IFaction;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.RegistryManager;
import net.minecraftforge.registries.IForgeRegistry;
import com.google.common.collect.Lists;
import de.teamlapen.vampirism.core.VampirismRegistries;
import de.teamlapen.vampirism.api.entity.actions.IEntityAction;
import java.util.List;
import de.teamlapen.vampirism.api.entity.actions.IEntityActionManager;

public class EntityActionManager implements IEntityActionManager
{
    @Override
    public List<IEntityAction> getAllEntityActions() {
        return Lists.newArrayList((Iterable)VampirismRegistries.ENTITYACTIONS.getValuesCollection());
    }
    
    @Override
    public IForgeRegistry<IEntityAction> getRegistry() {
        return (IForgeRegistry<IEntityAction>)RegistryManager.ACTIVE.getRegistry(new ResourceLocation("vampirism:entityactions"));
    }
    
    @Override
    public List<IEntityAction> getAllEntityActionsByTierAndClassType(final IFaction faction, final EntityActionTier tier, final EntityClassType classtype) {
        final List<IEntityAction> actions = Lists.newArrayList((Iterable)VampirismRegistries.ENTITYACTIONS.getValuesCollection());
        actions.removeIf(action -> action.getFaction() != faction || action.getTier().getId() > tier.getId() || !Lists.newArrayList((Object[])action.getClassTypes()).contains(classtype));
        return actions;
    }
}
