// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import forestry.core.utils.BlockUtil;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.farming.IFarmableInfo;
import javax.annotation.Nullable;
import forestry.farming.logic.crops.CropChorusFlower;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockChorusFlower;
import forestry.api.farming.ICrop;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.init.Items;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmable;

public class FarmableChorus implements IFarmable
{
    public static final IFarmable INSTANCE;
    private final ItemStack germling;
    private final ItemStack fruit;
    
    private FarmableChorus() {
        this.germling = new ItemStack(Blocks.field_185766_cS);
        this.fruit = new ItemStack(Items.field_185161_cS);
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == Blocks.field_185766_cS;
    }
    
    @Nullable
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        if (blockState.func_177230_c() != Blocks.field_185766_cS) {
            return null;
        }
        if ((int)blockState.func_177229_b((IProperty)BlockChorusFlower.field_185607_a) < 5) {
            return null;
        }
        return new CropChorusFlower(world, pos);
    }
    
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return ItemStack.func_179545_c(this.germling, itemstack);
    }
    
    @Override
    public void addInformation(final IFarmableInfo info) {
        info.addGermlings(this.germling);
        info.addProducts(this.germling, this.fruit);
    }
    
    @Override
    public boolean isWindfall(final ItemStack itemstack) {
        return ItemStack.func_179545_c(this.fruit, itemstack);
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        return this.canPlace(world, pos) && BlockUtil.setBlockWithPlaceSound(world, pos, Blocks.field_185766_cS.func_176223_P());
    }
    
    private boolean canPlace(final World world, final BlockPos position) {
        for (int x = -1; x <= 1; ++x) {
            for (int z = -1; z <= 1; ++z) {
                final BlockPos offsetPosition = position.func_177982_a(x, 0, z);
                final IBlockState state = world.func_180495_p(offsetPosition);
                if (state.func_177230_c() == Blocks.field_185766_cS || state.func_177230_c() == Blocks.field_185765_cR) {
                    return false;
                }
            }
        }
        return true;
    }
    
    static {
        INSTANCE = new FarmableChorus();
    }
}
