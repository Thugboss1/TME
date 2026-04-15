// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.test;

import kotlin.Metadata;
import net.ndrei.teslacorelib.tileentities.ElectricGenerator;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0014¨\u0006\u0005" }, d2 = { "Lnet/ndrei/teslacorelib/test/CreativeGeneratorEntity;", "Lnet/ndrei/teslacorelib/tileentities/ElectricGenerator;", "()V", "consumeFuel", "", "tesla-core-lib" })
public final class CreativeGeneratorEntity extends ElectricGenerator
{
    @Override
    protected long consumeFuel() {
        return 50000L;
    }
    
    public CreativeGeneratorEntity() {
        super(-2);
    }
}
