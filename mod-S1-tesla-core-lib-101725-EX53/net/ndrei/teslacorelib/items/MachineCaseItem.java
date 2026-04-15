// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.items;

import kotlin.Metadata;
import net.ndrei.teslacorelib.annotations.AutoRegisterItem;

@AutoRegisterItem(configFlags = { "registerMachineCase" })
@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c7\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003" }, d2 = { "Lnet/ndrei/teslacorelib/items/MachineCaseItem;", "Lnet/ndrei/teslacorelib/items/CoreItem;", "()V", "tesla-core-lib" })
public final class MachineCaseItem extends CoreItem
{
    public static final MachineCaseItem INSTANCE;
    
    private MachineCaseItem() {
        super("machine_case");
    }
    
    static {
        INSTANCE = new MachineCaseItem();
    }
}
