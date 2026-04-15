// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.blocks;

import net.minecraft.block.BlockHorizontal;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.tileentity.TileEntity;
import com.zeitheron.hammercore.internal.GuiManager;
import com.zeitheron.hammercore.utils.base.Cast;
import com.zeitheron.hammercore.tile.TileSyncable;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.EnumParticleTypes;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import java.util.Random;
import net.minecraft.inventory.Container;
import net.minecraft.block.state.BlockStateContainer;
import net.minecraft.util.Mirror;
import net.minecraft.util.Rotation;
import net.minecraft.util.EnumFacing;
import net.minecraft.world.World;
import net.minecraft.block.properties.IProperty;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.material.Material;
import net.minecraft.block.properties.PropertyBool;
import net.minecraft.block.properties.PropertyDirection;
import net.minecraft.block.ITileEntityProvider;
import com.zeitheron.thaumicadditions.tiles.TileCraftingFurnace;
import com.zeitheron.hammercore.api.ITileBlock;
import net.minecraft.block.Block;

public class BlockCraftingFurnace extends Block implements ITileBlock<TileCraftingFurnace>, ITileEntityProvider
{
    public static final PropertyDirection FACING;
    public static final PropertyBool BURNING;
    
    public BlockCraftingFurnace() {
        super(Material.field_151576_e);
        this.func_149663_c("crafting_furnace");
        this.func_149711_c(2.0f);
        this.setHarvestLevel("pickaxe", 0);
    }
    
    public int getLightValue(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        return state.func_177229_b((IProperty)BlockCraftingFurnace.BURNING) ? 12 : 0;
    }
    
    public TileCraftingFurnace createNewTileEntity(final World worldIn, final int meta) {
        return new TileCraftingFurnace();
    }
    
    public Class<TileCraftingFurnace> getTileClass() {
        return TileCraftingFurnace.class;
    }
    
    public IBlockState func_176203_a(final int meta) {
        EnumFacing enumfacing = EnumFacing.func_176731_b(meta % 4);
        if (enumfacing.func_176740_k() == EnumFacing.Axis.Y) {
            enumfacing = EnumFacing.NORTH;
        }
        return this.func_176223_P().func_177226_a((IProperty)BlockCraftingFurnace.FACING, (Comparable)enumfacing).func_177226_a((IProperty)BlockCraftingFurnace.BURNING, (Comparable)(meta >= 4));
    }
    
    public int func_176201_c(final IBlockState state) {
        return ((EnumFacing)state.func_177229_b((IProperty)BlockCraftingFurnace.FACING)).func_176745_a() * (state.func_177229_b((IProperty)BlockCraftingFurnace.BURNING) ? 2 : 1);
    }
    
    public IBlockState func_185499_a(final IBlockState state, final Rotation rot) {
        return state.func_177226_a((IProperty)BlockCraftingFurnace.FACING, (Comparable)rot.func_185831_a((EnumFacing)state.func_177229_b((IProperty)BlockCraftingFurnace.FACING)));
    }
    
    public IBlockState func_185471_a(final IBlockState state, final Mirror mirrorIn) {
        return state.func_185907_a(mirrorIn.func_185800_a((EnumFacing)state.func_177229_b((IProperty)BlockCraftingFurnace.FACING)));
    }
    
    protected BlockStateContainer func_180661_e() {
        return new BlockStateContainer((Block)this, new IProperty[] { (IProperty)BlockCraftingFurnace.FACING, (IProperty)BlockCraftingFurnace.BURNING });
    }
    
    public boolean func_149740_M(final IBlockState state) {
        return true;
    }
    
    public int func_180641_l(final IBlockState blockState, final World worldIn, final BlockPos pos) {
        return Container.func_178144_a(worldIn.func_175625_s(pos));
    }
    
    public void func_176213_c(final World worldIn, final BlockPos pos, final IBlockState state) {
        this.setDefaultFacing(worldIn, pos, state);
    }
    
    private void setDefaultFacing(final World worldIn, final BlockPos pos, final IBlockState state) {
        if (!worldIn.field_72995_K) {
            final IBlockState iblockstate = worldIn.func_180495_p(pos.func_177978_c());
            final IBlockState iblockstate2 = worldIn.func_180495_p(pos.func_177968_d());
            final IBlockState iblockstate3 = worldIn.func_180495_p(pos.func_177976_e());
            final IBlockState iblockstate4 = worldIn.func_180495_p(pos.func_177974_f());
            EnumFacing enumfacing = (EnumFacing)state.func_177229_b((IProperty)BlockCraftingFurnace.FACING);
            if (enumfacing == EnumFacing.NORTH && iblockstate.func_185913_b() && !iblockstate2.func_185913_b()) {
                enumfacing = EnumFacing.SOUTH;
            }
            else if (enumfacing == EnumFacing.SOUTH && iblockstate2.func_185913_b() && !iblockstate.func_185913_b()) {
                enumfacing = EnumFacing.NORTH;
            }
            else if (enumfacing == EnumFacing.WEST && iblockstate3.func_185913_b() && !iblockstate4.func_185913_b()) {
                enumfacing = EnumFacing.EAST;
            }
            else if (enumfacing == EnumFacing.EAST && iblockstate4.func_185913_b() && !iblockstate3.func_185913_b()) {
                enumfacing = EnumFacing.WEST;
            }
            worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockCraftingFurnace.FACING, (Comparable)enumfacing), 2);
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void func_180655_c(final IBlockState stateIn, final World worldIn, final BlockPos pos, final Random rand) {
        if (stateIn.func_177229_b((IProperty)BlockCraftingFurnace.BURNING)) {
            final EnumFacing enumfacing = (EnumFacing)stateIn.func_177229_b((IProperty)BlockCraftingFurnace.FACING);
            final double d0 = pos.func_177958_n() + 0.5;
            final double d2 = pos.func_177956_o() + rand.nextDouble() * 6.0 / 16.0;
            final double d3 = pos.func_177952_p() + 0.5;
            final double d4 = 0.52;
            final double d5 = rand.nextDouble() * 0.6 - 0.3;
            if (rand.nextDouble() < 0.1) {
                worldIn.func_184134_a(pos.func_177958_n() + 0.5, (double)pos.func_177956_o(), pos.func_177952_p() + 0.5, SoundEvents.field_187652_bv, SoundCategory.BLOCKS, 1.0f, 1.0f, false);
            }
            switch (enumfacing) {
                case WEST: {
                    worldIn.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0 - 0.52, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                    worldIn.func_175688_a(EnumParticleTypes.FLAME, d0 - 0.52, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                case EAST: {
                    worldIn.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0 + 0.52, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                    worldIn.func_175688_a(EnumParticleTypes.FLAME, d0 + 0.52, d2, d3 + d5, 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                case NORTH: {
                    worldIn.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0 + d5, d2, d3 - 0.52, 0.0, 0.0, 0.0, new int[0]);
                    worldIn.func_175688_a(EnumParticleTypes.FLAME, d0 + d5, d2, d3 - 0.52, 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
                case SOUTH: {
                    worldIn.func_175688_a(EnumParticleTypes.SMOKE_NORMAL, d0 + d5, d2, d3 + 0.52, 0.0, 0.0, 0.0, new int[0]);
                    worldIn.func_175688_a(EnumParticleTypes.FLAME, d0 + d5, d2, d3 + 0.52, 0.0, 0.0, 0.0, new int[0]);
                    break;
                }
            }
        }
    }
    
    public boolean func_180639_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        GuiManager.openGui(playerIn, (TileSyncable)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileSyncable.class));
        return true;
    }
    
    public static void setState(final boolean active, final World worldIn, final BlockPos pos) {
        final IBlockState state = worldIn.func_180495_p(pos);
        final TileEntity tileentity = worldIn.func_175625_s(pos);
        if (tileentity != null) {
            worldIn.func_175713_t(pos);
        }
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockCraftingFurnace.BURNING, (Comparable)active), 3);
        if (tileentity != null) {
            tileentity.func_145829_t();
            worldIn.func_175690_a(pos, tileentity);
            final TileSyncable ts = (TileSyncable)Cast.cast((Object)tileentity, (Class)TileSyncable.class);
            if (ts != null) {
                ts.sync();
            }
        }
    }
    
    public IBlockState func_180642_a(final World worldIn, final BlockPos pos, final EnumFacing facing, final float hitX, final float hitY, final float hitZ, final int meta, final EntityLivingBase placer) {
        return this.func_176223_P().func_177226_a((IProperty)BlockCraftingFurnace.FACING, (Comparable)placer.func_174811_aO().func_176734_d()).func_177226_a((IProperty)BlockCraftingFurnace.BURNING, (Comparable)false);
    }
    
    public void func_180633_a(final World worldIn, final BlockPos pos, final IBlockState state, final EntityLivingBase placer, final ItemStack stack) {
        worldIn.func_180501_a(pos, state.func_177226_a((IProperty)BlockCraftingFurnace.FACING, (Comparable)placer.func_174811_aO().func_176734_d()), 2);
        if (stack.func_82837_s()) {
            final TileCraftingFurnace tcf = (TileCraftingFurnace)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileCraftingFurnace.class);
            if (tcf != null) {
                tcf.setCustomInventoryName(stack.func_82833_r());
            }
        }
    }
    
    public void func_180663_b(final World worldIn, final BlockPos pos, final IBlockState state) {
        final TileCraftingFurnace tcf = (TileCraftingFurnace)Cast.cast((Object)worldIn.func_175625_s(pos), (Class)TileCraftingFurnace.class);
        if (tcf != null) {
            tcf.inv.drop(worldIn, pos);
            worldIn.func_175666_e(pos, (Block)this);
        }
        super.func_180663_b(worldIn, pos, state);
    }
    
    static {
        FACING = BlockHorizontal.field_185512_D;
        BURNING = PropertyBool.func_177716_a("burning");
    }
}
