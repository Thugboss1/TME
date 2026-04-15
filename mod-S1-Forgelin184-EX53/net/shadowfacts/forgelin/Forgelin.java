// 
// Decompiled by Procyon v0.6.0
// 

package net.shadowfacts.forgelin;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.common.discovery.ASMDataTable;
import java.util.Iterator;
import java.util.List;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.ModContainer;
import net.minecraftforge.fml.common.Loader;
import kotlin.jvm.internal.Intrinsics;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;
import net.minecraftforge.fml.common.Mod;

@Mod(modid = "forgelin", name = "Forgelin", version = "1.8.4", acceptableRemoteVersions = "*", acceptedMinecraftVersions = "*", modLanguageAdapter = "net.shadowfacts.forgelin.KotlinAdapter")
@Metadata(mv = { 1, 1, 15 }, bv = { 1, 0, 3 }, k = 1, d1 = { "\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b" }, d2 = { "Lnet/shadowfacts/forgelin/Forgelin;", "", "()V", "MOD_ID", "", "NAME", "VERSION", "onPreInit", "", "event", "Lnet/minecraftforge/fml/common/event/FMLPreInitializationEvent;", "Forgelin" })
public final class Forgelin
{
    @NotNull
    public static final String MOD_ID = "forgelin";
    @NotNull
    public static final String NAME = "Forgelin";
    @NotNull
    public static final String VERSION = "1.8.4";
    public static final Forgelin INSTANCE;
    
    @Mod.EventHandler
    public final void onPreInit(@NotNull final FMLPreInitializationEvent event) {
        Intrinsics.checkParameterIsNotNull(event, "event");
        final Loader instance = Loader.instance();
        Intrinsics.checkExpressionValueIsNotNull(instance, "Loader.instance()");
        final List modList = instance.getModList();
        Intrinsics.checkExpressionValueIsNotNull(modList, "Loader.instance().modList");
        final Iterable $this$forEach$iv = modList;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final ModContainer it = (ModContainer)element$iv;
            final int n = 0;
            final ForgelinAutomaticEventSubscriber instance2 = ForgelinAutomaticEventSubscriber.INSTANCE;
            final ModContainer modContainer = it;
            Intrinsics.checkExpressionValueIsNotNull(modContainer, "it");
            final ASMDataTable asmData = event.getAsmData();
            Intrinsics.checkExpressionValueIsNotNull(asmData, "event.asmData");
            final FMLCommonHandler instance3 = FMLCommonHandler.instance();
            Intrinsics.checkExpressionValueIsNotNull(instance3, "FMLCommonHandler.instance()");
            final Side side = instance3.getSide();
            Intrinsics.checkExpressionValueIsNotNull(side, "FMLCommonHandler.instance().side");
            instance2.subscribeAutomatic(modContainer, asmData, side);
        }
    }
    
    private Forgelin() {
    }
    
    static {
        INSTANCE = new Forgelin();
    }
}
