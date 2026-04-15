// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic;

import net.minecraftforge.fluids.FluidRegistry;
import net.minecraft.init.Blocks;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.Collection;
import forestry.core.utils.BlockUtil;
import forestry.api.farming.ISoil;
import forestry.api.farming.FarmDirection;
import net.minecraft.util.math.BlockPos;
import forestry.api.farming.IFarmHousing;
import net.minecraft.world.World;
import forestry.api.farming.IFarmProperties;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraftforge.fluids.FluidStack;

public abstract class FarmLogicWatered extends FarmLogicSoil
{
    private static final FluidStack STACK_WATER;
    protected NonNullList<ItemStack> produce;
    
    public FarmLogicWatered(final IFarmProperties properties, final boolean isManual) {
        super(properties, isManual);
        this.produce = (NonNullList<ItemStack>)NonNullList.func_191196_a();
    }
    
    @Override
    public int getFertilizerConsumption() {
        return 5;
    }
    
    @Override
    public int getWaterConsumption(final float hydrationModifier) {
        return (int)(20.0f * hydrationModifier);
    }
    
    @Override
    public NonNullList<ItemStack> collect(final World world, final IFarmHousing farmHousing) {
        final NonNullList<ItemStack> products = this.produce;
        this.produce = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        return products;
    }
    
    @Override
    public boolean cultivate(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        return this.maintainSoil(world, farmHousing, pos, direction, extent) || (!this.isManual && this.maintainWater(world, farmHousing, pos, direction, extent)) || this.maintainCrops(world, farmHousing, pos.func_177984_a(), direction, extent);
    }
    
    private boolean maintainSoil(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        if (!farmHousing.canPlantSoil(this.isManual)) {
            return false;
        }
        for (final ISoil soil : this.getSoils()) {
            final NonNullList<ItemStack> resources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
            resources.add((Object)soil.getResource());
            for (int i = 0; i < extent; ++i) {
                final BlockPos position = this.translateWithOffset(pos, direction, i);
                if (!world.func_175667_e(position)) {
                    break;
                }
                final IBlockState state = world.func_180495_p(position);
                if (BlockUtil.isBreakableBlock(state, world, pos) && !this.isAcceptedSoil(state) && !this.isWaterSourceBlock(world, position)) {
                    if (farmHousing.getFarmInventory().hasResources(resources)) {
                        final BlockPos platformPosition = position.func_177977_b();
                        if (!farmHousing.isValidPlatform(world, platformPosition)) {
                            break;
                        }
                        if (!BlockUtil.isReplaceableBlock(state, world, position)) {
                            this.produce.addAll((Collection)BlockUtil.getBlockDrops(world, position));
                            world.func_175698_g(position);
                            return this.trySetSoil(world, farmHousing, position, soil.getResource(), soil.getSoilState());
                        }
                        if (!this.isManual) {
                            return this.trySetWater(world, farmHousing, position) || this.trySetSoil(world, farmHousing, position, soil.getResource(), soil.getSoilState());
                        }
                    }
                }
            }
        }
        return false;
    }
    
    private boolean maintainWater(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        for (int i = 0; i < extent; ++i) {
            final BlockPos position = this.translateWithOffset(pos, direction, i);
            if (!world.func_175667_e(position)) {
                break;
            }
            final BlockPos platformPosition = position.func_177977_b();
            if (!farmHousing.isValidPlatform(world, platformPosition)) {
                break;
            }
            if (BlockUtil.isBreakableBlock(world, pos) && this.trySetWater(world, farmHousing, position)) {
                return true;
            }
        }
        return false;
    }
    
    protected boolean maintainCrops(final World world, final IFarmHousing farmHousing, final BlockPos pos, final FarmDirection direction, final int extent) {
        return false;
    }
    
    private boolean trySetSoil(final World world, final IFarmHousing farmHousing, final BlockPos position, final ItemStack resource, final IBlockState ground) {
        final NonNullList<ItemStack> resources = (NonNullList<ItemStack>)NonNullList.func_191196_a();
        resources.add((Object)resource);
        if (!farmHousing.getFarmInventory().hasResources(resources)) {
            return false;
        }
        if (!BlockUtil.setBlockWithPlaceSound(world, position, ground)) {
            return false;
        }
        farmHousing.getFarmInventory().removeResources(resources);
        return true;
    }
    
    private boolean trySetWater(final World world, final IFarmHousing farmHousing, final BlockPos position) {
        if (this.isWaterSourceBlock(world, position) || !this.canPlaceWater(world, position)) {
            return false;
        }
        if (!farmHousing.hasLiquid(FarmLogicWatered.STACK_WATER)) {
            return false;
        }
        this.produce.addAll((Collection)BlockUtil.getBlockDrops(world, position));
        BlockUtil.setBlockWithPlaceSound(world, position, Blocks.field_150355_j.func_176223_P());
        farmHousing.removeLiquid(FarmLogicWatered.STACK_WATER);
        return true;
    }
    
    private boolean canPlaceWater(final World world, final BlockPos position) {
        for (int x = -2; x <= 2; ++x) {
            for (int z = -2; z <= 2; ++z) {
                final BlockPos offsetPosition = position.func_177982_a(x, 0, z);
                if (this.isWaterSourceBlock(world, offsetPosition)) {
                    return false;
                }
            }
        }
        for (int x = -1; x <= 1; ++x) {
            final BlockPos offsetPosition2 = position.func_177982_a(x, 0, 0);
            if (world.func_175623_d(offsetPosition2)) {
                return false;
            }
        }
        for (int z2 = -1; z2 <= 1; ++z2) {
            final BlockPos offsetPosition2 = position.func_177982_a(0, 0, z2);
            if (world.func_175623_d(offsetPosition2)) {
                return false;
            }
        }
        return true;
    }
    
    static {
        STACK_WATER = new FluidStack(FluidRegistry.WATER, 1000);
    }
}
