// 
// Decompiled by Procyon v0.6.0
// 

package net.foxmcloud.draconicadditions;

import net.foxmcloud.draconicadditions.lib.FusionCostMultiplier;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.foxmcloud.draconicadditions.integration.AE2Compat;
import net.foxmcloud.draconicadditions.lib.DARecipes;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.foxmcloud.draconicadditions.entity.EntityChaosHeart;
import net.minecraftforge.fml.common.registry.EntityRegistry;
import net.foxmcloud.draconicadditions.entity.EntityPlug;
import net.minecraft.util.ResourceLocation;
import java.util.concurrent.Callable;
import net.minecraftforge.common.capabilities.Capability;
import net.foxmcloud.draconicadditions.capabilities.ChaosInBlood;
import net.foxmcloud.draconicadditions.capabilities.ChaosInBloodStorage;
import net.foxmcloud.draconicadditions.capabilities.IChaosInBlood;
import net.minecraftforge.common.capabilities.CapabilityManager;
import net.foxmcloud.draconicadditions.handlers.DAEventHandler;
import net.minecraftforge.common.MinecraftForge;
import net.foxmcloud.draconicadditions.network.PacketChaosInjection;
import net.minecraftforge.fml.relauncher.Side;
import net.foxmcloud.draconicadditions.network.PacketOverloadBelt;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import com.brandon3055.brandonscore.registry.ModFeatureParser;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public class CommonProxy
{
    public void preInit(final FMLPreInitializationEvent event) {
        ModFeatureParser.registerModFeatures("draconicadditions");
        (DraconicAdditions.network = NetworkRegistry.INSTANCE.newSimpleChannel("DAdditionsNC")).registerMessage((Class)PacketOverloadBelt.Handler.class, (Class)PacketOverloadBelt.class, 0, Side.SERVER);
        DraconicAdditions.network.registerMessage((Class)PacketChaosInjection.Handler.class, (Class)PacketChaosInjection.class, 1, Side.SERVER);
        MinecraftForge.EVENT_BUS.register((Object)new DAEventHandler());
        CapabilityManager.INSTANCE.register((Class)IChaosInBlood.class, (Capability.IStorage)new ChaosInBloodStorage(), (Callable)ChaosInBlood::new);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicadditions", "plug"), (Class)EntityPlug.class, "draconicadditions:plug", 1, (Object)DraconicAdditions.instance, 64, 5, false);
        EntityRegistry.registerModEntity(new ResourceLocation("draconicadditions", "chaosHeart"), (Class)EntityChaosHeart.class, "draconicadditions:chaosheartitem", 2, (Object)DraconicAdditions.instance, 64, 5, false);
    }
    
    public void init(final FMLInitializationEvent event) {
        DARecipes.addRecipes();
        AE2Compat.init();
    }
    
    public void postInit(final FMLPostInitializationEvent event) {
        FusionCostMultiplier.postInit();
    }
}
