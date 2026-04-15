// 
// Decompiled by Procyon v0.6.0
// 

package pl.asie.foamfix.coremod;

import pl.asie.foamfix.util.MethodHandleHelper;
import net.minecraft.client.renderer.BlockModelRenderer;
import net.minecraftforge.client.model.pipeline.VertexLighterSmoothAo;
import pl.asie.foamfix.coremod.injections.VertexLighterSmoothAoCheap;
import net.minecraftforge.client.model.pipeline.ForgeBlockModelRenderer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import pl.asie.foamfix.shared.FoamFixShared;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import java.lang.invoke.MethodHandle;

public class VertexLighterOverrideHandler
{
    private static final MethodHandle SMOOTH_LIGHT_GETTER;
    private static final MethodHandle SMOOTH_LIGHT_SETTER;
    private boolean isUsingMinimumLighter;
    
    @SubscribeEvent
    public void onTick(final TickEvent.ClientTickEvent event) {
        if (event.phase == TickEvent.Phase.END && FoamFixShared.isCoremod) {
            this.updateSmoothLighting();
        }
    }
    
    public void updateSmoothLighting() {
        final BlockModelRenderer bmr = Minecraft.func_71410_x().func_175602_ab().func_175019_b();
        if (bmr instanceof ForgeBlockModelRenderer && Minecraft.func_71410_x().field_71441_e == null) {
            boolean newUse = Minecraft.func_71410_x().field_71474_y.field_74348_k == 1;
            newUse &= FoamFixShared.config.clCheapMinimumLighter;
            if (this.isUsingMinimumLighter != newUse) {
                this.isUsingMinimumLighter = newUse;
                try {
                    VertexLighterOverrideHandler.SMOOTH_LIGHT_SETTER.invoke(Minecraft.func_71410_x().func_175602_ab().func_175019_b(), (Object)(this.isUsingMinimumLighter ? ThreadLocal.withInitial(() -> new VertexLighterSmoothAoCheap(Minecraft.func_71410_x().func_184125_al())) : ThreadLocal.withInitial(() -> new VertexLighterSmoothAo(Minecraft.func_71410_x().func_184125_al()))));
                }
                catch (final Throwable t) {
                    t.printStackTrace();
                }
            }
        }
    }
    
    static {
        SMOOTH_LIGHT_GETTER = MethodHandleHelper.findFieldGetter(ForgeBlockModelRenderer.class, "lighterSmooth");
        SMOOTH_LIGHT_SETTER = MethodHandleHelper.findFieldSetter(ForgeBlockModelRenderer.class, "lighterSmooth");
    }
}
