// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/FluidTankType;", "", "canDrain", "", "canFill", "(Ljava/lang/String;IZZ)V", "getCanDrain", "()Z", "getCanFill", "INPUT", "OUTPUT", "BOTH", "tesla-core-lib" })
public enum FluidTankType
{
    INPUT(false, true), 
    OUTPUT(true, false), 
    BOTH(true, true);
    
    private final boolean canDrain;
    private final boolean canFill;
    
    public final boolean getCanDrain() {
        return this.canDrain;
    }
    
    public final boolean getCanFill() {
        return this.canFill;
    }
    
    protected FluidTankType(final boolean canDrain, final boolean canFill) {
        this.canDrain = canDrain;
        this.canFill = canFill;
    }
}
