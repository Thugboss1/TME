// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.inventory;

import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\u0005¨\u0006\b" }, d2 = { "Lnet/ndrei/teslacorelib/inventory/IEnergyStatistics;", "", "averageEnergyPerTick", "", "getAverageEnergyPerTick", "()J", "lastTickEnergy", "getLastTickEnergy", "tesla-core-lib" })
public interface IEnergyStatistics
{
    long getLastTickEnergy();
    
    long getAverageEnergyPerTick();
}
