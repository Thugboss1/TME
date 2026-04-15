// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution;

import net.minecraft.client.audio.ISound;
import com.brandon3055.draconicevolution.blocks.reactor.ReactorEffectHandler;
import com.brandon3055.draconicevolution.blocks.reactor.tileentity.TileReactorCore;
import com.brandon3055.draconicevolution.blocks.energynet.rendering.ENetFXHandler;
import com.brandon3055.draconicevolution.api.IENetEffectTile;
import com.brandon3055.draconicevolution.client.DEParticles;
import com.brandon3055.draconicevolution.entity.EntityEnderEnergyManipulator;
import com.brandon3055.draconicevolution.entity.EntityLootCore;
import com.brandon3055.draconicevolution.entity.EntityCustomArrow;
import com.brandon3055.draconicevolution.entity.EntityChaosImplosion;
import com.brandon3055.draconicevolution.entity.EntityGuardianCrystal;
import com.brandon3055.draconicevolution.entity.EntityGuardianProjectile;
import com.brandon3055.draconicevolution.entity.EntityChaosGuardian;
import com.brandon3055.draconicevolution.entity.EntityDragonHeart;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import com.brandon3055.draconicevolution.entity.EntityPersistentItem;
import net.minecraft.util.ResourceLocation;
import com.brandon3055.draconicevolution.handlers.CustomArmorHandler;
import com.brandon3055.draconicevolution.handlers.DEEventHandler;
import net.minecraftforge.common.MinecraftForge;
import codechicken.lib.packet.ICustomPacketHandler;
import codechicken.lib.packet.PacketCustom;
import com.brandon3055.draconicevolution.network.ccnetwork.ServerPacketHandler;
import com.brandon3055.draconicevolution.network.PacketParticleGenerator;
import com.brandon3055.draconicevolution.network.PacketDislocatorUpdateRequest;
import com.brandon3055.draconicevolution.network.PacketExplosionFX;
import com.brandon3055.draconicevolution.network.CrystalUpdateBatcher;
import com.brandon3055.draconicevolution.network.PacketContributor;
import com.brandon3055.draconicevolution.network.PacketToolProfile;
import com.brandon3055.draconicevolution.network.PacketLootSync;
import com.brandon3055.draconicevolution.network.PacketPlaceItem;
import com.brandon3055.draconicevolution.network.PacketDislocator;
import com.brandon3055.draconicevolution.network.PacketShieldHit;
import com.brandon3055.draconicevolution.network.PacketPlaySound;
import com.brandon3055.draconicevolution.network.PacketConfigureTool;
import net.minecraftforge.fml.relauncher.Side;
import com.brandon3055.draconicevolution.network.PacketSimpleBoolean;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.brandon3055.draconicevolution.achievements.Achievements;
import com.brandon3055.draconicevolution.lib.OreDoublingRegistry;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import com.brandon3055.draconicevolution.entity.DragonChunkLoader;
import com.brandon3055.draconicevolution.integration.ModHelper;
import com.brandon3055.draconicevolution.integration.computers.CCOCIntegration;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import com.brandon3055.draconicevolution.utils.LogHelper;
import net.minecraftforge.common.capabilities.Capability;
import com.brandon3055.draconicevolution.capabilities.ShieldState;
import com.brandon3055.draconicevolution.capabilities.ShieldStateStorage;
import com.brandon3055.draconicevolution.capabilities.IShieldState;
import net.minecraftforge.common.capabilities.CapabilityManager;
import com.brandon3055.draconicevolution.integration.AE2Compat;
import com.brandon3055.draconicevolution.magic.EnchantmentReaper;
import com.brandon3055.draconicevolution.handlers.ContributorHandler;
import com.brandon3055.draconicevolution.lib.RecipeManager;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        RecipeManager.initialize();
        this.registerEventListeners(event.getSide());
        ContributorHandler.init();
        this.initializeNetwork();
        EnchantmentReaper.init();
        AE2Compat.init();
        CapabilityManager.INSTANCE.register((Class)IShieldState.class, (Capability.IStorage)new ShieldStateStorage(), (Class)ShieldState.class);
        this.registerEntities();
        LogHelper.info((Object)"Finished PreInitialization");
    }
    
    public void init(final FMLInitializationEvent event) {
        CCOCIntegration.init();
        ModHelper.init();
        DragonChunkLoader.init();
        LogHelper.info((Object)"Finished Initialization");
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
        OreDoublingRegistry.init();
        Achievements.registerAchievementPane();
        RecipeManager.loadJsonRecipeModifications();
        LogHelper.info((Object)"Finished PostInitialization");
    }
    
    public void initializeNetwork() {
        (DraconicEvolution.network = NetworkRegistry.INSTANCE.newSimpleChannel("DEvolutionNC")).registerMessage((Class)PacketSimpleBoolean.Handler.class, (Class)PacketSimpleBoolean.class, 0, Side.SERVER);
        DraconicEvolution.network.registerMessage((Class)PacketConfigureTool.Handler.class, (Class)PacketConfigureTool.class, 1, Side.SERVER);
        DraconicEvolution.network.registerMessage((Class)PacketPlaySound.Handler.class, (Class)PacketPlaySound.class, 2, Side.CLIENT);
        DraconicEvolution.network.registerMessage((Class)PacketShieldHit.Handler.class, (Class)PacketShieldHit.class, 3, Side.CLIENT);
        DraconicEvolution.network.registerMessage((Class)PacketDislocator.Handler.class, (Class)PacketDislocator.class, 4, Side.SERVER);
        DraconicEvolution.network.registerMessage((Class)PacketPlaceItem.Handler.class, (Class)PacketPlaceItem.class, 5, Side.SERVER);
        DraconicEvolution.network.registerMessage((Class)PacketLootSync.Handler.class, (Class)PacketLootSync.class, 6, Side.CLIENT);
        DraconicEvolution.network.registerMessage((Class)PacketToolProfile.Handler.class, (Class)PacketToolProfile.class, 7, Side.SERVER);
        DraconicEvolution.network.registerMessage((Class)PacketContributor.Handler.class, (Class)PacketContributor.class, 8, Side.CLIENT);
        DraconicEvolution.network.registerMessage((Class)PacketContributor.Handler.class, (Class)PacketContributor.class, 9, Side.SERVER);
        DraconicEvolution.network.registerMessage((Class)CrystalUpdateBatcher.Handler.class, (Class)CrystalUpdateBatcher.class, 10, Side.CLIENT);
        DraconicEvolution.network.registerMessage((Class)PacketExplosionFX.Handler.class, (Class)PacketExplosionFX.class, 11, Side.CLIENT);
        DraconicEvolution.network.registerMessage((Class)PacketDislocatorUpdateRequest.Handler.class, (Class)PacketDislocatorUpdateRequest.class, 12, Side.CLIENT);
        DraconicEvolution.network.registerMessage((Class)PacketDislocatorUpdateRequest.Handler.class, (Class)PacketDislocatorUpdateRequest.class, 13, Side.SERVER);
        DraconicEvolution.network.registerMessage((Class)PacketParticleGenerator.Handler.class, (Class)PacketParticleGenerator.class, 14, Side.SERVER);
        PacketCustom.assignHandler((Object)"DEPCChannel", (ICustomPacketHandler)new ServerPacketHandler());
    }
    
    public void registerEventListeners(final Side s) {
        MinecraftForge.EVENT_BUS.register((Object)new DEEventHandler());
        MinecraftForge.EVENT_BUS.register((Object)new Achievements());
        MinecraftForge.EVENT_BUS.register((Object)new CustomArmorHandler());
    }
    
    public void registerEntities() {
        EntityRegistry.registerModEntity(new ResourceLocation("draconicevolution", "PersistentItem"), (Class)EntityPersistentItem.class, "draconicevolution:PersistentItem", 1, (Object)DraconicEvolution.instance, 64, 5, true);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicevolution", "DragonHeartItem"), (Class)EntityDragonHeart.class, "draconicevolution:DragonHeartItem", 5, (Object)DraconicEvolution.instance, 128, 5, true);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicevolution", "ChaosGuardian"), (Class)EntityChaosGuardian.class, "draconicevolution:ChaosGuardian", 6, (Object)DraconicEvolution.instance, 512, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicevolution", "GuardianProjectile"), (Class)EntityGuardianProjectile.class, "draconicevolution:GuardianProjectile", 7, (Object)DraconicEvolution.instance, 256, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicevolution", "GuardianCrystal"), (Class)EntityGuardianCrystal.class, "draconicevolution:GuardianCrystal", 8, (Object)DraconicEvolution.instance, 256, 5, false);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicevolution", "EntityChaosEnergyVortex"), (Class)EntityChaosImplosion.class, "draconicevolution:EntityChaosEnergyVortex", 10, (Object)DraconicEvolution.instance, 512, 5, true);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicevolution", "CustomArrow"), (Class)EntityCustomArrow.class, "draconicevolution:CustomArrow", 11, (Object)DraconicEvolution.instance, 128, 1, true);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicevolution", "LootCore"), (Class)EntityLootCore.class, "draconicevolution:LootCore", 12, (Object)DraconicEvolution.instance, 64, 5, true);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicevolution", "EnderEnergyManipulator"), (Class)EntityEnderEnergyManipulator.class, "draconicevolution:EnderEnergyManipulator", 13, (Object)DraconicEvolution.instance, 128, 5, true);
    }
    
    public void registerParticles() {
        DEParticles.registerServer();
    }
    
    public ENetFXHandler createENetFXHandler(final IENetEffectTile tile) {
        return tile.createServerFXHandler();
    }
    
    public ReactorEffectHandler createReactorFXHandler(final TileReactorCore tile) {
        return null;
    }
    
    public ISound playISound(final ISound sound) {
        return null;
    }
}
