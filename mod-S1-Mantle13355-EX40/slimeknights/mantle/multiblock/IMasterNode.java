// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.multiblock;

public interface IMasterNode extends IMasterLogic, IServantLogic
{
    boolean isCurrentlyMaster();
    
    boolean isEquivalentMaster(final IMasterLogic p0);
}
