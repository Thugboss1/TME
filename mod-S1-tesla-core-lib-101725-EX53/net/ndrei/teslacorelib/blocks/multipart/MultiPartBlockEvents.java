// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.blocks.multipart;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.client.event.DrawBlockHighlightEvent;
import kotlin.Metadata;
import net.ndrei.teslacorelib.annotations.InitializeDuringConstruction;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
@InitializeDuringConstruction
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007" }, d2 = { "Lnet/ndrei/teslacorelib/blocks/multipart/MultiPartBlockEvents;", "", "()V", "drawOutline", "", "ev", "Lnet/minecraftforge/client/event/DrawBlockHighlightEvent;", "tesla-core-lib" })
public final class MultiPartBlockEvents
{
    public static final MultiPartBlockEvents INSTANCE;
    
    @SubscribeEvent
    public final void drawOutline(@NotNull final DrawBlockHighlightEvent ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        if (ev.getTarget().subHit == 42) {
            Object hitInfo;
            if (!((hitInfo = ev.getTarget().hitInfo) instanceof MultiPartRayTraceResult)) {
                hitInfo = null;
            }
            final MultiPartRayTraceResult result = (MultiPartRayTraceResult)hitInfo;
            if (result != null) {
                result.getPart().renderOutline(ev);
                if (ev.isCancelable()) {
                    ev.setCanceled(true);
                }
            }
        }
    }
    
    private MultiPartBlockEvents() {
    }
    
    static {
        MinecraftForge.EVENT_BUS.register((Object)(INSTANCE = new MultiPartBlockEvents()));
    }
}
