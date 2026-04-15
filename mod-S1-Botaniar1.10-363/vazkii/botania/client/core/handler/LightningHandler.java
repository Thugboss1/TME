// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.client.core.handler;

import java.util.ArrayDeque;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.Iterator;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.entity.Entity;
import net.minecraft.profiler.Profiler;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.GlStateManager;
import vazkii.botania.client.fx.ParticleRenderDispatcher;
import net.minecraft.client.Minecraft;
import net.minecraftforge.client.event.RenderWorldLastEvent;
import vazkii.botania.client.fx.FXLightning;
import java.util.Deque;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(value = { Side.CLIENT }, modid = "botania")
public class LightningHandler
{
    private static final int BATCH_THRESHOLD = 200;
    private static final ResourceLocation outsideResource;
    private static final ResourceLocation insideResource;
    public static final Deque<FXLightning> queuedLightningBolts;
    
    private LightningHandler() {
    }
    
    @SubscribeEvent
    public static void onRenderWorldLast(final RenderWorldLastEvent event) {
        final Profiler profiler = Minecraft.func_71410_x().field_71424_I;
        profiler.func_76320_a("botania-particles");
        ParticleRenderDispatcher.dispatch();
        profiler.func_76320_a("redString");
        RedStringRenderer.renderAll();
        profiler.func_76318_c("lightning");
        final float frame = event.getPartialTicks();
        final Entity entity = (Entity)Minecraft.func_71410_x().field_71439_g;
        final TextureManager render = Minecraft.func_71410_x().field_71446_o;
        final double interpPosX = entity.field_70142_S + (entity.field_70165_t - entity.field_70142_S) * frame;
        final double interpPosY = entity.field_70137_T + (entity.field_70163_u - entity.field_70137_T) * frame;
        final double interpPosZ = entity.field_70136_U + (entity.field_70161_v - entity.field_70136_U) * frame;
        GlStateManager.func_179094_E();
        GlStateManager.func_179137_b(-interpPosX, -interpPosY, -interpPosZ);
        final Tessellator tessellator = Tessellator.func_178181_a();
        GlStateManager.func_179132_a(false);
        GlStateManager.func_179147_l();
        GlStateManager.func_179112_b(770, 771);
        ParticleRenderDispatcher.lightningCount = 0;
        render.func_110577_a(LightningHandler.outsideResource);
        int counter = 0;
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181711_k);
        for (final FXLightning bolt : LightningHandler.queuedLightningBolts) {
            bolt.renderBolt(0, false);
            if (counter % 200 == 199) {
                tessellator.func_78381_a();
                tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181711_k);
            }
            ++counter;
        }
        tessellator.func_78381_a();
        render.func_110577_a(LightningHandler.insideResource);
        counter = 0;
        tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181711_k);
        for (final FXLightning bolt : LightningHandler.queuedLightningBolts) {
            bolt.renderBolt(1, true);
            if (counter % 200 == 199) {
                tessellator.func_78381_a();
                tessellator.func_178180_c().func_181668_a(7, DefaultVertexFormats.field_181711_k);
            }
            ++counter;
        }
        tessellator.func_78381_a();
        LightningHandler.queuedLightningBolts.clear();
        GlStateManager.func_179084_k();
        GlStateManager.func_179132_a(true);
        GlStateManager.func_179137_b(interpPosX, interpPosY, interpPosZ);
        GlStateManager.func_179121_F();
        profiler.func_76319_b();
        profiler.func_76319_b();
    }
    
    static {
        outsideResource = new ResourceLocation("botania:textures/misc/wisp_large.png");
        insideResource = new ResourceLocation("botania:textures/misc/wisp_small.png");
        queuedLightningBolts = new ArrayDeque<FXLightning>();
    }
}
