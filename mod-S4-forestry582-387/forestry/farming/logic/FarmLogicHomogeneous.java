// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraft.block.state.IBlockState;
import java.util.Collection;
import forestry.core.utils.BlockUtil;
import forestry.api.farming.ISoil;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import java.util.Iterator;
import forestry.api.farming.IFarmable;
import forestry.api.farming.IFarmProperties;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;

public abstract class FarmLogicHomogeneous extends FarmLogicSoil
{
    protected NonNullList<ItemStack> produce;
    
    public FarmLogicHomogeneous(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
        this.produce = (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public boolean isAcceptedGermling(final ItemStack itemstack) {
        for (final IFarmable germling : this.getFarmables()) {
            if (germling.isGermling(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean isAcceptedWindfall(final ItemStack itemstack) {
        for (final IFarmable germling : this.getFarmables()) {
            if (germling.isWindfall(itemstack)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean trySetCrop(final World world, final IFarmHousing farmHousing, final BlockPos position, final FarmDirection direction) {
        for (final IFarmable candidate : this.getFarmables()) {
            if (farmHousing.plantGermling(candidate, world, position, direction)) {
                return true;
            }
        }
        return false;
    }
    
    @Override
    public boolean cultivate(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        return this.maintainSoil(world, farmHousing, pos, direction, extent) || this.maintainGermlings(world, farmHousing, pos.func_177984_a(), direction, extent);
    }
    
    private boolean maintainSoil(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        if (!farmHousing.canPlantSoil(this.isManual)) {
            return false;
        }
        for (final ISoil soil : this.getSoils()) {
            final NonNullList<ItemStack> resources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            resources.add((Object)soil.getResource());
            if (!farmHousing.getFarmInventory().hasResources(resources)) {
                continue;
            }
            int i = 0;
            while (i < extent) {
                final BlockPos position = this.translateWithOffset(pos, direction, i);
                final IBlockState soilState = world.func_180495_p(position);
                if (!world.func_175667_e(position)) {
                    break;
                }
                if (farmHousing.isValidPlatform(world, pos)) {
                    break;
                }
                if (BlockUtil.isBreakableBlock(soilState, world, pos) && !this.isAcceptedSoil(soilState)) {
                    final BlockPos platformPosition = position.func_177977_b();
                    if (!farmHousing.isValidPlatform(world, platformPosition)) {
                        break;
                    }
                    this.produce.addAll((Collection)BlockUtil.getBlockDrops(world, position));
                    BlockUtil.setBlockWithPlaceSound(world, position, soil.getSoilState());
                    farmHousing.getFarmInventory().removeResources(resources);
                    return true;
                }
                else {
                    ++i;
                }
            }
        }
        return false;
    }
    
    protected abstract boolean maintainGermlings(final World p0, final IFarmHousing p1, final BlockPos p2, final FarmDirection p3, final int p4);
}
