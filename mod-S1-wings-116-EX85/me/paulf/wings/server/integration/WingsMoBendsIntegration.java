// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.integration;

import net.gobbob.mobends.client.model.ModelRendererBends;
import net.minecraft.util.math.MathHelper;
import me.paulf.wings.util.Mth;
import net.gobbob.mobends.client.event.EventHandlerRenderPlayer;
import org.lwjgl.util.vector.Vector3f;
import net.gobbob.mobends.client.model.entity.ModelBendsPlayer;
import net.minecraft.entity.player.EntityPlayer;
import net.gobbob.mobends.data.EntityData;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.client.renderer.entity.RenderPlayer;
import java.util.Map;
import net.minecraft.client.model.ModelRenderer;
import net.gobbob.mobends.animation.Animation;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import me.paulf.wings.client.renderer.LayerWings;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.model.ModelBiped;
import java.util.function.Function;
import java.util.function.Predicate;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import java.util.stream.Stream;
import net.gobbob.mobends.animatedentity.AnimatedEntity;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import me.paulf.wings.server.flight.Flight;
import me.paulf.wings.server.flight.Flights;
import me.paulf.wings.server.asm.mobends.GetMoBendsPlayerAnimationEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import me.paulf.wings.server.asm.plugin.Integration;

@Integration(id = "mobends_wings", name = "Mo' Bending Wings", condition = "required-after:wings;after:mobends@[0.24,0.25)")
public final class WingsMoBendsIntegration
{
    @SidedProxy(modId = "mobends_wings")
    private static Proxy proxy;
    
    @Mod.EventHandler
    public void init(final FMLPreInitializationEvent event) {
        WingsMoBendsIntegration.proxy.preinit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        WingsMoBendsIntegration.proxy.init();
    }
    
    static {
        WingsMoBendsIntegration.proxy = new Proxy();
    }
    
    private static class Proxy
    {
        void preinit() {
        }
        
        void init() {
        }
    }
    
    public static final class ServerProxy extends Proxy
    {
    }
    
    public static final class ClientProxy extends Proxy
    {
        @Override
        void preinit() {
            MinecraftForge.EVENT_BUS.register((Object)new Object() {
                @SubscribeEvent
                public void onGetMoBendsPlayerAnimation(final GetMoBendsPlayerAnimationEvent event) {
                    final Flight flight = Flights.get(event.getPlayer());
                    if (flight != null && flight.getFlyingAmount(1.0f) > 0.0f) {
                        event.set("wings");
                    }
                }
            });
        }
        
        @Override
        void init() {
            final AnimatedEntity ae;
            Stream.concat((Stream<?>)this.getSkinMap().values().stream(), AnimatedEntity.animatedEntities.values().stream().map(ae -> ae.renderer)).filter(RenderLivingBase.class::isInstance).map((Function<? super Object, ?>)RenderLivingBase.class::cast).filter(render -> render.func_177087_b() instanceof ModelBiped).forEach(render -> {
                final ModelRenderer body = ((ModelBiped)render.func_177087_b()).field_78115_e;
                render.func_177094_a((LayerRenderer)new LayerWings((RenderLivingBase<?>)render, (player, scale) -> {
                    body.func_78794_c(scale);
                    GlStateManager.func_179109_b(0.0f, -12.0f * scale, 0.0f);
                }));
                return;
            });
            ae = AnimatedEntity.get("player");
            ae.add((Animation)new AnimationWings());
        }
        
        Map<String, RenderPlayer> getSkinMap() {
            return AnimatedEntity.skinMap;
        }
    }
    
    private static final class AnimationWings extends Animation
    {
        public String getName() {
            return "wings";
        }
        
        public void animate(final EntityLivingBase entity, final ModelBase model, final EntityData data) {
            final EntityPlayer player = (EntityPlayer)entity;
            final Flight flight = Flights.get(player);
            if (flight != null) {
                animate((ModelBendsPlayer)model, flight);
            }
        }
        
        private static void animate(final ModelBendsPlayer model, final Flight flight) {
            bends(model.field_78115_e).pre_rotation.setSmooth(new Vector3f(0.0f, 0.0f, 0.0f), 0.5f);
            bends(model.field_78115_e).rotation.setSmooth(new Vector3f(0.0f, 0.0f, 0.0f), 0.5f);
            bends(model.field_178723_h).pre_rotation.setSmooth(new Vector3f(0.0f, 0.0f, 0.0f));
            bends(model.field_178724_i).pre_rotation.setSmooth(new Vector3f(0.0f, 0.0f, 0.0f));
            bends((ModelRenderer)model.bipedRightForeLeg).rotation.setSmoothX(4.0f, 0.1f);
            bends((ModelRenderer)model.bipedLeftForeLeg).rotation.setSmoothX(4.0f, 0.1f);
            bends((ModelRenderer)model.bipedRightForeArm).rotation.setSmoothX(-4.0f, 0.1f);
            bends((ModelRenderer)model.bipedLeftForeArm).rotation.setSmoothX(-4.0f, 0.1f);
            bends(model.field_78116_c).pre_rotation.setSmooth(new Vector3f(0.0f, 0.0f, 0.0f));
            bends(model.field_178722_k).rotation.setSmooth(new Vector3f(0.0f, 0.0f, 0.0f), 0.5f);
            bends(model.field_178721_j).rotation.setSmooth(new Vector3f(0.0f, 0.0f, 0.0f), 0.5f);
            final float amt = flight.getFlyingAmount(EventHandlerRenderPlayer.partialTicks);
            bends(model.field_78116_c).rotation.set(Mth.lerp(model.headRotationX, model.headRotationX / 4.0f - 90.0f, amt), model.headRotationY, 0.0f);
            bends(model.field_178724_i).rotation.setSmooth(new Vector3f(Mth.toDegrees(-3.2f) * amt, 0.0f, 0.0f), 1.0f);
            bends(model.field_178723_h).rotation.setSmooth(new Vector3f(Mth.toDegrees(-3.2f) * amt, 0.0f, 0.0f), 1.0f);
            if (!flight.isFlying()) {
                final float swing = model.armSwing * 0.6662f;
                final float swingAmount = Math.min(1.4f * model.armSwingAmount, 0.15f);
                final float var = swing / 3.1415927f % 2.0f;
                bends(model.field_178721_j).rotation.setSmoothX(-8.0f + 1.1f * Mth.toDegrees(MathHelper.func_76134_b(swing) * swingAmount), 0.2f);
                bends(model.field_178722_k).rotation.setSmoothX(-8.0f + 1.1f * Mth.toDegrees(MathHelper.func_76134_b(swing + 3.1415927f) * 1.4f * swingAmount), 0.2f);
                bends(model.field_178721_j).rotation.setSmoothZ(12.0f, 0.2f);
                bends(model.field_178722_k).rotation.setSmoothZ(-12.0f, 0.2f);
                bends((ModelRenderer)model.bipedLeftForeLeg).rotation.setSmoothX((var > 1.0f) ? 65.0f : -8.0f, 0.1f);
                bends((ModelRenderer)model.bipedRightForeLeg).rotation.setSmoothX((var > 1.0f) ? -8.0f : 65.0f, 0.1f);
            }
        }
        
        private static ModelRendererBends bends(final ModelRenderer renderer) {
            return (ModelRendererBends)renderer;
        }
    }
}
