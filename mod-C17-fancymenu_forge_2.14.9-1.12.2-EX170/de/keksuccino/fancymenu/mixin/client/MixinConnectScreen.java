// 
// Decompiled by Procyon v0.6.0
// 

package de.keksuccino.fancymenu.mixin.client;

import org.apache.logging.log4j.LogManager;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import de.keksuccino.fancymenu.menu.world.LastWorldHandler;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import net.minecraft.client.multiplayer.ServerData;
import org.apache.logging.log4j.Logger;
import net.minecraft.client.gui.GuiMultiplayer;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({ GuiMultiplayer.class })
public class MixinConnectScreen
{
    private static final Logger MIXIN_LOGGER;
    
    @Inject(at = { @At("HEAD") }, method = { "connectToServer" })
    private void onStartConnecting(final ServerData server, final CallbackInfo info) {
        if (server != null) {
            LastWorldHandler.setLastWorld(server.field_78845_b, true);
        }
    }
    
    static {
        MIXIN_LOGGER = LogManager.getLogger("fancymenu/mixin/ConnectScreen");
    }
}
