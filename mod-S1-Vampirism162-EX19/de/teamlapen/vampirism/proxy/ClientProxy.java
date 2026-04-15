// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.proxy;

import de.teamlapen.vampirism.client.render.LayerVampirePlayerHead;
import net.minecraft.client.renderer.entity.RenderPlayer;
import java.util.Iterator;
import java.util.Map;
import de.teamlapen.vampirism.api.VampirismAPI;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import de.teamlapen.vampirism.client.render.LayerVampireEntity;
import net.minecraft.client.renderer.entity.RenderLivingBase;
import de.teamlapen.vampirism.VampirismMod;
import net.minecraft.util.ResourceLocation;
import net.minecraft.entity.EntityCreature;
import net.minecraft.client.renderer.entity.RenderManager;
import de.teamlapen.vampirism.client.core.ClientEventHandler;
import de.teamlapen.vampirism.client.render.RenderHandler;
import net.minecraftforge.common.MinecraftForge;
import javax.annotation.Nullable;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.entity.Entity;
import de.teamlapen.vampirism.client.core.ModKeys;
import net.minecraftforge.fml.common.event.FMLStateEvent;
import de.teamlapen.lib.lib.util.IInitListener;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.client.Minecraft;
import de.teamlapen.vampirism.core.RegistryManager;
import de.teamlapen.vampirism.client.gui.VampirismHUDOverlay;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

@SideOnly(Side.CLIENT)
public class ClientProxy extends CommonProxy
{
    private static final String TAG = "ClientProxy";
    private VampirismHUDOverlay overlay;
    
    public ClientProxy() {
        RegistryManager.setupClientRegistryManager();
    }
    
    @Override
    public float getRenderPartialTick() {
        return Minecraft.func_71410_x().func_184121_ak();
    }
    
    @Override
    public boolean isClientPlayerNull() {
        return Minecraft.func_71410_x().field_71439_g == null;
    }
    
    @Override
    public boolean isPlayerThePlayer(final EntityPlayer player) {
        return Minecraft.func_71410_x().field_71439_g.equals((Object)player);
    }
    
    @Override
    public void onInitStep(final IInitListener.Step step, final FMLStateEvent event) {
        super.onInitStep(step, event);
        RegistryManager.getRegistryManagerClient().onInitStep(step, event);
        switch (step) {
            case PRE_INIT: {
                ModKeys.register();
                this.registerSubscriptions();
            }
            case POST_INIT: {
                this.registerVampireEntityOverlays();
                break;
            }
        }
    }
    
    @Override
    public void renderScreenFullColor(final int ticksOn, final int ticksOff, final int color) {
        if (this.overlay != null) {
            this.overlay.makeRenderFullColor(ticksOn, ticksOff, color);
        }
    }
    
    @Nullable
    @Override
    public Entity getMouseOverEntity() {
        final RayTraceResult r = Minecraft.func_71410_x().field_71476_x;
        if (r == null) {
            return null;
        }
        return r.field_72308_g;
    }
    
    private void registerSubscriptions() {
        this.overlay = new VampirismHUDOverlay(Minecraft.func_71410_x());
        MinecraftForge.EVENT_BUS.register((Object)this.overlay);
        MinecraftForge.EVENT_BUS.register((Object)new RenderHandler(Minecraft.func_71410_x()));
        MinecraftForge.EVENT_BUS.register((Object)new ClientEventHandler());
    }
    
    private void registerVampireEntityOverlay(final RenderManager manager, final Class<? extends EntityCreature> clazz, final ResourceLocation loc) {
        final Render render = manager.func_78715_a((Class)clazz);
        if (render == null) {
            VampirismMod.log.e("ClientProxy", "Did not find renderer for %s", clazz);
            return;
        }
        if (!(render instanceof RenderLivingBase)) {
            VampirismMod.log.e("ClientProxy", "Renderer (%s) for %s does not extend RenderLivingEntity", clazz, render);
            return;
        }
        final RenderLivingBase rendererLiving = (RenderLivingBase)render;
        rendererLiving.func_177094_a((LayerRenderer)new LayerVampireEntity(rendererLiving, loc, true));
    }
    
    private void registerVampireEntityOverlays() {
        final RenderManager manager = Minecraft.func_71410_x().func_175598_ae();
        this.registerVampirePlayerHead(manager);
        for (final Map.Entry<Class<? extends EntityCreature>, String> entry : VampirismAPI.entityRegistry().getConvertibleOverlay().entrySet()) {
            this.registerVampireEntityOverlay(manager, entry.getKey(), new ResourceLocation((String)entry.getValue()));
        }
    }
    
    private void registerVampirePlayerHead(final RenderManager manager) {
        for (final RenderPlayer renderPlayer : manager.getSkinMap().values()) {
            renderPlayer.func_177094_a((LayerRenderer)new LayerVampirePlayerHead(renderPlayer));
        }
    }
    
    @Nullable
    @Override
    public EntityPlayer getSPPlayer() {
        return (EntityPlayer)Minecraft.func_71410_x().field_71439_g;
    }
}
