// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermaldynamics.duct.entity;

import cofh.thermaldynamics.multiblock.IGridTile;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.world.World;
import cofh.thermaldynamics.multiblock.MultiBlockGridWithRoutes;

public class GridTransport extends MultiBlockGridWithRoutes<DuctUnitTransportBase, GridTransport>
{
    public GridTransport(final World world) {
        super(world);
    }
    
    public GridTransport() {
        this((World)DimensionManager.getWorld(0));
    }
    
    @Override
    public void tickGrid() {
        super.tickGrid();
    }
    
    @Override
    public boolean canAddBlock(final IGridTile aBlock) {
        return aBlock instanceof DuctUnitTransportBase;
    }
}
