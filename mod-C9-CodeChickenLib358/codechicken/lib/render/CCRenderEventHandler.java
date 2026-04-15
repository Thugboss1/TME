// 
// Decompiled by Procyon v0.6.0
// 

package codechicken.lib.render;

import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.BlockPos;
import codechicken.lib.raytracer.CuboidRayTraceResult;
import net.minecraft.util.math.RayTraceResult;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import net.minecraftforge.common.MinecraftForge;

public class CCRenderEventHandler
{
    public static int renderTime;
    public static float renderFrame;
    private static boolean hasInit;
    
    public static void init() {
        if (!CCRenderEventHandler.hasInit) {
            MinecraftForge.EVENT_BUS.register((Object)new CCRenderEventHandler());
            CCRenderEventHandler.hasInit = true;
        }
    }
    
    @SubscribeEvent
    public void clientTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END) {
            ++CCRenderEventHandler.renderTime;
        }
    }
    
    @SubscribeEvent
    public void renderTick(final TickEvent.RenderTickEvent event) {
        if (event.phase == TickEvent.Phase.START) {
            CCRenderEventHandler.renderFrame = event.renderTickTime;
        }
    }
    
    @SideOnly(Side.CLIENT)
    @SubscribeEvent(priority = EventPriority.LOW)
    public void onBlockHighlight(final DrawBlockHighlightEvent event) {
        final BlockPos pos = event.getTarget().func_178782_a();
        final RayTraceResult hit = event.getTarget();
        if (hit.field_72313_a == RayTraceResult.Type.BLOCK && hit instanceof CuboidRayTraceResult) {
            event.setCanceled(true);
            RenderUtils.renderHitBox(event.getPlayer(), ((CuboidRayTraceResult)event.getTarget()).cuboid6.copy().add(pos), event.getPartialTicks());
        }
    }
    
    static {
        CCRenderEventHandler.hasInit = false;
    }
}
