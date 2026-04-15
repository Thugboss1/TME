// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.actions;

import net.minecraftforge.registries.IForgeRegistry;
import java.util.List;
import de.teamlapen.vampirism.api.entity.factions.IPlayableFaction;

public interface IActionManager
{
    List<IAction> getActionsForFaction(final IPlayableFaction p0);
    
    IForgeRegistry<IAction> getRegistry();
}
