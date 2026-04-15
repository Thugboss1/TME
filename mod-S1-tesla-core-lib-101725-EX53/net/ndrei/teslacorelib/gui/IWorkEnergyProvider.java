// 
// Decompiled by Procyon v0.6.0
// 

package net.ndrei.teslacorelib.gui;

import kotlin.Metadata;

@Metadata(mv = { 1, 1, 11 }, bv = { 1, 0, 2 }, k = 1, d1 = { "\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0012\u0010\n\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\tR\u0012\u0010\f\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\t¨\u0006\u000e" }, d2 = { "Lnet/ndrei/teslacorelib/gui/IWorkEnergyProvider;", "", "hasWorkBuffer", "", "getHasWorkBuffer", "()Z", "workEnergyCapacity", "", "getWorkEnergyCapacity", "()J", "workEnergyStored", "getWorkEnergyStored", "workEnergyTick", "getWorkEnergyTick", "tesla-core-lib" })
public interface IWorkEnergyProvider
{
    boolean getHasWorkBuffer();
    
    long getWorkEnergyCapacity();
    
    long getWorkEnergyStored();
    
    long getWorkEnergyTick();
}
