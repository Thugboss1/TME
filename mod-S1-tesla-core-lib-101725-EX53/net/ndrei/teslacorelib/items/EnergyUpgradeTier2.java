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

@AutoRegisterItem(configFlags = { "registerAddons", "registerEnergyAddons" })
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003" }, d2 = { "Lnet/ndrei/teslacorelib/items/EnergyUpgradeTier2;", "Lnet/ndrei/teslacorelib/items/EnergyUpgrade;", "()V", "tesla-core-lib" })
public final class EnergyUpgradeTier2 extends EnergyUpgrade
{
    public static final EnergyUpgradeTier2 INSTANCE;
    
    private EnergyUpgradeTier2() {
        super(2);
    }
    
    static {
        final EnergyUpgradeTier2 energyUpgradeTier2 = INSTANCE = new EnergyUpgradeTier2();
        final CommonProxy proxy = TeslaCoreLib.INSTANCE.getProxy();
        final ProxyLoadLevel items = ProxyLoadLevel.ITEMS;
        final String simpleName = energyUpgradeTier2.getClass().getSimpleName();
        Intrinsics.checkExpressionValueIsNotNull((Object)simpleName, "this.javaClass.simpleName");
        proxy.testLoadLevel(items, simpleName);
    }
}
