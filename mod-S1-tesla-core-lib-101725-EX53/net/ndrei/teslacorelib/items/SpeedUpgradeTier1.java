// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items;

import net.ndrei.teslacorelib.CommonProxy;
import kotlin.jvm.internal.Intrinsics;
import net.ndrei.teslacorelib.ProxyLoadLevel;
import net.ndrei.teslacorelib.TeslaCoreLib;
import kotlin.Metadata;
import net.ndrei.teslacorelib.annotations.AutoRegisterItem;

@AutoRegisterItem(configFlags = { "registerAddons", "registerSpeedAddons" })
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003" }, d2 = { "Lnet/ndrei/teslacorelib/items/SpeedUpgradeTier1;", "Lnet/ndrei/teslacorelib/items/SpeedUpgrade;", "()V", "tesla-core-lib" })
public final class SpeedUpgradeTier1 extends SpeedUpgrade
{
    public static final SpeedUpgradeTier1 INSTANCE;
    
    private SpeedUpgradeTier1() {
        super(1);
    }
    
    static {
        final SpeedUpgradeTier1 speedUpgradeTier1 = INSTANCE = new SpeedUpgradeTier1();
        final CommonProxy proxy = TeslaCoreLib.INSTANCE.getProxy();
        final ProxyLoadLevel items = ProxyLoadLevel.ITEMS;
        final String simpleName = speedUpgradeTier1.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull((Object)simpleName, "this.javaClass.simpleName");
        proxy.testLoadLevel(items, simpleName);
    }
}
