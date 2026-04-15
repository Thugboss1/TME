// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.blocks;

import net.minecraft.util.EnumBlockRenderType;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import de.teamlapen.vampirism.tileentity.TilePedestal;
import net.minecraft.inventory.InventoryHelper;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.block.material.Material;
import de.teamlapen.vampirism.items.VampirismVampireSword;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;

public class BlockPedestal extends VampirismBlockContainer
{
    public static final String regName = "blood_pedestal";
    
    private static void takeItemPlayer(final EntityPlayer player, final EnumHand hand, final ItemStack stack) {
        player.func_184611_a(hand, stack);
        if (stack.func_77973_b() instanceof VampirismVampireSword && ((VampirismVampireSword)stack.func_77973_b()).isFullyCharged(stack)) {
            ((VampirismVampireSword)stack.func_77973_b()).tryName(stack, player);
        }
    }
    
    public BlockPedestal() {
        super("blood_pedestal", Material.field_151576_e);
        this.func_149711_c(3.0f);
        this.setHarvestLevel("pickaxe", 2);
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (!worldIn.field_72995_K) {
            final TilePedestal tile = this.getTileEntity((IBlockAccess)worldIn, pos);
            if (tile != null && tile.hasStack()) {
                InventoryHelper.func_180173_a(worldIn, (double)pos.func_177958_n(), (double)pos.func_177956_o(), (double)pos.func_177952_p(), tile.removeStack());
            }
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    @Nullable
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return new TilePedestal();
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return (face == EnumFacing.DOWN) ? BlockFaceShape.CENTER_BIG : BlockFaceShape.UNDEFINED;
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.MODEL;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        if (worldIn.field_72995_K) {
            return true;
        }
        final TilePedestal tile = this.getTileEntity((IBlockAccess)worldIn, pos);
        if (tile == null) {
            return false;
        }
        final ItemStack stack = playerIn.func_184586_b(hand);
        if (stack.func_190926_b() && !tile.extractItem(0, 1, true).func_190926_b()) {
            final ItemStack stack2 = tile.extractItem(0, 1, false);
            takeItemPlayer(playerIn, hand, stack2);
        }
        else if (!stack.func_190926_b()) {
            ItemStack stack2 = ItemStack.field_190927_a;
            if (!tile.extractItem(0, 1, true).func_190926_b()) {
                stack2 = tile.extractItem(0, 1, false);
            }
            if (tile.insertItem(0, stack, false).func_190926_b()) {
                if (!stack.func_190926_b()) {
                    takeItemPlayer(playerIn, hand, stack2);
                }
            }
            else {
                tile.insertItem(0, stack2, false);
            }
        }
        return true;
    }
    
    @Nullable
    private TilePedestal getTileEntity(final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TilePedestal) {
            return (TilePedestal)tile;
        }
        return null;
    }
}
