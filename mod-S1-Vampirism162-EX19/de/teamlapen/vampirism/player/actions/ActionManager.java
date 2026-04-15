// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.actions;

import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.RegistryManager;
import net.minecraftforge.registries.IForgeRegistry;
import com.google.common.collect.Lists;
import de.teamlapen.vampirism.core.VampirismRegistries;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import java.util.List;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;
import de.teamlapen.vampirism.api.entity.player.actions.IActionManager;

public class ActionManager implements IActionManager
{
    @Override
    public List<IAction> getActionsForFaction(final IPlayableFaction faction) {
        final List<IAction> list = Lists.newArrayList((Iterable)VampirismRegistries.ACTIONS.getValues());
        list.removeIf(action -> !faction.equals(action.getFaction()));
        return list;
    }
    
    @Override
    public IForgeRegistry<IAction> getRegistry() {
        return (IForgeRegistry<IAction>)RegistryManager.ACTIVE.getRegistry(new ResourceLocation("vampirism:actions"));
    }
}
