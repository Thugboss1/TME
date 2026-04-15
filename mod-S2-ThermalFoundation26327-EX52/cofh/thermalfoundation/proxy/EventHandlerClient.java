// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.proxy;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import cofh.thermalfoundation.init.TFTextures;
import net.minecraftforge.client.event.TextureStitchEvent;

public class EventHandlerClient
{
    public static final EventHandlerClient INSTANCE;
    
    @SubscribeEvent
    public void handleTextureStitchPreEvent(final TextureStitchEvent.Pre event) {
        TFTextures.registerTextures(event.getMap());
    }
    
    static {
        INSTANCE = new EventHandlerClient();
    }
}
