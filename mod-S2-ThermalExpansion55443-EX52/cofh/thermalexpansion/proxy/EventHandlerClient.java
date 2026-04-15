// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.proxy;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import cofh.thermalexpansion.init.TETextures;
import net.minecraftforge.client.event.TextureStitchEvent;

public class EventHandlerClient
{
    public static final EventHandlerClient INSTANCE;
    
    @SubscribeEvent
    public void handleTextureStitchPreEvent(final TextureStitchEvent.Pre event) {
        TETextures.registerTextures(event.getMap());
    }
    
    static {
        INSTANCE = new EventHandlerClient();
    }
}
