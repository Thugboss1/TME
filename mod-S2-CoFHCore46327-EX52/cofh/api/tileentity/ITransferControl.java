// 
// Decompiled by Procyon v0.6.0
// 

package cofh.api.tileentity;

public interface ITransferControl
{
    boolean hasTransferIn();
    
    boolean hasTransferOut();
    
    boolean getTransferIn();
    
    boolean getTransferOut();
    
    boolean setTransferIn(final boolean p0);
    
    boolean setTransferOut(final boolean p0);
}
