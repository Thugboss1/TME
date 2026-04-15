// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.brandonscore.registry.Feature;
import net.minecraft.util.EnumBlockRenderType;
import com.brandon3055.draconicevolution.blocks.tileentity.TileEnergyCoreStabilizer;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.world.IBlockAccess;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.util.math.RayTraceResult;
import com.brandon3055.draconicevolution.blocks.tileentity.IMultiBlockPart;
import net.minecraft.init.Blocks;
import net.minecraft.util.ResourceLocation;
import net.minecraft.item.Item;
import java.util.Random;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import com.brandon3055.draconicevolution.world.EnergyCoreStructure;
import net.minecraft.block.Block;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import com.brandon3055.draconicevolution.blocks.tileentity.TileInvisECoreBlock;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import net.minecraft.block.ITileEntityProvider;
import com.brandon3055.brandonscore.registry.IRenderOverride;
import com.brandon3055.brandonscore.blocks.BlockBCore;

public class InvisECoreBlock extends BlockBCore implements IRenderOverride, ITileEntityProvider
{
    public InvisECoreBlock() {
        this.func_149711_c(10.0f);
        this.func_149715_a(1.0f);
    }
    
    public boolean uberIsBlockFullCube() {
        return false;
    }
    
    public void func_149666_a(final CreativeTabs tab, final NonNullList<ItemStack> list) {
    }
    
    public TileEntity func_149915_a(final World worldIn, final int meta) {
        return (TileEntity)new TileInvisECoreBlock();
    }
    
    public void func_189540_a(final IBlockState state, final World world, final BlockPos pos, final Block blockIn, final BlockPos fromPos) {
        if (EnergyCoreStructure.coreForming) {
            return;
        }
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileInvisECoreBlock && ((TileInvisECoreBlock)tile).getController() == null) {
            ((TileInvisECoreBlock)tile).revert();
        }
    }
    
    public boolean func_180639_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer playerIn, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileInvisECoreBlock) {
            return ((TileInvisECoreBlock)tile).onTileClicked(playerIn, state);
        }
        return super.func_180639_a(world, pos, state, playerIn, hand, side, hitX, hitY, hitZ);
    }
    
    public Item func_180660_a(final IBlockState state, final Random rand, final int fortune) {
        return null;
    }
    
    public void func_176208_a(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileInvisECoreBlock) {
            if (!((TileInvisECoreBlock)tile).blockName.isEmpty() && !player.field_71075_bZ.field_75098_d) {
                final Block block = (Block)Block.field_149771_c.func_82594_a((Object)new ResourceLocation(((TileInvisECoreBlock)tile).blockName));
                if (block != Blocks.field_150350_a) {
                    if (((TileInvisECoreBlock)tile).blockName.equals("draconicevolution:particle_generator")) {
                        func_180635_a(world, pos, new ItemStack(block, 1, 2));
                    }
                    else {
                        func_180635_a(world, pos, new ItemStack(block));
                    }
                }
            }
            final IMultiBlockPart master = ((TileInvisECoreBlock)tile).getController();
            if (master != null) {
                world.func_175698_g(pos);
                master.validateStructure();
            }
        }
    }
    
    public ItemStack getPickBlock(final IBlockState state, final RayTraceResult target, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileInvisECoreBlock) {
            if (((TileInvisECoreBlock)tile).blockName.equals("draconicevolution:draconium_block")) {
                return new ItemStack((Block)DEFeatures.draconiumBlock);
            }
            if (((TileInvisECoreBlock)tile).blockName.equals("draconicevolution:draconic_block")) {
                return new ItemStack((Block)DEFeatures.draconicBlock);
            }
            if (((TileInvisECoreBlock)tile).blockName.equals("draconicevolution:particle_generator")) {
                return new ItemStack((Block)DEFeatures.particleGenerator, 1, 2);
            }
            if (((TileInvisECoreBlock)tile).blockName.equals("minecraft:glass")) {
                return new ItemStack(Blocks.field_150359_w);
            }
            if (((TileInvisECoreBlock)tile).blockName.equals("minecraft:redstone_block")) {
                return new ItemStack(Blocks.field_150451_bX);
            }
        }
        return ItemStack.field_190927_a;
    }
    
    public boolean func_149686_d(final IBlockState state) {
        return false;
    }
    
    public AxisAlignedBB func_185496_a(final IBlockState state, final IBlockAccess source, final BlockPos pos) {
        return super.func_185496_a(state, source, pos);
    }
    
    public AxisAlignedBB func_180640_a(final IBlockState blockState, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileInvisECoreBlock && ((TileInvisECoreBlock)tile).blockName.equals("draconicevolution:particle_generator")) {
            final IMultiBlockPart controller = ((TileInvisECoreBlock)tile).getController();
            if (controller instanceof TileEnergyCoreStabilizer) {
                final TileEnergyCoreStabilizer stabilizer = (TileEnergyCoreStabilizer)controller;
                if (stabilizer.isValidMultiBlock.value) {
                    AxisAlignedBB bb = new AxisAlignedBB(stabilizer.func_174877_v());
                    if (stabilizer.multiBlockAxis.func_176716_d() == EnumFacing.Plane.HORIZONTAL) {
                        if (stabilizer.multiBlockAxis == EnumFacing.Axis.X) {
                            bb = bb.func_72314_b(0.0, 1.0, 1.0);
                        }
                        else {
                            bb = bb.func_72314_b(1.0, 1.0, 0.0);
                        }
                    }
                    else {
                        bb = bb.func_72314_b(1.0, 0.0, 1.0);
                    }
                    return bb;
                }
            }
            return super.func_180640_a(blockState, world, pos);
        }
        return new AxisAlignedBB(0.0, 0.0, 0.0, 0.0, 0.0, 0.0);
    }
    
    public AxisAlignedBB func_180646_a(final IBlockState state, final IBlockAccess world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileInvisECoreBlock && ((TileInvisECoreBlock)tile).blockName.equals("minecraft:glass")) {
            return InvisECoreBlock.field_185506_k;
        }
        return super.func_180646_a(state, world, pos);
    }
    
    public EnumBlockRenderType func_149645_b(final IBlockState state) {
        return EnumBlockRenderType.INVISIBLE;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerRenderer(final Feature feature) {
    }
    
    public boolean registerNormal(final Feature feature) {
        return false;
    }
}
