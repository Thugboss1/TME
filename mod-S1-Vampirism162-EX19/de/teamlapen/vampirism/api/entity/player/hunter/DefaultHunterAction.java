// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.hunter;

import de.teamlapen.vampirism.api.VReference;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.actions.DefaultAction;

public abstract class DefaultHunterAction extends DefaultAction<IHunterPlayer>
{
    public DefaultHunterAction(final ResourceLocation icons) {
        super(VReference.HUNTER_FACTION, icons);
    }
}
