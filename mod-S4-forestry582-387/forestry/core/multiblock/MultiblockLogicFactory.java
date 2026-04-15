// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.multiblock;

import forestry.farming.multiblock.MultiblockLogicFarm;
import forestry.api.multiblock.IMultiblockLogicFarm;
import forestry.apiculture.multiblock.MultiblockLogicAlveary;
import forestry.api.multiblock.IMultiblockLogicAlveary;
import forestry.api.multiblock.IMultiblockLogicFactory;

public class MultiblockLogicFactory implements IMultiblockLogicFactory
{
    @Override
    public IMultiblockLogicAlveary createAlvearyLogic() {
        return new MultiblockLogicAlveary();
    }
    
    @Override
    public IMultiblockLogicFarm createFarmLogic() {
        return new MultiblockLogicFarm();
    }
}
