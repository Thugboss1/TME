// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.multiblock;

import forestry.api.farming.IFarmListener;

public interface IFarmComponent<T extends IMultiblockLogicFarm> extends IMultiblockComponent
{
    T getMultiblockLogic();
    
    public interface Active extends IFarmComponent
    {
        void updateServer(final int p0);
        
        void updateClient(final int p0);
    }
    
    public interface Listener extends IFarmComponent
    {
        IFarmListener getFarmListener();
    }
}
