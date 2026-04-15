// 
// Decompiled by Procyon v0.6.0
// 

package me.paulf.wings.server.integration;

import net.minecraft.entity.EntityLivingBase;
import net.ilexiconn.llibrary.client.model.tools.AdvancedModelRenderer;
import net.minecraft.client.model.ModelBase;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import me.paulf.wings.client.renderer.LayerWings;
import net.minecraft.client.renderer.GlStateManager;
import com.bobmowzie.mowziesmobs.client.model.entity.ModelWroughtnaut;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import com.bobmowzie.mowziesmobs.server.entity.wroughtnaut.EntityWroughtnaut;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.SidedProxy;
import me.paulf.wings.server.asm.plugin.Integration;

@Integration(id = "mowzies_wings", name = "Mowzie's Wings", condition = "required-after:wings;after:mowziesmobs")
public final class MowziesMobsIntegration
{
    @SidedProxy(modId = "mowzies_wings")
    private static Proxy proxy;
    
    @Mod.EventHandler
    public void init(final FMLPreInitializationEvent event) {
        MowziesMobsIntegration.proxy.preinit();
    }
    
    @Mod.EventHandler
    public void init(final FMLInitializationEvent event) {
        MowziesMobsIntegration.proxy.init();
    }
    
    static {
        MowziesMobsIntegration.proxy = new Proxy();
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
        void init() {
            super.init();
            final Render<?> render = (Render<?>)Minecraft.func_71410_x().func_175598_ae().func_78715_a((Class)EntityWroughtnaut.class);
            if (render instanceof RenderLivingBase) {
                final RenderLivingBase<?> living = (RenderLivingBase<?>)render;
                final ModelBase model = living.func_177087_b();
                if (model instanceof ModelWroughtnaut) {
                    final AdvancedModelRenderer chest = ((ModelWroughtnaut)model).chest;
                    living.func_177094_a((LayerRenderer)new LayerWings(living, (player, scale) -> {
                        chest.parentedPostRender(scale);
                        GlStateManager.func_179109_b(0.0f, 9.0f * scale, 18.0f * scale);
                        GlStateManager.func_179114_b(-35.0f, 1.0f, 0.0f, 0.0f);
                    }));
                }
            }
        }
    }
}
