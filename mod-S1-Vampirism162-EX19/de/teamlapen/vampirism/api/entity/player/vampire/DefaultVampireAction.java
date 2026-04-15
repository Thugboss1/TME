// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.api.entity.player.vampire;

import de.teamlapen.vampirism.api.VReference;
import net.minecraft.util.ResourceLocation;
import de.teamlapen.vampirism.api.entity.player.actions.DefaultAction;

public abstract class DefaultVampireAction extends DefaultAction<IVampirePlayer>
{
    public DefaultVampireAction(final ResourceLocation icons) {
        super(VReference.VAMPIRE_FACTION, icons);
    }
}
