// 
// Decompiled by Procyon v0.6.0
// 

package com.meteor.extrabotany.client;

import net.minecraft.util.ResourceLocation;
import com.mojang.authlib.minecraft.MinecraftProfileTexture;
import slimeknights.tconstruct.library.materials.Material;
import com.meteor.extrabotany.client.render.entity.RenderPhantomSword;
import com.meteor.extrabotany.common.entity.EntityPhantomSword;
import com.meteor.extrabotany.client.render.entity.gaia.RenderSubspaceLance;
import com.meteor.extrabotany.common.entity.gaia.EntitySubspaceLance;
import com.meteor.extrabotany.client.render.entity.gaia.RenderVoidHerrscher;
import com.meteor.extrabotany.common.entity.gaia.EntityVoidHerrscher;
import com.meteor.extrabotany.client.render.entity.RenderVoid;
import com.meteor.extrabotany.common.entity.gaia.EntityVoid;
import com.meteor.extrabotany.client.render.entity.RenderBottledStar;
import com.meteor.extrabotany.common.entity.EntityBottledStar;
import com.meteor.extrabotany.client.render.entity.judah.RenderJudahSpear;
import com.meteor.extrabotany.common.entity.judah.EntityJudahSpear;
import com.meteor.extrabotany.client.render.entity.judah.RenderJudahOath;
import com.meteor.extrabotany.common.entity.judah.EntityJudahOath;
import com.meteor.extrabotany.client.render.entity.RenderSubspaceSpear;
import com.meteor.extrabotany.common.entity.EntitySubspaceSpear;
import com.meteor.extrabotany.client.render.entity.RenderSubspace;
import com.meteor.extrabotany.common.entity.EntitySubspace;
import com.meteor.extrabotany.client.render.entity.RenderMagicArrow;
import com.meteor.extrabotany.common.entity.EntityMagicArrow;
import com.meteor.extrabotany.client.render.entity.gaia.RenderDomain;
import com.meteor.extrabotany.common.entity.gaia.EntityDomain;
import com.meteor.extrabotany.client.render.entity.gaia.RenderSwordDomain;
import com.meteor.extrabotany.common.entity.gaia.EntitySwordDomain;
import com.meteor.extrabotany.client.render.entity.RenderSplashGrenade;
import com.meteor.extrabotany.common.entity.EntitySplashGrenade;
import com.meteor.extrabotany.client.render.entity.gaia.RenderGaiaIII;
import com.meteor.extrabotany.common.entity.gaia.EntityGaiaIII;
import com.meteor.extrabotany.client.render.entity.gaia.RenderSkullMinion;
import com.meteor.extrabotany.common.entity.gaia.EntitySkullMinion;
import com.meteor.extrabotany.client.render.entity.gaia.RenderSkullLandmine;
import com.meteor.extrabotany.common.entity.gaia.EntitySkullLandmine;
import com.meteor.extrabotany.client.render.entity.gaia.RenderSkullMissile;
import com.meteor.extrabotany.common.entity.gaia.EntitySkullMissile;
import com.meteor.extrabotany.client.render.entity.RenderFlowerWeapon;
import com.meteor.extrabotany.common.entity.EntityFlowerWeapon;
import com.meteor.extrabotany.client.render.entity.RenderFlyingBoat;
import com.meteor.extrabotany.common.entity.EntityFlyingBoat;
import net.minecraftforge.fml.client.registry.RenderingRegistry;
import com.meteor.extrabotany.client.render.entity.RenderDarkPixie;
import com.meteor.extrabotany.common.entity.EntityDarkPixie;
import com.meteor.extrabotany.client.render.tile.RenderChargePad;
import com.meteor.extrabotany.common.block.tile.TileChargePad;
import com.meteor.extrabotany.client.render.tile.RenderQuantumManaBuffer;
import com.meteor.extrabotany.common.block.tile.TileQuantumManaBuffer;
import com.meteor.extrabotany.client.render.tile.RenderLivingrockBarrel;
import com.meteor.extrabotany.common.block.tile.TileLivingrockBarrel;
import com.meteor.extrabotany.client.render.tile.RenderCocoonDesire;
import com.meteor.extrabotany.common.block.tile.TileCocoonDesire;
import net.minecraft.client.renderer.tileentity.TileEntitySpecialRenderer;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import com.meteor.extrabotany.client.render.tile.RenderPedestal;
import com.meteor.extrabotany.common.block.tile.TilePedestal;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import java.util.Map;
import net.minecraft.client.renderer.entity.layers.LayerRenderer;
import com.meteor.extrabotany.client.render.CosmeticItemRenderLayer;
import net.minecraft.client.renderer.entity.RenderPlayer;
import java.time.Month;
import java.time.LocalDateTime;
import com.meteor.extrabotany.client.core.handler.ColorHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.io.IOException;
import com.meteor.extrabotany.ExtraBotany;
import com.meteor.extrabotany.client.core.handler.EventHandlerClient;
import com.meteor.extrabotany.client.core.handler.MiscellaneousIcons;
import net.minecraftforge.common.MinecraftForge;
import com.meteor.extrabotany.common.core.handler.PersistentVariableHandler;
import java.io.File;
import net.minecraft.client.Minecraft;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import com.google.common.collect.Sets;
import com.mojang.authlib.GameProfile;
import java.util.Set;
import com.meteor.extrabotany.common.CommonProxy;

public class ClientProxy extends CommonProxy
{
    public static boolean christmas;
    public static boolean halloween;
    private final Set<GameProfile> skinRequested;
    
    public ClientProxy() {
        this.skinRequested = Sets.newHashSet();
    }
    
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
        super.preInit(event);
        PersistentVariableHandler.setCacheFile(new File(Minecraft.func_71410_x().field_71412_D, "ExtraBotanyVars.dat"));
        Minecraft.func_71410_x().func_152344_a(() -> this.loadAndSave());
        MinecraftForge.EVENT_BUS.register((Object)MiscellaneousIcons.INSTANCE);
        MinecraftForge.EVENT_BUS.register((Object)EventHandlerClient.INSTANCE);
        this.initRenderers();
    }
    
    public void loadAndSave() {
        try {
            PersistentVariableHandler.load();
            PersistentVariableHandler.save();
        }
        catch (final IOException e) {
            ExtraBotany.logger.fatal("Persistent Variables couldn't load!!");
        }
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
        super.init(event);
        ColorHandler.init();
        final LocalDateTime now = LocalDateTime.now();
        if ((now.getMonth() == Month.DECEMBER && now.getDayOfMonth() >= 16) || (now.getMonth() == Month.JANUARY && now.getDayOfMonth() <= 2)) {
            ClientProxy.christmas = true;
        }
        if (now.getMonth() == Month.OCTOBER) {
            ClientProxy.halloween = true;
        }
        if (ClientProxy.halloween) {
            ExtraBotany.logger.info("Trick or treat?");
        }
        if (ClientProxy.christmas) {
            ExtraBotany.logger.info("Happy Christmas!");
        }
        final Map<String, RenderPlayer> skinMap = Minecraft.func_71410_x().func_175598_ae().getSkinMap();
        RenderPlayer render = skinMap.get("default");
        render.func_177094_a((LayerRenderer)new CosmeticItemRenderLayer());
        render = skinMap.get("slim");
        render.func_177094_a((LayerRenderer)new CosmeticItemRenderLayer());
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
        super.postInit(event);
    }
    
    private void initRenderers() {
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TilePedestal.class, (TileEntitySpecialRenderer)new RenderPedestal());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileCocoonDesire.class, (TileEntitySpecialRenderer)new RenderCocoonDesire());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileLivingrockBarrel.class, (TileEntitySpecialRenderer)new RenderLivingrockBarrel());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileQuantumManaBuffer.class, (TileEntitySpecialRenderer)new RenderQuantumManaBuffer());
        ClientRegistry.bindTileEntitySpecialRenderer((Class)TileChargePad.class, (TileEntitySpecialRenderer)new RenderChargePad());
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityDarkPixie.class, RenderDarkPixie::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityFlyingBoat.class, RenderFlyingBoat::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityFlowerWeapon.class, RenderFlowerWeapon::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySkullMissile.class, RenderSkullMissile::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySkullLandmine.class, RenderSkullLandmine::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySkullMinion.class, RenderSkullMinion::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityGaiaIII.class, RenderGaiaIII::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySplashGrenade.class, RenderSplashGrenade::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySwordDomain.class, RenderSwordDomain::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityDomain.class, RenderDomain::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityMagicArrow.class, RenderMagicArrow::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySubspace.class, RenderSubspace::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySubspaceSpear.class, RenderSubspaceSpear::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityJudahOath.class, RenderJudahOath::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityJudahSpear.class, RenderJudahSpear::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityBottledStar.class, RenderBottledStar::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityVoid.class, RenderVoid::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityVoidHerrscher.class, RenderVoidHerrscher::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntitySubspaceLance.class, RenderSubspaceLance::new);
        RenderingRegistry.registerEntityRenderingHandler((Class)EntityPhantomSword.class, RenderPhantomSword::new);
    }
    
    @Override
    public void setTinkersRenderColor(final Material material, final int color) {
        material.setRenderInfo(color);
    }
    
    @Override
    public void preloadSkin(final GameProfile customSkin) {
        if (!this.skinRequested.contains(customSkin)) {
            Minecraft.func_71410_x().func_152342_ad().func_152790_a(customSkin, (typeIn, location, profileTexture) -> {}, true);
            this.skinRequested.add(customSkin);
        }
    }
    
    static {
        ClientProxy.christmas = false;
        ClientProxy.halloween = false;
    }
}
