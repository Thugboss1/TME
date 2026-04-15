// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.player.hunter.actions;

import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.entity.player.actions.IAction;
import net.minecraftforge.registries.IForgeRegistry;
import net.minecraftforge.fml.common.registry.GameRegistry;

@GameRegistry.ObjectHolder("vampirism")
public class HunterActions
{
    public static final DisguiseHunterAction disguise_hunter;
    public static final AwarenessHunterAction awareness_hunter;
    
    public static void registerDefaultActions(final IForgeRegistry<IAction> registry) {
        registry.register(new DisguiseHunterAction().setRegistryName("vampirism", "disguise_hunter"));
        registry.register(new AwarenessHunterAction().setRegistryName("vampirism", "awareness_hunter"));
    }
    
    static {
        disguise_hunter = UtilLib.getNull();
        awareness_hunter = UtilLib.getNull();
    }
}
