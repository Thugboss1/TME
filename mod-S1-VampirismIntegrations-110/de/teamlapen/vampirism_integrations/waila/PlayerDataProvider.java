// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism_integrations.waila;

import javax.annotation.Nonnull;
import de.teamlapen.vampirism.api.entity.factions.IFactionPlayerHandler;
import de.teamlapen.lib.lib.util.UtilLib;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.entity.player.EntityPlayer;
import mcp.mobius.waila.api.IWailaConfigHandler;
import mcp.mobius.waila.api.IWailaEntityAccessor;
import java.util.List;
import net.minecraft.entity.Entity;
import mcp.mobius.waila.api.IWailaEntityProvider;

class PlayerDataProvider implements IWailaEntityProvider
{
    @Nonnull
    public List<String> getWailaBody(final Entity entity, final List<String> currenttip, final IWailaEntityAccessor accessor, final IWailaConfigHandler config) {
        if (config.getConfig(WailaHandler.getShowPlayerInfoConf()) && entity instanceof EntityPlayer) {
            final IFactionPlayerHandler factionHandler = VampirismAPI.getFactionPlayerHandler((EntityPlayer)entity);
            if (factionHandler.getCurrentLevel() > 0) {
                currenttip.add(factionHandler.getCurrentFaction().getChatColor() + String.format("%s %s: %s", UtilLib.translate(factionHandler.getCurrentFaction().getUnlocalizedName()), UtilLib.translate("text.vampirism.level"), factionHandler.getCurrentLevel()));
            }
        }
        return currenttip;
    }
}
