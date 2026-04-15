// 
// Decompiled by Procyon v0.6.0
// 

package at.feldim2425.moreoverlays.chunkbounds;

import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import net.minecraftforge.common.MinecraftForge;

public class ChunkBoundsHandler
{
    private static RenderMode mode;
    
    public static void init() {
        MinecraftForge.EVENT_BUS.register((Object)new ChunkBoundsHandler());
    }
    
    @SubscribeEvent
    public void renderWorldLastEvent(final RenderWorldLastEvent event) {
        if (ChunkBoundsHandler.mode != RenderMode.NONE) {
            ChunkBoundsRenderer.renderOverlays();
        }
    }
    
    public static RenderMode getMode() {
        return ChunkBoundsHandler.mode;
    }
    
    public static void setMode(final RenderMode mode) {
        ChunkBoundsHandler.mode = mode;
    }
    
    public static void toggleMode() {
        switch (ChunkBoundsHandler.mode) {
            case NONE: {
                ChunkBoundsHandler.mode = RenderMode.CORNERS;
                break;
            }
            case CORNERS: {
                ChunkBoundsHandler.mode = RenderMode.GRID;
                break;
            }
            default: {
                ChunkBoundsHandler.mode = RenderMode.NONE;
                break;
            }
        }
    }
    
    static {
        ChunkBoundsHandler.mode = RenderMode.NONE;
    }
    
    public enum RenderMode
    {
        NONE, 
        CORNERS, 
        GRID;
    }
}
