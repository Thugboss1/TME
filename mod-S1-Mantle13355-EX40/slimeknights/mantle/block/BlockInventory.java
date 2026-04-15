// 
// Decompiled by Procyon v0.6.0
// 

package slimeknights.mantle.block;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.Block;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.inventory.IInventory;
import slimeknights.mantle.tileentity.TileInventory;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.tileentity.TileEntity;
import javax.annotation.Nonnull;
import net.minecraft.world.World;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockContainer;

public abstract class BlockInventory extends BlockContainer
{
    protected BlockInventory(final Material material) {
        super(material);
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    @Nonnull
    public abstract TileEntity func_149915_a(@Nonnull final World p0, final int p1);
    
    protected abstract boolean openGui(final EntityPlayer p0, final World p1, final BlockPos p2);
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float clickX, final float clickY, final float clickZ) {
        return !player.func_70093_af() && (world.field_72995_K || this.openGui(player, world, pos));
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        super.func_180633_a(worldIn, pos, state, placer, stack);
        if (stack.func_82837_s()) {
            final TileEntity tileentity = worldIn.func_175625_s(pos);
            if (tileentity instanceof TileInventory) {
                ((TileInventory)tileentity).setCustomName(stack.func_82833_r());
            }
        }
    }
    
    public void func_180663_b(final World worldIn, @Nonnull final BlockPos pos, @Nonnull final IBlockState state) {
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity instanceof TileInventory) {
            InventoryHelper.func_180175_a(worldIn, pos, (IInventory)tileentity);
            worldIn.func_175666_e(pos, (Block)this);
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    public int func_180651_a(final IBlockState state) {
        return this.func_176201_c(state);
    }
    
    @Nonnull
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
}
