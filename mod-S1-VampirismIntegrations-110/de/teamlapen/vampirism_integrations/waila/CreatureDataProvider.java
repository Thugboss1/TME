// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.waila;

import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.IExtendedCreatureVampirism;
import de.teamlapen.lib.lib.util.UtilLib;
import net.minecraft.util.text.TextFormatting;
import de.teamlapen.vampirism.api.VampirismAPI;
import de.teamlapen.vampirism.api.VReference;
import de.teamlapen.vampirism.api.entity.player.vampire.IVampirePlayer;
import net.minecraft.entity.EntityCreature;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaEntityAccessor;
import java.util.List;
import net.minecraft.entity.Entity;
import mcp.mobius.waila.api.IWailaEntityProvider;

class CreatureDataProvider implements IWailaEntityProvider
{
    @Nonnull
    public List<String> getWailaBody(final Entity entity, final List<String> currenttip, final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        if (config.getConfig(WailaHandler.getShowCreatureInfoConf()) && entity instanceof EntityCreature && ((IVampirePlayer)VReference.VAMPIRE_FACTION.getPlayerCapability(accessor.getPlayer())).getLevel() > 0) {
            final IExtendedCreatureVampirism extendedCreature = VampirismAPI.getExtendedCreatureVampirism((EntityCreature)entity);
            final int blood = extendedCreature.getBlood();
            if (blood > 0) {
                currenttip.add(String.format("%s%s: %d", TextFormatting.RED, UtilLib.translate("text.vampirism.entitysblood"), blood));
            }
        }
        return currenttip;
    }
}
