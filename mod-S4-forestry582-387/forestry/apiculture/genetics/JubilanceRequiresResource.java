// 
// Decompiled by Procyon v0.6.0
// 

package forestry.apiculture.genetics;

import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.world.IBlockAccess;
import forestry.core.tiles.TileUtil;
import forestry.api.apiculture.IBeeHousing;
import forestry.api.apiculture.IBeeGenome;
import forestry.api.apiculture.IAlleleBeeSpecies;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import net.minecraft.block.state.IBlockState;
import java.util.Set;
import forestry.api.apiculture.IJubilanceProvider;

public class JubilanceRequiresResource implements IJubilanceProvider
{
    private final Set<IBlockState> acceptedBlockStates;
    
    public JubilanceRequiresResource(final IBlockState... acceptedBlockStates) {
        Collections.addAll(this.acceptedBlockStates = new HashSet<IBlockState>(), acceptedBlockStates);
    }
    
    @Override
    public boolean isJubilant(final IAlleleBeeSpecies species, final IBeeGenome genome, final IBeeHousing housing) {
        final World world = housing.getWorldObj();
        BlockPos pos = housing.getCoordinates();
        TileEntity tile;
        do {
            pos = pos.func_177977_b();
            tile = TileUtil.getTile((IBlockAccess)world, pos);
        } while (tile instanceof IBeeHousing && pos.func_177956_o() > 0);
        final IBlockState blockState = world.func_180495_p(pos);
        return this.acceptedBlockStates.contains(blockState);
    }
}
