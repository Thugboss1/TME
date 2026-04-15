// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.multiblock;

import forestry.api.multiblock.IFarmController;
import forestry.api.multiblock.IMultiblockController;
import forestry.core.multiblock.IMultiblockControllerInternal;
import net.minecraft.world.World;
import forestry.api.multiblock.IMultiblockLogicFarm;
import forestry.core.multiblock.MultiblockLogic;

public class MultiblockLogicFarm extends MultiblockLogic<IFarmControllerInternal> implements IMultiblockLogicFarm
{
    public MultiblockLogicFarm() {
        super(IFarmControllerInternal.class);
    }
    
    @Override
    public IFarmControllerInternal getController() {
        if (this.controller != null) {
            return (IFarmControllerInternal)this.controller;
        }
        return FakeFarmController.instance;
    }
    
    @Override
    public IFarmControllerInternal createNewController(final World world) {
        return new FarmController(world);
    }
}
