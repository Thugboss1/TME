// 
// Decompiled by Procyon v0.6.0
// 

package forestry.farming.logic.farmables;

import forestry.core.utils.BlockUtil;
import net.minecraft.entity.player.EntityPlayer;
import forestry.api.farming.IFarmableInfo;
import forestry.farming.logic.crops.CropDestroy;
import forestry.api.farming.ICrop;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.google.common.base.Preconditions;
import javax.annotation.Nullable;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import forestry.api.farming.IFarmable;

public class FarmableAgingCrop implements IFarmable
{
    protected final ItemStack germling;
    protected final Block cropBlock;
    protected final IProperty<Integer> ageProperty;
    protected final int minHarvestAge;
    @Nullable
    protected final Integer replantAge;
    protected final ItemStack[] products;
    
    public FarmableAgingCrop(final ItemStack germling, final Block cropBlock, final IProperty<Integer> ageProperty, final int minHarvestAge) {
        this(germling, cropBlock, new ItemStack[0], ageProperty, minHarvestAge, null);
    }
    
    public FarmableAgingCrop(final ItemStack germling, final Block cropBlock, final IProperty<Integer> ageProperty, final int minHarvestAge, @Nullable final Integer replantAge) {
        this(germling, cropBlock, new ItemStack[0], ageProperty, minHarvestAge, replantAge);
    }
    
    public FarmableAgingCrop(final ItemStack germling, final Block cropBlock, final ItemStack product, final IProperty<Integer> ageProperty, final int minHarvestAge) {
        this(germling, cropBlock, new ItemStack[] { product }, ageProperty, minHarvestAge, null);
    }
    
    public FarmableAgingCrop(final ItemStack germling, final Block cropBlock, final ItemStack product, final IProperty<Integer> ageProperty, final int minHarvestAge, @Nullable final Integer replantAge) {
        this(germling, cropBlock, new ItemStack[] { product }, ageProperty, minHarvestAge, replantAge);
    }
    
    public FarmableAgingCrop(final ItemStack germling, final Block cropBlock, final ItemStack[] products, final IProperty<Integer> ageProperty, final int minHarvestAge) {
        this(germling, cropBlock, products, ageProperty, minHarvestAge, null);
    }
    
    public FarmableAgingCrop(final ItemStack germling, final Block cropBlock, final ItemStack[] products, final IProperty<Integer> ageProperty, final int minHarvestAge, @Nullable final Integer replantAge) {
        Preconditions.checkNotNull((Object)germling);
        Preconditions.checkNotNull((Object)cropBlock);
        Preconditions.checkNotNull((Object)ageProperty);
        Preconditions.checkNotNull((Object)products);
        this.germling = germling;
        this.cropBlock = cropBlock;
        this.ageProperty = ageProperty;
        this.minHarvestAge = minHarvestAge;
        this.replantAge = replantAge;
        this.products = products;
    }
    
    @Override
    public boolean isSaplingAt(final World world, final BlockPos pos, final IBlockState blockState) {
        return blockState.func_177230_c() == this.cropBlock && (int)blockState.func_177229_b((IProperty)this.ageProperty) <= this.minHarvestAge;
    }
    
    @Nullable
    @Override
    public ICrop getCropAt(final World world, final BlockPos pos, final IBlockState blockState) {
        if (blockState.func_177230_c() != this.cropBlock) {
            return null;
        }
        if ((int)blockState.func_177229_b((IProperty)this.ageProperty) < this.minHarvestAge) {
            return null;
        }
        final IBlockState replantState = this.getReplantState(blockState);
        return new CropDestroy(world, blockState, pos, replantState, this.germling);
    }
    
    @Nullable
    protected IBlockState getReplantState(final IBlockState blockState) {
        if (this.replantAge == null) {
            return null;
        }
        return blockState.func_177226_a((IProperty)this.ageProperty, (Comparable)this.replantAge);
    }
    
    @Override
    public boolean isGermling(final ItemStack itemstack) {
        return ItemStack.func_179545_c(this.germling, itemstack);
    }
    
    @Override
    public void addInformation(final IFarmableInfo info) {
        info.addProducts(this.products);
        info.addGermlings(this.germling);
    }
    
    @Override
    public boolean plantSaplingAt(final EntityPlayer player, final ItemStack germling, final World world, final BlockPos pos) {
        final IBlockState plantedState = this.cropBlock.func_176223_P().func_177226_a((IProperty)this.ageProperty, (Comparable)0);
        return BlockUtil.setBlockWithPlaceSound(world, pos, plantedState);
    }
    
    @Override
    public boolean isWindfall(final ItemStack itemstack) {
        return false;
    }
}
