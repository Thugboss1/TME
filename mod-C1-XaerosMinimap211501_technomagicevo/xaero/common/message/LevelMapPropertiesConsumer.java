// 
// Decompiled by Procyon v0.6.0
// 

package xaero.common.message;

import xaero.common.XaeroMinimapSession;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.network.simpleimpl.MessageContext;
import net.minecraftforge.fml.common.network.simpleimpl.IMessage;
import xaero.common.server.level.LevelMapProperties;
import net.minecraftforge.fml.common.network.simpleimpl.IMessageHandler;

public class LevelMapPropertiesConsumer implements IMessageHandler<LevelMapProperties, IMessage>
{
    public IMessage onMessage(final LevelMapProperties t, final MessageContext ctx) {
        Minecraft.func_71410_x().func_152344_a((Runnable)new Runnable() {
            @Override
            public void run() {
                final XaeroMinimapSession minimapSession = XaeroMinimapSession.getCurrentSession();
                minimapSession.getWaypointsManager().onServerLevelId(t.getId());
            }
        });
        return null;
    }
}
