// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items;

import net.ndrei.teslacorelib.CommonProxy;
import net.ndrei.teslacorelib.ProxyLoadLevel;
import net.ndrei.teslacorelib.TeslaCoreLib;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004¨\u0006\u0005" }, d2 = { "Lnet/ndrei/teslacorelib/items/CoreItem;", "Lnet/ndrei/teslacorelib/items/RegisteredItem;", "registryName", "", "(Ljava/lang/String;)V", "tesla-core-lib" })
public abstract class CoreItem extends RegisteredItem
{
    public CoreItem(@NotNull final String registryName) {
        Intrinsics.checkParameterIsNotNull((Object)registryName, "registryName");
        super("teslacorelib", TeslaCoreLib.INSTANCE.getCreativeTab(), registryName);
        final CommonProxy proxy = TeslaCoreLib.INSTANCE.getProxy();
        final ProxyLoadLevel items = ProxyLoadLevel.ITEMS;
        final String simpleName = this.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull((Object)simpleName, "this.javaClass.simpleName");
        proxy.testLoadLevel(items, simpleName);
    }
}
