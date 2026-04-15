// 
// Decompiled by Procyon v0.6.0
// 

package forestry.api.genetics;

import java.util.List;
import forestry.api.core.IBlockPosPredicate;
import java.util.Iterator;
import forestry.api.apiculture.IBee;
import forestry.api.apiculture.IBeeHousing;
import java.util.Collection;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.Block;

public interface IFlowerRegistry
{
    void registerGrowthRule(final IFlowerGrowthRule p0, final String... p1);
    
    void registerAcceptableFlower(final Block p0, final String... p1);
    
    void registerAcceptableFlower(final IBlockState p0, final String... p1);
    
    void registerAcceptableFlowerRule(final IFlowerAcceptableRule p0, final String... p1);
    
    void registerPlantableFlower(final IBlockState p0, final double p1, final String... p2);
    
    boolean growFlower(final String p0, final World p1, final IIndividual p2, final BlockPos p3, final Collection<IBlockState> p4);
    
    Iterator<BlockPos.MutableBlockPos> getAreaIterator(final IBeeHousing p0, final IBee p1);
    
    IBlockPosPredicate createAcceptedFlowerPredicate(final String p0);
    
    @Deprecated
    List<BlockPos> getAcceptedFlowerCoordinates(final IBeeHousing p0, final IBee p1, final String p2, final int p3);
    
    @Deprecated
    boolean isAcceptedFlower(final String p0, final World p1, final BlockPos p2);
    
    @Deprecated
    boolean growFlower(final String p0, final World p1, final IIndividual p2, final BlockPos p3);
}
