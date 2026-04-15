// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.multiblock;

import forestry.api.apiculture.IBeeListener;
import forestry.api.apiculture.IBeeModifier;
import forestry.api.climate.IClimateControlled;

public interface IAlvearyComponent<T extends IMultiblockLogicAlveary> extends IMultiblockComponent
{
    T getMultiblockLogic();
    
    public interface Active extends IAlvearyComponent
    {
        void updateServer(final int p0);
        
        void updateClient(final int p0);
    }
    
    public interface Climatiser extends IAlvearyComponent
    {
        void changeClimate(final int p0, final IClimateControlled p1);
    }
    
    public interface BeeModifier extends IAlvearyComponent
    {
        IBeeModifier getBeeModifier();
    }
    
    public interface BeeListener extends IAlvearyComponent
    {
        IBeeListener getBeeListener();
    }
}
