// 
// Decompiled by Procyon v0.6.0
// 

package thaumcraft.common.blocks.devices;

import thaumcraft.api.blocks.BlocksTC;
import java.util.Iterator;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import thaumcraft.client.fx.FXDispatcher;
import java.util.Random;
import net.minecraft.block.Block;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.Entity;
import thaumcraft.common.lib.utils.InventoryUtils;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import net.minecraft.block.state.BlockFaceShape;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.SoundType;
import thaumcraft.common.tiles.crafting.TilePedestal;
import net.minecraft.block.material.Material;
import thaumcraft.api.crafting.IInfusionStabiliserExt;
import thaumcraft.common.blocks.BlockTCTile;

public class BlockPedestal extends BlockTCTile implements IInfusionStabiliserExt
{
    public static BlockPedestal instance;
    
    public BlockPedestal(final String name) {
        super(Material.field_151576_e, TilePedestal.class, name);
        this.func_149672_a(SoundType.field_185851_d);
        BlockPedestal.instance = this;
        final IBlockState bs = this.field_176227_L.func_177621_b();
        bs.func_177226_a((IProperty)BlockInlay.CHARGE, (Comparable)0);
        this.func_180632_j(bs);
    }
    
    public boolean func_149662_c(final IBlockState state) {
        return false;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public BlockFaceShape func_193383_a(final IBlockAccess worldIn, final IBlockState state, final BlockPos pos, final EnumFacing face) {
        return BlockFaceShape.UNDEFINED;
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (world.field_72995_K) {
            return true;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile != null && tile instanceof TilePedestal) {
            final TilePedestal ped = (TilePedestal)tile;
            if (ped.func_70301_a(0).func_190926_b() && !player.field_71071_by.func_70448_g().func_190926_b() && player.field_71071_by.func_70448_g().func_190916_E() > 0) {
                final ItemStack i = player.func_184586_b(hand).func_77946_l();
                i.func_190920_e(1);
                ped.func_70299_a(0, i);
                player.func_184586_b(hand).func_190918_g(1);
                if (player.func_184586_b(hand).func_190916_E() == 0) {
                    player.func_184611_a(hand, ItemStack.field_190927_a);
                }
                player.field_71071_by.func_70296_d();
                world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187638_cR, SoundCategory.BLOCKS, 0.2f, ((world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.7f + 1.0f) * 1.6f);
                return true;
            }
            if (!ped.func_70301_a(0).func_190926_b()) {
                InventoryUtils.dropItemsAtEntity(world, pos, (Entity)player);
                world.func_184133_a((EntityPlayer)null, pos, SoundEvents.field_187638_cR, SoundCategory.BLOCKS, 0.2f, ((world.field_73012_v.nextFloat() - world.field_73012_v.nextFloat()) * 0.7f + 1.0f) * 1.5f);
                return true;
            }
        }
        return super.func_180639_a(world, pos, state, player, hand, side, hitX, hitY, hitZ);
    }
    
    public IBlockState func_176203_a(final int meta) {
        return this.func_176223_P().func_177226_a((IProperty)BlockInlay.CHARGE, (Comparable)meta);
    }
    
    public int func_176201_c(final IBlockState state) {
        return (int)state.func_177229_b((IProperty)BlockInlay.CHARGE);
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockInlay.CHARGE });
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        final int charge = (int)stateIn.func_177229_b((IProperty)BlockInlay.CHARGE);
        if (charge > 0) {
            FXDispatcher.INSTANCE.blockRunes2(pos.func_177958_n(), pos.func_177956_o() - 0.375, pos.func_177952_p(), 1.0f, 0.0f, 0.0f, 10, 0.0f);
        }
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (!worldIn.field_72995_K) {
            BlockInlay.updateSurroundingInlay(worldIn, pos, state);
            for (final EnumFacing enumfacing1 : EnumFacing.Plane.HORIZONTAL) {
                BlockInlay.notifyInlayNeighborsOfStateChange(worldIn, pos.func_177972_a(enumfacing1));
            }
        }
    }
    
    @Override
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        super.func_180663_b(worldIn, pos, state);
        if (!worldIn.field_72995_K) {
            for (final EnumFacing enumfacing : EnumFacing.Plane.HORIZONTAL) {
                worldIn.func_175685_c(pos.func_177972_a(enumfacing), (Block)this, false);
            }
            BlockInlay.updateSurroundingInlay(worldIn, pos, state);
            for (final EnumFacing enumfacing2 : EnumFacing.Plane.HORIZONTAL) {
                BlockInlay.notifyInlayNeighborsOfStateChange(worldIn, pos.func_177972_a(enumfacing2));
            }
        }
    }
    
    public void func_189540_a(final IBlockState state, final World worldIn, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (!worldIn.field_72995_K) {
            BlockInlay.updateSurroundingInlay(worldIn, pos, state);
        }
    }
    
    public boolean canStabaliseInfusion(final World world, final BlockPos pos) {
        return true;
    }
    
    @Override
    public float getStabilizationAmount(final World world, final BlockPos pos) {
        final Block b = world.func_180495_p(pos).func_177230_c();
        return (b == BlocksTC.pedestalEldritch) ? 0.1f : 0.0f;
    }
    
    @Override
    public boolean hasSymmetryPenalty(final World world, final BlockPos pos1, final BlockPos pos2) {
        final TileEntity te1 = world.func_175625_s(pos1);
        final TileEntity te2 = world.func_175625_s(pos2);
        if (world.field_72995_K) {
            if (te1 != null && te2 != null && te1 instanceof TilePedestal && te2 instanceof TilePedestal) {
                return ((TilePedestal)te1).getSyncedStackInSlot(0).func_190926_b() != ((TilePedestal)te2).getSyncedStackInSlot(0).func_190926_b();
            }
        }
        else if (te1 != null && te2 != null && te1 instanceof TilePedestal && te2 instanceof TilePedestal) {
            return ((TilePedestal)te1).func_70301_a(0).func_190926_b() != ((TilePedestal)te2).func_70301_a(0).func_190926_b();
        }
        return false;
    }
    
    @Override
    public float getSymmetryPenalty(final World world, final BlockPos pos) {
        return 0.1f;
    }
}
