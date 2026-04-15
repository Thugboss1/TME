// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.block;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import net.minecraft.world.World;
import javax.annotation.Nullable;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.NonNullList;
import net.minecraft.block.Block;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.material.Material;
import net.minecraft.block.BlockContainer;

public class BlockMetadata extends BlockContainer implements IBlockMetadata
{
    public BlockMetadata(final Material material) {
        super(material);
    }
    
    public static ItemStack getBlockDropped(final IBlockMetadata block, final IBlockAccess world, final BlockPos pos) {
        final TileEntityMetadata tile = TileEntityMetadata.getTile(world, pos);
        if (tile != null && !tile.hasDroppedBlock()) {
            final int meta = block.getDroppedMeta(world.func_180495_p(pos), tile.getTileMetadata());
            return TileEntityMetadata.getItemStack((Block)block, meta);
        }
        return ItemStack.field_190927_a;
    }
    
    public static void getDrops(final NonNullList<ItemStack> drops, final IBlockMetadata block, final IBlockAccess world, final BlockPos pos) {
        final ItemStack drop = getBlockDropped(block, world, pos);
        if (!drop.func_190926_b()) {
            drops.add((Object)drop);
        }
    }
    
    public static boolean breakBlock(final IBlockMetadata blockMetadata, @Nullable final EntityPlayer player, final World world, final BlockPos pos) {
        List<ItemStack> drops = new ArrayList<ItemStack>();
        final Block block = (Block)blockMetadata;
        final TileEntityMetadata tile = TileEntityMetadata.getTile((IBlockAccess)world, pos);
        if (tile != null && !tile.hasDroppedBlock()) {
            drops = block.getDrops((IBlockAccess)world, pos, world.func_180495_p(pos), 0);
        }
        final boolean hasBeenBroken = world.func_175698_g(pos);
        if (hasBeenBroken && !world.field_72995_K && drops.size() > 0 && (player == null || !player.field_71075_bZ.field_75098_d)) {
            for (final ItemStack drop : drops) {
                func_180635_a(world, pos, drop);
            }
            if (tile != null) {
                tile.dropBlock();
            }
        }
        return hasBeenBroken;
    }
    
    public static ItemStack getPickBlock(final World world, final BlockPos pos) {
        final Block block = world.func_180495_p(pos).func_177230_c();
        return getBlockDropped((IBlockMetadata)block, (IBlockAccess)world, pos);
    }
    
    public void getDrops(final NonNullList<ItemStack> drops, final IBlockAccess world, final BlockPos pos, final IBlockState state, final int fortune) {
        getDrops(drops, this, world, pos);
    }
    
    public boolean removedByPlayer(final IBlockState state, final World world, final BlockPos pos, final EntityPlayer player, final boolean willHarvest) {
        return breakBlock(this, player, world, pos);
    }
    
    public TileEntity func_149915_a(final World var1, final int i) {
        return new TileEntityMetadata();
    }
    
    public boolean hasTileEntity(final IBlockState state) {
        return true;
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        return getPickBlock(world, pos);
    }
    
    public String getDisplayName(final ItemStack itemStack) {
        return this.func_149732_F();
    }
    
    public int getPlacedMeta(final ItemStack item, final World world, final BlockPos pos, final EnumFacing clickedBlock) {
        return TileEntityMetadata.getItemDamage(item);
    }
    
    public int getDroppedMeta(final IBlockState state, final int tileMetadata) {
        return this.func_176201_c(state);
    }
}
