// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.multiblock;

import forestry.api.multiblock.IAlvearyController;
import forestry.api.multiblock.IMultiblockController;
import forestry.core.multiblock.IMultiblockControllerInternal;
import forestry.api.climate.IClimateListener;
import net.minecraft.world.World;
import forestry.api.multiblock.IMultiblockLogicAlveary;
import forestry.core.multiblock.MultiblockLogic;

public class MultiblockLogicAlveary extends MultiblockLogic<IAlvearyControllerInternal> implements IMultiblockLogicAlveary
{
    public MultiblockLogicAlveary() {
        super(IAlvearyControllerInternal.class);
    }
    
    @Override
    public IAlvearyControllerInternal getController() {
        if (super.isConnected()) {
            return (IAlvearyControllerInternal)this.controller;
        }
        return FakeAlvearyController.instance;
    }
    
    @Override
    public IAlvearyControllerInternal createNewController(final World world) {
        return new AlvearyController(world);
    }
    
    @Override
    public void becomeMultiblockSaveDelegate() {
        super.becomeMultiblockSaveDelegate();
        final IClimateListener listener = this.getController().getClimateListener();
        listener.markLocatableDirty();
    }
    
    @Override
    public void forfeitMultiblockSaveDelegate() {
        super.forfeitMultiblockSaveDelegate();
        final IClimateListener listener = this.getController().getClimateListener();
        listener.markLocatableDirty();
    }
}
