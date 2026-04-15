// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.farming;

import net.minecraft.world.World;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.util.math.Vec3i;
import net.minecraft.util.math.BlockPos;
import forestry.api.core.IErrorLogicSource;

public interface IFarmHousing extends IErrorLogicSource
{
    BlockPos getCoords();
    
    Vec3i getArea();
    
    Vec3i getOffset();
    
    boolean doWork();
    
    boolean hasLiquid(final FluidStack p0);
    
    void removeLiquid(final FluidStack p0);
    
    @Deprecated
    boolean plantGermling(final IFarmable p0, final World p1, final BlockPos p2);
    
    default boolean plantGermling(final IFarmable farmable, final World world, final BlockPos pos, final FarmDirection direction) {
        return this.plantGermling(farmable, world, pos);
    }
    
    default boolean isValidPlatform(final World world, final BlockPos pos) {
        return false;
    }
    
    default boolean isSquare() {
        return false;
    }
    
    default boolean canPlantSoil(final boolean manual) {
        return !manual;
    }
    
    IFarmInventory getFarmInventory();
    
    void setFarmLogic(final FarmDirection p0, final IFarmLogic p1);
    
    void resetFarmLogic(final FarmDirection p0);
    
    IFarmLogic getFarmLogic(final FarmDirection p0);
    
    int getStoredFertilizerScaled(final int p0);
}
