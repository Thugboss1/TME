// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.lightoverlay;

import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.common.MinecraftForge;

public class LightOverlayHandler
{
    private static boolean enabled;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new LightOverlayHandler());
    }
    
    @SubscribeEvent
    public void renderWorldLastEvent(final RenderWorldLastEvent event) {
        if (LightOverlayHandler.enabled) {
            LightOverlayRenderer.renderOverlays();
        }
    }
    
    @SubscribeEvent
    public void onClientTick(final TickEvent.ClientTickEvent event) {
        if (Minecraft.func_71410_x().field_71441_e != null && LightOverlayHandler.enabled && event.phase == TickEvent.Phase.END && (Minecraft.func_71410_x().field_71462_r == null || !Minecraft.func_71410_x().field_71462_r.func_73868_f())) {
            LightOverlayRenderer.refreshCache();
        }
    }
    
    public static boolean isEnabled() {
        return LightOverlayHandler.enabled;
    }
    
    public static void setEnabled(final boolean enabled) {
        LightOverlayHandler.enabled = enabled;
    }
    
    public static void toggleMode() {
        if (!(LightOverlayHandler.enabled = !LightOverlayHandler.enabled)) {
            LightOverlayRenderer.clearCache();
        }
    }
    
    static {
        LightOverlayHandler.enabled = false;
    }
}
