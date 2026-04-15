// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import javax.annotation.Nullable;
import forestry.farming.logic.crops.CropDestroy;
import net.minecraft.block.properties.IProperty;
import forestry.api.farming.ICrop;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.google.common.base.Preconditions;
import net.minecraft.block.Block;
import net.minecraft.block.properties.PropertyBool;
import forestry.api.farming.IFarmable;

public class FarmableRusticGrape implements IFarmable
{
    public static final PropertyBool GRAPES;
    private final Block cropBlock;
    
    public FarmableRusticGrape(final Block cropBlock) {
        Preconditions.checkNotNull((Object)cropBlock);
        this.cropBlock = cropBlock;
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == this.cropBlock;
    }
    
    @Nullable
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        if (blockState.func_177230_c() != this.cropBlock) {
            return null;
        }
        if (!(boolean)blockState.func_177229_b((IProperty)FarmableRusticGrape.GRAPES)) {
            return null;
        }
        final IBlockState replantState = this.getReplantState(blockState);
        return new CropDestroy(world, blockState, pos, replantState);
    }
    
    @Nullable
    protected IBlockState getReplantState(final IBlockState blockState) {
        return blockState.func_177226_a((IProperty)FarmableRusticGrape.GRAPES, (Comparable)false);
    }
    
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return false;
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        return false;
    }
    
    @Override
    public boolean isWindfall(final ItemStack itemstack) {
        return false;
    }
    
    static {
        GRAPES = PropertyBool.func_177716_a("grapes");
    }
}
