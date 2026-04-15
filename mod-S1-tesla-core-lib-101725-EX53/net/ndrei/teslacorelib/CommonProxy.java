// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib;

import net.minecraftforge.fml.relauncher.Side;
import net.ndrei.teslacorelib.gui.TeslaCoreGuiProxy;
import net.minecraftforge.fml.common.network.IGuiHandler;
import net.minecraftforge.fml.common.network.NetworkRegistry;
import net.ndrei.teslacorelib.capabilities.TeslaCoreCapabilities;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016¨\u0006\t" }, d2 = { "Lnet/ndrei/teslacorelib/CommonProxy;", "Lnet/ndrei/teslacorelib/BaseProxy;", "side", "Lnet/minecraftforge/fml/relauncher/Side;", "(Lnet/minecraftforge/fml/relauncher/Side;)V", "preInit", "", "ev", "Lnet/minecraftforge/fml/common/event/FMLPreInitializationEvent;", "tesla-core-lib" })
public abstract class CommonProxy extends BaseProxy
{
    @Override
    public void preInit(@NotNull final FMLPreInitializationEvent ev) {
        Intrinsics.checkParameterIsNotNull((Object)ev, "ev");
        super.preInit(ev);
        TeslaCoreCapabilities.INSTANCE.register();
        NetworkRegistry.INSTANCE.registerGuiHandler((Object)TeslaCoreLib.INSTANCE, (IGuiHandler)new TeslaCoreGuiProxy());
    }
    
    public CommonProxy(@NotNull final Side side) {
        Intrinsics.checkParameterIsNotNull((Object)side, "side");
        super(side);
    }
}
