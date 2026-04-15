// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.client;

import net.minecraft.entity.Entity;
import net.minecraft.client.renderer.entity.RenderTippedArrow;
import net.minecraft.util.ResourceLocation;
import net.minecraft.client.renderer.entity.RenderArrow;
import net.minecraft.client.renderer.entity.Render;
import net.minecraft.client.renderer.entity.RenderManager;
import net.minecraftforge.fml.client.FMLClientHandler;
import net.minecraft.client.audio.ISound;
import com.brandon3055.draconicevolution.blocks.reactor.ReactorEffectHandler;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorCore;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandler;
import com.brandon3055.draconicevolution.api.IENetEffectTile;
import com.brandon3055.draconicevolution.client.render.entity.RenderEntityEnderEnergyManipulator;
import com.brandon3055.draconicevolution.entity.EntityEnderEnergyManipulator;
import com.brandon3055.draconicevolution.client.render.entity.RenderLootCore;
import com.brandon3055.draconicevolution.entity.EntityLootCore;
import com.brandon3055.draconicevolution.client.render.entity.RenderCustomArrow;
import com.brandon3055.draconicevolution.entity.EntityCustomArrow;
import com.brandon3055.draconicevolution.DEConfig;
import com.brandon3055.draconicevolution.client.render.entity.RenderEntityChaosVortex;
import com.brandon3055.draconicevolution.entity.EntityChaosImplosion;
import com.brandon3055.draconicevolution.client.render.entity.RenderGuardianCrystal;
import com.brandon3055.draconicevolution.entity.EntityGuardianCrystal;
import com.brandon3055.draconicevolution.client.render.entity.RenderGuardianProjectile;
import com.brandon3055.draconicevolution.entity.EntityGuardianProjectile;
import com.brandon3055.draconicevolution.client.render.entity.RenderDragonHeart;
import com.brandon3055.draconicevolution.entity.EntityDragonHeart;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import com.brandon3055.draconicevolution.client.render.entity.RenderChaosGuardian;
import com.brandon3055.draconicevolution.entity.EntityChaosGuardian;
import codechicken.lib.packet.ICustomPacketHandler;
import codechicken.lib.packet.PacketCustom;
import com.brandon3055.draconicevolution.network.ccnetwork.ClientPacketHandler;
import java.util.Iterator;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import codechicken.lib.render.CCRenderEventHandler;
import com.brandon3055.draconicevolution.client.keybinding.KeyBindings;
import com.brandon3055.draconicevolution.client.handler.ClientEventHandler;
import com.brandon3055.draconicevolution.client.keybinding.KeyInputHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.brandon3055.draconicevolution.client.gui.modwiki.moddata.WikiDocManager;
import codechicken.lib.reflect.ObfMapping;
import com.brandon3055.draconicevolution.client.model.ArmorModelHelper;
import com.brandon3055.draconicevolution.lib.DEImageHandler;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import codechicken.lib.util.ResourceUtils;
import codechicken.lib.texture.TextureUtils;
import com.brandon3055.draconicevolution.utils.DETextures;
import net.minecraftforge.client.model.obj.OBJLoader;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.brandon3055.draconicevolution.client.render.entity.LayerContributorPerkRenderer;
import com.brandon3055.draconicevolution.CommonProxy;

public class ClientProxy extends CommonProxy
{
    public static LayerContributorPerkRenderer layerWings;
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        OBJLoader.INSTANCE.addDomain("draconicevolution");
        TextureUtils.addIconRegister((TextureUtils.IIconRegister)new DETextures());
        ResourceUtils.registerReloadListener((IResourceManagerReloadListener)new DETextures());
        DEImageHandler.init(event);
        TextureUtils.addIconRegister((TextureUtils.IIconRegister)new ArmorModelHelper());
        TextureUtils.addIconRegister((TextureUtils.IIconRegister)new DETextureCache());
        this.registerRendering();
        if (ObfMapping.obfuscated) {
            WikiDocManager.initialize();
        }
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        MinecraftForge.EVENT_BUS.register((Object)new KeyInputHandler());
        MinecraftForge.EVENT_BUS.register((Object)new ClientEventHandler());
        KeyBindings.init();
        CCRenderEventHandler.init();
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
        for (final RenderPlayer renderPlayer : Minecraft.func_71410_x().func_175598_ae().getSkinMap().values()) {
            renderPlayer.func_177094_a((LayerRenderer)(ClientProxy.layerWings = new LayerContributorPerkRenderer(renderPlayer)));
        }
    }
    
    @Override
    public void initializeNetwork() {
        super.initializeNetwork();
        PacketCustom.assignHandler((Object)"DEPCChannel", (ICustomPacketHandler)new ClientPacketHandler());
    }
    
    public void registerRendering() {
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityChaosGuardian.class, RenderChaosGuardian::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityDragonHeart.class, RenderDragonHeart::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityGuardianProjectile.class, RenderGuardianProjectile::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityGuardianCrystal.class, RenderGuardianCrystal::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityChaosImplosion.class, RenderEntityChaosVortex::new);
        if (DEConfig.disableCustomArrowModel) {
            RenderingRegistry.registerEntityRenderingHandler((Class)EntityCustomArrow.class, manager -> new RenderArrow<EntityCustomArrow>(manager) {
                protected ResourceLocation getEntityTexture(final EntityCustomArrow entity) {
                    return RenderTippedArrow.field_188305_a;
                }
            });
        }
        else {
            RenderingRegistry.registerEntityRenderingHandler((Class)EntityCustomArrow.class, RenderCustomArrow::new);
        }
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityLootCore.class, RenderLootCore::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityEnderEnergyManipulator.class, RenderEntityEnderEnergyManipulator::new);
    }
    
    @Override
    public void registerParticles() {
        DEParticles.registerClient();
    }
    
    public boolean isOp(final String paramString) {
        return Minecraft.func_71410_x().field_71441_e.func_72912_H().func_76077_q().func_77145_d();
    }
    
    @Override
    public ENetFXHandler createENetFXHandler(final IENetEffectTile tile) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            return super.createENetFXHandler(tile);
        }
        return tile.createClientFXHandler();
    }
    
    @Override
    public ReactorEffectHandler createReactorFXHandler(final TileReactorCore tile) {
        if (FMLCommonHandler.instance().getEffectiveSide() == Side.SERVER) {
            return super.createReactorFXHandler(tile);
        }
        return new ReactorEffectHandler(tile);
    }
    
    @Override
    public ISound playISound(final ISound sound) {
        FMLClientHandler.instance().getClient().func_147118_V().func_147682_a(sound);
        return sound;
    }
}
