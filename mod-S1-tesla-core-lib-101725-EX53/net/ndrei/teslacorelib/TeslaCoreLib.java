// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import net.ndrei.teslacorelib.netsync.TeslaCorePackets;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import java.io.File;
import net.ndrei.teslacorelib.compatibility.RFPowerProxy;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import net.minecraftforge.fml.common.ModContainer;
import org.apache.logging.log4j.LogManager;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.event.FMLConstructionEvent;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.FMLCommonHandler;
import kotlin.Deprecated;
import net.ndrei.teslacorelib.config.IModConfigFlags;
import kotlin.jvm.internal.Intrinsics;
import net.minecraft.creativetab.CreativeTabs;
import net.ndrei.teslacorelib.netsync.ITeslaCorePackets;
import net.ndrei.teslacorelib.config.TeslaCoreLibConfig;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.SidedProxy;
import kotlin.Metadata;
import net.minecraftforge.fml.common.Mod;
import net.ndrei.teslacorelib.config.IModConfigFlagsProvider;

@Mod(modid = "teslacorelib", version = "1.0.17.25", name = "Tesla Core Lib", acceptedMinecraftVersions = "1.12.2", dependencies = "required-after:forgelin@[1.7,);required-after:forge@[14.23.5.2806,);after:tesla;after:redstoneflux;after:buildcraftlib;after:mekanism", useMetadata = true, modLanguage = "kotlin", modLanguageAdapter = "net.shadowfacts.forgelin.KotlinAdapter", guiFactory = "net.ndrei.teslacorelib.config.TheGuiFactory", certificateFingerprint = "@FINGERPRINT@")
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0007J\u0010\u0010'\u001a\u00020$2\u0006\u0010%\u001a\u00020(H\u0007J\u0010\u0010)\u001a\u00020$2\u0006\u0010%\u001a\u00020*H\u0007J\u0010\u0010+\u001a\u00020$2\u0006\u0010%\u001a\u00020,H\u0007R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000f8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0010R\u001a\u0010\u0011\u001a\u00020\u0012X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\u0007X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\tR\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u001e\u0010\u001d\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006-" }, d2 = { "Lnet/ndrei/teslacorelib/TeslaCoreLib;", "Lnet/ndrei/teslacorelib/config/IModConfigFlagsProvider;", "()V", "MODID", "", "MODID$annotations", "config", "Lnet/ndrei/teslacorelib/config/TeslaCoreLibConfig;", "getConfig", "()Lnet/ndrei/teslacorelib/config/TeslaCoreLibConfig;", "creativeTab", "Lnet/minecraft/creativetab/CreativeTabs;", "getCreativeTab", "()Lnet/minecraft/creativetab/CreativeTabs;", "isClientSide", "", "()Z", "logger", "Lorg/apache/logging/log4j/Logger;", "getLogger", "()Lorg/apache/logging/log4j/Logger;", "setLogger", "(Lorg/apache/logging/log4j/Logger;)V", "modConfigFlags", "getModConfigFlags", "network", "Lnet/ndrei/teslacorelib/netsync/ITeslaCorePackets;", "getNetwork", "()Lnet/ndrei/teslacorelib/netsync/ITeslaCorePackets;", "proxy", "Lnet/ndrei/teslacorelib/CommonProxy;", "getProxy", "()Lnet/ndrei/teslacorelib/CommonProxy;", "setProxy", "(Lnet/ndrei/teslacorelib/CommonProxy;)V", "construct", "", "event", "Lnet/minecraftforge/fml/common/event/FMLConstructionEvent;", "init", "Lnet/minecraftforge/fml/common/event/FMLInitializationEvent;", "postInit", "Lnet/minecraftforge/fml/common/event/FMLPostInitializationEvent;", "preInit", "Lnet/minecraftforge/fml/common/event/FMLPreInitializationEvent;", "tesla-core-lib" })
public final class TeslaCoreLib implements IModConfigFlagsProvider
{
    @SidedProxy(clientSide = "net.ndrei.teslacorelib.ClientProxy", serverSide = "net.ndrei.teslacorelib.ServerProxy")
    @NotNull
    public static CommonProxy proxy;
    @NotNull
    public static Logger logger;
    @NotNull
    private static final TeslaCoreLibConfig config;
    @NotNull
    private static final TeslaCoreLibConfig modConfigFlags;
    @NotNull
    @java.lang.Deprecated
    public static final String MODID = "teslacorelib";
    @NotNull
    private static final ITeslaCorePackets network;
    @NotNull
    private static final CreativeTabs creativeTab;
    public static final TeslaCoreLib INSTANCE;
    
    @NotNull
    public final CommonProxy getProxy() {
        final CommonProxy proxy = TeslaCoreLib.proxy;
        if (proxy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proxy");
        }
        return proxy;
    }
    
    public final void setProxy(@NotNull final CommonProxy <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        TeslaCoreLib.proxy = <set-?>;
    }
    
    @NotNull
    public final Logger getLogger() {
        final Logger logger = TeslaCoreLib.logger;
        if (logger == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logger");
        }
        return logger;
    }
    
    public final void setLogger(@NotNull final Logger <set-?>) {
        Intrinsics.checkParameterIsNotNull((Object)<set-?>, "<set-?>");
        TeslaCoreLib.logger = <set-?>;
    }
    
    @NotNull
    public final TeslaCoreLibConfig getConfig() {
        return TeslaCoreLib.config;
    }
    
    @NotNull
    @Override
    public TeslaCoreLibConfig getModConfigFlags() {
        return TeslaCoreLib.modConfigFlags;
    }
    
    @NotNull
    public final ITeslaCorePackets getNetwork() {
        return TeslaCoreLib.network;
    }
    
    @NotNull
    public final CreativeTabs getCreativeTab() {
        return TeslaCoreLib.creativeTab;
    }
    
    public final boolean isClientSide() {
        final FMLCommonHandler instance = FMLCommonHandler.instance();
        Intrinsics.checkExpressionValueIsNotNull((Object)instance, "net.minecraftforge.fml.c\u2026LCommonHandler.instance()");
        final Side effectiveSide = instance.getEffectiveSide();
        return effectiveSide != null && effectiveSide.isClient();
    }
    
    @Mod.EventHandler
    public final void construct(@NotNull final FMLConstructionEvent event) {
        Intrinsics.checkParameterIsNotNull((Object)event, "event");
        final ModContainer activeModContainer = Loader.instance().activeModContainer();
        if (activeModContainer == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull((Object)activeModContainer, "Loader.instance().activeModContainer()!!");
        final Logger logger = LogManager.getLogger(activeModContainer.getModId());
        Intrinsics.checkExpressionValueIsNotNull((Object)logger, "LogManager.getLogger(Loa\u2026veModContainer()!!.modId)");
        TeslaCoreLib.logger = logger;
        final CommonProxy proxy = TeslaCoreLib.proxy;
        if (proxy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proxy");
        }
        proxy.construction(event);
    }
    
    @Mod.EventHandler
    public final void preInit(@NotNull final FMLPreInitializationEvent event) {
        Intrinsics.checkParameterIsNotNull((Object)event, "event");
        final TeslaCoreLibConfig config = TeslaCoreLib.config;
        final File suggestedConfigurationFile = event.getSuggestedConfigurationFile();
        Intrinsics.checkExpressionValueIsNotNull((Object)suggestedConfigurationFile, "event.suggestedConfigurationFile");
        config.init(suggestedConfigurationFile);
        RFPowerProxy.INSTANCE.setRFAvailable(Loader.isModLoaded("redstoneflux"));
        final CommonProxy proxy = TeslaCoreLib.proxy;
        if (proxy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proxy");
        }
        proxy.preInit(event);
    }
    
    @Mod.EventHandler
    public final void init(@NotNull final FMLInitializationEvent event) {
        Intrinsics.checkParameterIsNotNull((Object)event, "event");
        final CommonProxy proxy = TeslaCoreLib.proxy;
        if (proxy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proxy");
        }
        proxy.init(event);
    }
    
    @Mod.EventHandler
    public final void postInit(@NotNull final FMLPostInitializationEvent event) {
        Intrinsics.checkParameterIsNotNull((Object)event, "event");
        final CommonProxy proxy = TeslaCoreLib.proxy;
        if (proxy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("proxy");
        }
        proxy.postInit(event);
    }
    
    private TeslaCoreLib() {
    }
    
    static {
        INSTANCE = new TeslaCoreLib();
        config = TeslaCoreLibConfig.INSTANCE;
        modConfigFlags = TeslaCoreLib.config;
        network = new TeslaCorePackets("teslacorelib");
        creativeTab = (CreativeTabs)new TeslaCoreLib$creativeTab.TeslaCoreLib$creativeTab$1("tesla_core_lib");
    }
    
    @Override
    public boolean getFlag(@NotNull final String key) {
        Intrinsics.checkParameterIsNotNull((Object)key, "key");
        return DefaultImpls.getFlag(this, key);
    }
}
